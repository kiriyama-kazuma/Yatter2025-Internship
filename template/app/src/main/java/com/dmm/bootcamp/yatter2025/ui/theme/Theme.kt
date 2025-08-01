package com.dmm.bootcamp.yatter2025.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable

private val darkColorScheme = darkColors(
  // メインカラー（70%使用） - 濃い青
  primary = PrimaryBlueLight,
  primaryVariant = PrimaryBlueDark,
  onPrimary = androidx.compose.ui.graphics.Color.White,
  
  // アクセントカラー（10%使用） - ピンク
  secondary = AccentPink,
  secondaryVariant = AccentPinkDark,
  onSecondary = androidx.compose.ui.graphics.Color.White,
  
  // 背景・サーフェス（15%使用） - グレー系
  background = BaseGrayDark,
  surface = BaseGray,
  onBackground = androidx.compose.ui.graphics.Color.White,
  onSurface = androidx.compose.ui.graphics.Color.White,
  
  // エラー・強調色（5%使用） - 薄いピンク
  error = HighlightPink,
  onError = TextPrimary
)

private val lightColorScheme = lightColors(
  // メインカラー（70%使用） - 濃い青
  primary = PrimaryBlue,
  primaryVariant = PrimaryBlueDark,
  onPrimary = androidx.compose.ui.graphics.Color.White,
  
  // アクセントカラー（10%使用） - ピンク
  secondary = AccentPink,
  secondaryVariant = AccentPinkDark,
  onSecondary = androidx.compose.ui.graphics.Color.White,
  
  // 背景・サーフェス（15%使用） - 明るいグレー/白
  background = SurfaceWhite,
  surface = androidx.compose.ui.graphics.Color.White,
  onBackground = TextPrimary,
  onSurface = TextPrimary,
  
  // エラー・強調色（5%使用） - 薄いピンク
  error = HighlightPink,
  onError = TextPrimary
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
