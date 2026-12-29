package com.smartstore.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.smartstore.app.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/* ─── Brand Core ─────────────────────────────────────────────────────────── */
val NavyHeroStart = Color(0xFF07111F)
val NavyHeroEnd   = Color(0xFF152A4A)
val CyanAccent    = Color(0xFF22D3EE)
val BluePrimary   = Color(0xFF3B82F6)
val EmeraldProfit = Color(0xFF10B981)
val AmberWarn     = Color(0xFFF59E0B)
val RoseAlert     = Color(0xFFEF4444)

/* ─── Semantic tokens (success / warn / danger / archive / borders) ─────── */
@Immutable
data class SmartStoreSemanticColors(
    val archiveBg: Color,
    val archiveIcon: Color,
    val archiveFg: Color,
    val successFg: Color,
    val successBg: Color,
    val warnFg: Color,
    val warnBg: Color,
    val dangerFg: Color,
    val dangerBg: Color,
    val cardBorder: Color,
    val subtleSurface: Color,
    val elevatedSurface: Color,
    val heroOverlay: Color,
    val dividerSoft: Color
)

private val LightSemanticColors = SmartStoreSemanticColors(
    archiveBg     = Color(0xFFFFF7E6),
    archiveIcon   = Color(0xFFB45309),
    archiveFg     = Color(0xFF78350F),
    successFg     = Color(0xFF047857),
    successBg     = EmeraldProfit.copy(alpha = 0.10f),
    warnFg        = Color(0xFFB45309),
    warnBg        = AmberWarn.copy(alpha = 0.12f),
    dangerFg      = Color(0xFFDC2626),
    dangerBg      = RoseAlert.copy(alpha = 0.10f),
    cardBorder    = Color(0xFFE2E8F0),
    subtleSurface = Color(0xFFF8FAFC),
    elevatedSurface = Color(0xFFFFFFFF),
    heroOverlay   = Color(0xFF0B1628),
    dividerSoft   = Color(0xFFEEF2F7)
)

private val DarkSemanticColors = SmartStoreSemanticColors(
    archiveBg     = Color(0xFF2A210C),
    archiveIcon   = Color(0xFFFBBF24),
    archiveFg     = Color(0xFFFDE68A),
    successFg     = Color(0xFF34D399),
    successBg     = Color(0xFF10B981).copy(alpha = 0.14f),
    warnFg        = Color(0xFFFBBF24),
    warnBg        = Color(0xFFF59E0B).copy(alpha = 0.14f),
    dangerFg      = Color(0xFFF87171),
    dangerBg      = Color(0xFFEF4444).copy(alpha = 0.14f),
    cardBorder    = Color(0xFF1C2A42),
    subtleSurface = Color(0xFF0F1A2C),
    elevatedSurface = Color(0xFF152033),
    heroOverlay   = Color(0xFF060D18),
    dividerSoft   = Color(0xFF1A2740)
)

val LocalSmartStoreColors = staticCompositionLocalOf { LightSemanticColors }

/* ─── Light scheme ───────────────────────────────────────────────────────── */
private val LightColors = lightColorScheme(
    primary            = BluePrimary,
    onPrimary          = Color.White,
    primaryContainer   = Color(0xFFDBEAFE),
    onPrimaryContainer = Color(0xFF1E3A8A),
    secondary          = Color(0xFF0891B2),
    onSecondary        = Color.White,
    secondaryContainer = Color(0xFFCFFAFE),
    onSecondaryContainer = Color(0xFF164E63),
    tertiary           = EmeraldProfit,
    onTertiary         = Color.White,
    tertiaryContainer  = Color(0xFFD1FAE5),
    onTertiaryContainer = Color(0xFF065F46),
    background         = Color(0xFFF1F5F9),
    onBackground       = Color(0xFF0B1220),
    surface            = Color(0xFFFFFFFF),
    onSurface          = Color(0xFF0B1220),
    surfaceVariant     = Color(0xFFE8EEF6),
    onSurfaceVariant   = Color(0xFF475569),
    surfaceContainerLowest  = Color(0xFFFFFFFF),
    surfaceContainerLow     = Color(0xFFF8FAFC),
    surfaceContainer        = Color(0xFFF1F5F9),
    surfaceContainerHigh    = Color(0xFFE8EEF6),
    surfaceContainerHighest = Color(0xFFE2E8F0),
    outline            = Color(0xFFCBD5E1),
    outlineVariant     = Color(0xFFE2E8F0),
    error              = RoseAlert,
    onError            = Color.White,
    errorContainer     = Color(0xFFFEE2E2),
    onErrorContainer   = Color(0xFF991B1B),
    inverseSurface     = Color(0xFF1E293B),
    inverseOnSurface   = Color(0xFFF1F5F9),
    inversePrimary     = Color(0xFF93C5FD),
    scrim              = Color(0xFF0B1220)
)

/* ─── Dark scheme ────────────────────────────────────────────────────────── */
private val DarkColors = darkColorScheme(
    primary            = Color(0xFF60A5FA),
    onPrimary          = Color(0xFF0A1628),
    primaryContainer   = Color(0xFF1B3568),
    onPrimaryContainer = Color(0xFFDBEAFE),
    secondary          = CyanAccent,
    onSecondary        = Color(0xFF062C42),
    secondaryContainer = Color(0xFF0E3A4A),
    onSecondaryContainer = Color(0xFFCFFAFE),
    tertiary           = Color(0xFF34D399),
    onTertiary         = Color(0xFF053E2E),
    tertiaryContainer  = Color(0xFF064E3B),
    onTertiaryContainer = Color(0xFFA7F3D0),
    background         = Color(0xFF070C16),
    onBackground       = Color(0xFFF1F5F9),
    surface            = Color(0xFF0E1626),
    onSurface          = Color(0xFFF1F5F9),
    surfaceVariant     = Color(0xFF162338),
    onSurfaceVariant   = Color(0xFF94A3B8),
    surfaceContainerLowest  = Color(0xFF070C16),
    surfaceContainerLow     = Color(0xFF0E1626),
    surfaceContainer        = Color(0xFF121C2E),
    surfaceContainerHigh    = Color(0xFF18253E),
    surfaceContainerHighest = Color(0xFF1E2D4A),
    outline            = Color(0xFF2B3B5A),
    outlineVariant     = Color(0xFF1C2A42),
    error              = Color(0xFFF87171),
    onError            = Color(0xFF450A0A),
    errorContainer     = Color(0xFF7F1D1D),
    onErrorContainer   = Color(0xFFFECACA),
    inverseSurface     = Color(0xFFE2E8F0),
    inverseOnSurface   = Color(0xFF1E293B),
    inversePrimary     = Color(0xFF1E40AF),
    scrim              = Color(0xFF000000)
)

/* ─── Shapes – softer enterprise radii ───────────────────────────────────── */
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small      = RoundedCornerShape(12.dp),
    medium     = RoundedCornerShape(16.dp),
    large      = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

/* ─── Typography – Noto Kufi Arabic, tuned for clarity & financial figures ─ */
val AppFontFamily = FontFamily(
    Font(R.font.noto_kufi_arabic_regular, FontWeight.Normal),
    Font(R.font.noto_kufi_arabic_regular, FontWeight.Medium),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.SemiBold),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.Bold),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.ExtraBold)
)

private val AppTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        fontWeight = FontWeight.ExtraBold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.5).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 22.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.ExtraBold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.2).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 26.sp,
        lineHeight = 34.sp,
        fontWeight = FontWeight.ExtraBold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.3).sp
    ),
    titleLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum"
    ),
    titleMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum"
    ),
    titleSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    bodyLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 14.5.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal
    ),
    bodyMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal
    ),
    bodySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 11.5.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.Normal
    ),
    labelLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    labelMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 11.5.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
        fontFeatureSettings = "tnum"
    ),
    labelSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 10.5.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Medium,
        fontFeatureSettings = "tnum"
    )
)

@Composable
fun SmartStoreTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val semantic = if (darkTheme) DarkSemanticColors else LightSemanticColors
    CompositionLocalProvider(LocalSmartStoreColors provides semantic) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
