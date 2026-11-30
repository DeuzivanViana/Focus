package com.focus.core.designsystem.theme

import androidx.compose.ui.graphics.Color
import com.focus.core.model.AppTheme

/*
 * Tinted palettes for the color themes. Each one keeps the exact OKLCH lightness steps of the
 * classic neutral palette (so contrast, elevation and hierarchy stay the same) and only rotates
 * the hue and raises the chroma slightly. That is what keeps the dark variants harmonious:
 * every surface, outline and text tone shares one hue, and nothing gets brighter or louder.
 * Secondary text stays above 4.5:1 on cards in every variant (WCAG AA).
 */

// Ocean: deep navy, cool blue-grey text.
private val OceanDark = DarkPalette.copy(
    background = Color(0xFF070D11),
    surface = Color(0xFF0F191F),
    surfaceRaised = Color(0xFF131F28),
    surfaceHigh = Color(0xFF192934),
    outline = Color(0xFF192934),
    outlineStrong = Color(0xFF283E4D),
    textPrimary = Color(0xFFE6EFF5),
    textSecondary = Color(0xFF7291A6),
    textTertiary = Color(0xFF435F73),
    comparison = Color(0xFF557389),
)
private val OceanOled = OledPalette.copy(
    background = Color(0xFF000000),
    surface = Color(0xFF0A1014),
    surfaceRaised = Color(0xFF0D171D),
    surfaceHigh = Color(0xFF131F28),
    outline = Color(0xFF131F28),
    outlineStrong = Color(0xFF1E313E),
    textPrimary = Color(0xFFDBE6EF),
    textSecondary = Color(0xFF7291A6),
    textTertiary = Color(0xFF435F73),
    comparison = Color(0xFF557389),
)
private val OceanLight = LightPalette.copy(
    background = Color(0xFFE8F3FC),
    surface = Color(0xFFFBFEFF),
    surfaceRaised = Color(0xFFFBFEFF),
    surfaceHigh = Color(0xFFDEEDF8),
    outline = Color(0xFFDEEDF8),
    outlineStrong = Color(0xFFBCD4E5),
    textPrimary = Color(0xFF0B151B),
    textSecondary = Color(0xFF446379),
    textTertiary = Color(0xFF7C9AAF),
    comparison = Color(0xFF8BA9BE),
)

// Forest: pine-tinted greys, sage text.
private val ForestDark = DarkPalette.copy(
    background = Color(0xFF080E0B),
    surface = Color(0xFF111A15),
    surfaceRaised = Color(0xFF15211A),
    surfaceHigh = Color(0xFF1B2B22),
    outline = Color(0xFF1B2B22),
    outlineStrong = Color(0xFF2B4035),
    textPrimary = Color(0xFFE7F0EB),
    textSecondary = Color(0xFF779484),
    textTertiary = Color(0xFF476253),
    comparison = Color(0xFF597767),
)
private val ForestOled = OledPalette.copy(
    background = Color(0xFF000000),
    surface = Color(0xFF0B110E),
    surfaceRaised = Color(0xFF0F1813),
    surfaceHigh = Color(0xFF15211A),
    outline = Color(0xFF15211A),
    outlineStrong = Color(0xFF213329),
    textPrimary = Color(0xFFDDE8E1),
    textSecondary = Color(0xFF779484),
    textTertiary = Color(0xFF476253),
    comparison = Color(0xFF597767),
)
private val ForestLight = LightPalette.copy(
    background = Color(0xFFEAF5EE),
    surface = Color(0xFFFBFEFD),
    surfaceRaised = Color(0xFFFBFEFD),
    surfaceHigh = Color(0xFFE1EFE6),
    outline = Color(0xFFE1EFE6),
    outlineStrong = Color(0xFFC0D7C9),
    textPrimary = Color(0xFF0D1611),
    textSecondary = Color(0xFF496756),
    textTertiary = Color(0xFF809D8D),
    comparison = Color(0xFF8FAC9C),
)

// Lavender: dusky violet greys.
private val LavenderDark = DarkPalette.copy(
    background = Color(0xFF0D0B11),
    surface = Color(0xFF19151F),
    surfaceRaised = Color(0xFF1F1B27),
    surfaceHigh = Color(0xFF292333),
    outline = Color(0xFF292333),
    outlineStrong = Color(0xFF3E364C),
    textPrimary = Color(0xFFEFECF5),
    textSecondary = Color(0xFF9086A5),
    textTertiary = Color(0xFF5F5571),
    comparison = Color(0xFF736988),
)
private val LavenderOled = OledPalette.copy(
    background = Color(0xFF000000),
    surface = Color(0xFF100E14),
    surfaceRaised = Color(0xFF17131D),
    surfaceHigh = Color(0xFF1F1B27),
    outline = Color(0xFF1F1B27),
    outlineStrong = Color(0xFF312B3E),
    textPrimary = Color(0xFFE6E2EF),
    textSecondary = Color(0xFF9086A5),
    textTertiary = Color(0xFF5F5571),
    comparison = Color(0xFF736988),
)
private val LavenderLight = LightPalette.copy(
    background = Color(0xFFF3EFFC),
    surface = Color(0xFFFEFDFF),
    surfaceRaised = Color(0xFFFEFDFF),
    surfaceHigh = Color(0xFFEDE8F7),
    outline = Color(0xFFEDE8F7),
    outlineStrong = Color(0xFFD3CBE4),
    textPrimary = Color(0xFF15111B),
    textSecondary = Color(0xFF635978),
    textTertiary = Color(0xFF998FAE),
    comparison = Color(0xFFA89EBD),
)

// Mocha: warm roasted browns, cream text.
private val MochaDark = DarkPalette.copy(
    background = Color(0xFF110B07),
    surface = Color(0xFF1E1510),
    surfaceRaised = Color(0xFF261B13),
    surfaceHigh = Color(0xFF31231A),
    outline = Color(0xFF31231A),
    outlineStrong = Color(0xFF4A3629),
    textPrimary = Color(0xFFF4ECE6),
    textSecondary = Color(0xFFA28673),
    textTertiary = Color(0xFF6E5544),
    comparison = Color(0xFF856856),
)
private val MochaOled = OledPalette.copy(
    background = Color(0xFF000000),
    surface = Color(0xFF140E0A),
    surfaceRaised = Color(0xFF1C130E),
    surfaceHigh = Color(0xFF261B13),
    outline = Color(0xFF261B13),
    outlineStrong = Color(0xFF3C2A1F),
    textPrimary = Color(0xFFEEE2DB),
    textSecondary = Color(0xFFA28673),
    textTertiary = Color(0xFF6E5544),
    comparison = Color(0xFF856856),
)
private val MochaLight = LightPalette.copy(
    background = Color(0xFFFBEFE8),
    surface = Color(0xFFFFFDFB),
    surfaceRaised = Color(0xFFFFFDFB),
    surfaceHigh = Color(0xFFF6E8DE),
    outline = Color(0xFFF6E8DE),
    outlineStrong = Color(0xFFE2CBBC),
    textPrimary = Color(0xFF1A110C),
    textSecondary = Color(0xFF755845),
    textTertiary = Color(0xFFAB8F7C),
    comparison = Color(0xFFBA9E8B),
)

// Sakura: muted plum greys with a soft pink cast.
private val SakuraDark = DarkPalette.copy(
    background = Color(0xFF110A0C),
    surface = Color(0xFF1E1418),
    surfaceRaised = Color(0xFF26191E),
    surfaceHigh = Color(0xFF322127),
    outline = Color(0xFF322127),
    outlineStrong = Color(0xFF4A333C),
    textPrimary = Color(0xFFF5EAEE),
    textSecondary = Color(0xFFA3818D),
    textTertiary = Color(0xFF6F515C),
    comparison = Color(0xFF866470),
)
private val SakuraOled = OledPalette.copy(
    background = Color(0xFF000000),
    surface = Color(0xFF140D0F),
    surfaceRaised = Color(0xFF1C1216),
    surfaceHigh = Color(0xFF26191E),
    outline = Color(0xFF26191E),
    outlineStrong = Color(0xFF3C282F),
    textPrimary = Color(0xFFEEE0E5),
    textSecondary = Color(0xFFA3818D),
    textTertiary = Color(0xFF6F515C),
    comparison = Color(0xFF866470),
)
private val SakuraLight = LightPalette.copy(
    background = Color(0xFFFBEDF2),
    surface = Color(0xFFFFFCFD),
    surfaceRaised = Color(0xFFFFFCFD),
    surfaceHigh = Color(0xFFF7E5EB),
    outline = Color(0xFFF7E5EB),
    outlineStrong = Color(0xFFE3C8D1),
    textPrimary = Color(0xFF1A1014),
    textSecondary = Color(0xFF755460),
    textTertiary = Color(0xFFAC8A96),
    comparison = Color(0xFFBB99A5),
)

/** Neutral palette for [theme] in the current mode. The classic theme is the original grey. */
fun paletteFor(theme: AppTheme, dark: Boolean, oled: Boolean): FocusPalette = when (theme) {
    AppTheme.CLASSIC -> pick(dark, oled, DarkPalette, OledPalette, LightPalette)
    AppTheme.OCEAN -> pick(dark, oled, OceanDark, OceanOled, OceanLight)
    AppTheme.FOREST -> pick(dark, oled, ForestDark, ForestOled, ForestLight)
    AppTheme.LAVENDER -> pick(dark, oled, LavenderDark, LavenderOled, LavenderLight)
    AppTheme.MOCHA -> pick(dark, oled, MochaDark, MochaOled, MochaLight)
    AppTheme.SAKURA -> pick(dark, oled, SakuraDark, SakuraOled, SakuraLight)
}

private fun pick(dark: Boolean, oled: Boolean, d: FocusPalette, o: FocusPalette, l: FocusPalette) = when {
    !dark -> l
    oled -> o
    else -> d
}
