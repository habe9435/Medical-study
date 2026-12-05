package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = ClinicalTealPrimary,
    onPrimary = ClinicalTealOnPrimary,
    primaryContainer = ClinicalTealContainer,
    onPrimaryContainer = ClinicalTealOnContainer,
    secondary = ClinicalEmeraldSecondary,
    onSecondary = ClinicalEmeraldOnSecondary,
    secondaryContainer = ClinicalEmeraldContainer,
    onSecondaryContainer = ClinicalEmeraldOnContainer,
    tertiary = ClinicalAmberTertiary,
    onTertiary = ClinicalAmberOnTertiary,
    tertiaryContainer = ClinicalAmberContainer,
    onTertiaryContainer = ClinicalAmberOnContainer,
    background = ClinicalBackgroundLight,
    onBackground = ClinicalOnBackgroundLight,
    surface = ClinicalSurfaceLight,
    onSurface = ClinicalOnBackgroundLight,
    surfaceVariant = ClinicalSurfaceVariantLight,
    onSurfaceVariant = ClinicalOnSurfaceVariantLight,
    outline = ClinicalOutlineLight,
    error = ClinicalErrorLight,
    onError = Color.White,
    errorContainer = ClinicalErrorContainerLight,
    onErrorContainer = ClinicalOnErrorContainerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = ClinicalTealPrimaryDark,
    onPrimary = ClinicalTealOnPrimaryDark,
    primaryContainer = ClinicalTealContainerDark,
    onPrimaryContainer = ClinicalTealOnContainerDark,
    secondary = ClinicalEmeraldSecondaryDark,
    onSecondary = ClinicalEmeraldOnSecondaryDark,
    secondaryContainer = ClinicalEmeraldContainerDark,
    onSecondaryContainer = ClinicalEmeraldOnContainerDark,
    tertiary = ClinicalAmberTertiaryDark,
    onTertiary = ClinicalAmberOnTertiaryDark,
    tertiaryContainer = ClinicalAmberContainerDark,
    onTertiaryContainer = ClinicalAmberOnContainerDark,
    background = ClinicalBackgroundDark,
    onBackground = ClinicalOnBackgroundDark,
    surface = ClinicalSurfaceDark,
    onSurface = ClinicalOnBackgroundDark,
    surfaceVariant = ClinicalSurfaceVariantDark,
    onSurfaceVariant = ClinicalOnSurfaceVariantDark,
    outline = ClinicalOutlineDark,
    error = ClinicalErrorDark,
    onError = Color(0xFF450A0A),
    errorContainer = ClinicalErrorContainerDark,
    onErrorContainer = ClinicalOnErrorContainerDark
)

@Immutable
data class MedSemanticColors(
    val success: Color,
    val successContainer: Color,
    val localEthio: Color,
    val localEthioContainer: Color,
    val globalStandard: Color,
    val globalStandardContainer: Color
)

val LocalMedSemanticColors = staticCompositionLocalOf {
    MedSemanticColors(
        success = SuccessGreenLight,
        successContainer = SuccessContainerLight,
        localEthio = LocalEthioGoldLight,
        localEthioContainer = LocalEthioContainerLight,
        globalStandard = GlobalIndigoLight,
        globalStandardContainer = GlobalIndigoContainerLight
    )
}

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MedMasteryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (darkTheme) {
        MedSemanticColors(
            success = SuccessGreenDark,
            successContainer = SuccessContainerDark,
            localEthio = LocalEthioGoldDark,
            localEthioContainer = LocalEthioContainerDark,
            globalStandard = GlobalIndigoDark,
            globalStandardContainer = GlobalIndigoContainerDark
        )
    } else {
        MedSemanticColors(
            success = SuccessGreenLight,
            successContainer = SuccessContainerLight,
            localEthio = LocalEthioGoldLight,
            localEthioContainer = LocalEthioContainerLight,
            globalStandard = GlobalIndigoLight,
            globalStandardContainer = GlobalIndigoContainerLight
        )
    }

    CompositionLocalProvider(LocalMedSemanticColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
