package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val HistoLabLightColorScheme = lightColorScheme(
    primary = HistoNavy,
    onPrimary = HistoWarmWhite,
    primaryContainer = HistoNavyLight,
    onPrimaryContainer = HistoWarmWhite,
    secondary = HistoTeal,
    onSecondary = HistoPureWhite,
    secondaryContainer = HistoTealSoft,
    onSecondaryContainer = HistoTealDark,
    tertiary = HistoSuccess,
    onTertiary = HistoPureWhite,
    tertiaryContainer = HistoSuccessContainer,
    onTertiaryContainer = HistoSuccess,
    error = HistoError,
    onError = HistoPureWhite,
    errorContainer = HistoErrorContainer,
    onErrorContainer = HistoError,
    background = HistoWarmWhite,
    onBackground = HistoDarkText,
    surface = HistoWarmWhite,
    onSurface = HistoDarkText,
    surfaceVariant = HistoSoftGray,
    onSurfaceVariant = HistoMutedText,
    surfaceContainerLowest = HistoPureWhite,
    surfaceContainerLow = ColorTokens.SurfaceLow,
    surfaceContainer = HistoSoftGray,
    surfaceContainerHigh = ColorTokens.SurfaceHigh,
    outline = HistoBorder,
    outlineVariant = HistoSoftGray
)

private object ColorTokens {
    val SurfaceLow = androidx.compose.ui.graphics.Color(0xFFF2F4F3)
    val SurfaceHigh = androidx.compose.ui.graphics.Color(0xFFDEE4E8)
}

val HistoLabShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun HistoLabTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HistoLabLightColorScheme,
        typography = HistoLabTypography,
        shapes = HistoLabShapes,
        content = content
    )
}
