package com.dmm.bootcamp.yatter2025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.dmm.bootcamp.yatter2025.ui.MainApp
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // スプラッシュスクリーンを設定
        installSplashScreen()
        
        super.onCreate(savedInstanceState)
        
        setContent {
            Yatter2025Theme {
                MainApp()
            }
        }
    }
}