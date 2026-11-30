package com.focus.core.timer

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.PowerManager
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.focus.core.model.FinishAlert
import com.focus.core.model.TimerPhase
import com.focus.core.model.TimerStatus
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TimerNotifier @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val manager = NotificationManagerCompat.from(context)

    /** Current accent color (updated by the controller when the user changes it). */
    @Volatile var accentArgb: Int = DEFAULT_ACCENT

    /** End-of-phase alert style (updated by the controller from the settings). */
    @Volatile var finishAlert: FinishAlert = FinishAlert.STANDARD

    /** With a discreet alert: briefly turn the screen on. */
    @Volatile var wakeScreenOnFinish: Boolean = false

    fun createChannels() {
        val nm = context.getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_TIMER, context.getString(R.string.timer_channel_name), NotificationManager.IMPORTANCE_LOW).apply {
                description = context.getString(R.string.timer_channel_desc)
                setShowBadge(false)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            },
        )
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_ALERT, context.getString(R.string.alert_channel_name), NotificationManager.IMPORTANCE_HIGH).apply {
                description = context.getString(R.string.alert_channel_desc)
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            },
        )
        // Discreet: no sound, no heads-up pop-up, one short vibration tap. Lock screen and
        // status bar still show it, so the next session is one glance away.
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_DISCREET, context.getString(R.string.discreet_channel_name), NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = context.getString(R.string.discreet_channel_desc)
                setSound(null, null)
                enableVibration(true)
                vibrationPattern = DISCREET_VIBRATION
                enableLights(false)
                setShowBadge(false)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            },
        )
    }

    /** Starts the foreground service if it is not running yet. */
    fun ensureServiceRunning() {
        if (TimerService.isRunning) return
        try {
            ContextCompat.startForegroundService(context, Intent(context, TimerService::class.java))
        } catch (e: IllegalStateException) {
            // Android 12+ may refuse to start a service from the background.
            Log.w(TAG, "Could not start the timer service", e)
        }
    }

    fun buildOngoing(state: TimerState): Notification {
        val title = phaseLabel(state.phase)
        val builder = NotificationCompat.Builder(context, CHANNEL_TIMER)
            .setSmallIcon(R.drawable.ic_stat_focus)
            .setContentTitle(title)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setCategory(NotificationCompat.CATEGORY_STOPWATCH)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .setColor(accentArgb)
            .setContentIntent(openAppIntent())

        if (state.status == TimerStatus.RUNNING) {
            builder.setContentText(context.getString(R.string.status_running))
                .setUsesChronometer(true)
                .setChronometerCountDown(true)
                .setShowWhen(true)
                .setWhen(System.currentTimeMillis() + state.remainingMillis)
                .addAction(0, context.getString(R.string.action_pause), serviceIntent(TimerService.ACTION_PAUSE))
        } else {
            builder.setContentText(context.getString(R.string.status_paused, clock(state.remainingMillis)))
                .setShowWhen(false)
                .addAction(0, context.getString(R.string.action_resume), serviceIntent(TimerService.ACTION_RESUME))
        }
        builder.addAction(0, context.getString(R.string.action_skip), serviceIntent(TimerService.ACTION_SKIP))
        builder.addAction(0, context.getString(R.string.action_stop), serviceIntent(TimerService.ACTION_STOP))
        return builder.build()
    }

    fun notifyPhaseFinished(finished: TimerPhase, next: TimerPhase) {
        if (!canPostNotifications()) return
        val (title, text) = if (finished == TimerPhase.FOCUS) {
            context.getString(R.string.done_focus_title) to
                context.getString(R.string.done_focus_text, phaseLabel(next).lowercase())
        } else {
            context.getString(R.string.done_break_title) to context.getString(R.string.done_break_text)
        }
        val discreet = finishAlert == FinishAlert.DISCREET
        val builder = NotificationCompat.Builder(context, if (discreet) CHANNEL_DISCREET else CHANNEL_ALERT)
            .setSmallIcon(R.drawable.ic_stat_focus)
            .setContentTitle(title)
            .setContentText(text)
            .setColor(accentArgb)
            .setAutoCancel(true)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setContentIntent(openAppIntent())
        if (discreet) {
            builder.setCategory(NotificationCompat.CATEGORY_REMINDER)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        } else {
            builder.setCategory(NotificationCompat.CATEGORY_ALARM)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setDefaults(NotificationCompat.DEFAULT_ALL)
        }
        try {
            manager.notify(ID_ALERT, builder.build())
        } catch (e: SecurityException) {
            Log.w(TAG, "Notification permission revoked", e)
            return
        }
        if (discreet && wakeScreenOnFinish) wakeScreenBriefly()
    }

    /**
     * Lights the screen for a few seconds so the notification shows on the lock screen.
     * Uses a timed screen wake lock (WAKE_LOCK is already held for the timer): no full-screen
     * intent, no extra permission, and it releases itself. Does nothing if the screen is on.
     */
    @Suppress("DEPRECATION") // SCREEN_DIM_WAKE_LOCK + ACQUIRE_CAUSES_WAKEUP is still the only way without an activity.
    private fun wakeScreenBriefly() {
        val pm = context.getSystemService(PowerManager::class.java) ?: return
        if (pm.isInteractive) return
        try {
            pm.newWakeLock(
                PowerManager.SCREEN_DIM_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP or PowerManager.ON_AFTER_RELEASE,
                "Focus:finishAlert",
            ).apply {
                setReferenceCounted(false)
                acquire(SCREEN_WAKE_MS)
            }
        } catch (e: RuntimeException) {
            Log.w(TAG, "Could not turn the screen on", e)
        }
    }

    fun canPostNotifications(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    private fun phaseLabel(phase: TimerPhase) = context.getString(
        when (phase) {
            TimerPhase.FOCUS -> R.string.phase_focus
            TimerPhase.SHORT_BREAK -> R.string.phase_short_break
            TimerPhase.LONG_BREAK -> R.string.phase_long_break
        },
    )

    /** Explicit, immutable intent: no other app can redirect or alter it. */
    private fun openAppIntent(): PendingIntent? {
        val launch = context.packageManager.getLaunchIntentForPackage(context.packageName) ?: return null
        launch.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        return PendingIntent.getActivity(context, 0, launch, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    }

    private fun serviceIntent(action: String): PendingIntent {
        val intent = Intent(context, TimerService::class.java).setAction(action)
        return PendingIntent.getService(context, action.hashCode(), intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    }

    private fun clock(ms: Long): String {
        val s = (ms + 999) / 1000
        return "%02d:%02d".format(s / 60, s % 60)
    }

    companion object {
        const val CHANNEL_TIMER = "timer"
        const val CHANNEL_ALERT = "timer_alerts"
        const val ID_ONGOING = 1001
        const val ID_ALERT = 1002
        const val CHANNEL_DISCREET = "timer_alerts_discreet"
        private const val SCREEN_WAKE_MS = 5_000L
        /** One short tap: wait 0 ms, vibrate 60 ms. */
        private val DISCREET_VIBRATION = longArrayOf(0, 60)
        private const val DEFAULT_ACCENT = 0xFF4C8DFF.toInt()
        private const val TAG = "TimerNotifier"
    }
}
