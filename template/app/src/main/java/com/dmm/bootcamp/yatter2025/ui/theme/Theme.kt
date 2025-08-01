package com.dmm.bootcamp.yatter2025.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable

private val darkColorScheme = darkColors(
  primary = YatterMediumGray,
  primaryVariant = YatterDarkGray,
  secondary = YatterLightGray,
  secondaryVariant = YatterMediumGray,
  background = YatterVeryDark,
  surface = YatterDarkGray,
  error = YatterError,
  onPrimary = YatterVeryDark,
  onSecondary = YatterVeryDark,
  onBackground = YatterLightGray,
  onSurface = YatterLightGray,
  onError = White
)

private val lightColorScheme = lightColors(
  primary = YatterDarkGray,
  primaryVariant = YatterVeryDark,
  secondary = YatterMediumGray,
  secondaryVariant = YatterDarkGray,
  background = White,
  surface = YatterLightGray,
  error = YatterError,
  onPrimary = White,
  onSecondary = YatterVeryDark,
  onBackground = YatterVeryDark,
  onSurface = YatterVeryDark,
  onError = White
)

@Composable
fun Yatter2025Theme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme =
    if (darkTheme) darkColorScheme else lightColorScheme

  MaterialTheme(
    colors = colorScheme,
    typography = Typography,
    content = content
  )
}
