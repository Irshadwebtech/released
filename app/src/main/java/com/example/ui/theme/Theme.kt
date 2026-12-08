package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PortalLightColorScheme =
  lightColorScheme(
    primary = PortalEmerald,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD9F2E4),
    onPrimaryContainer = PortalEmeraldPressed,
    secondary = PortalInfoBlue,
    onSecondary = Color.White,
    background = PortalBackground,
    onBackground = PortalTextPrimary,
    surface = PortalSurface,
    onSurface = PortalTextPrimary,
    surfaceVariant = PortalSurfaceSubtle,
    onSurfaceVariant = PortalTextSecondary,
    outline = PortalFieldBorder,
    error = PortalErrorRed,
    onError = Color.White,
  )

@Composable
fun HRPortalTheme(content: @Composable () -> Unit) {
  MaterialTheme(colorScheme = PortalLightColorScheme, typography = Typography, content = content)
}
