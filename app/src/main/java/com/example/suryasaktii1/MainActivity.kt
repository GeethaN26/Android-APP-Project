package com.example.suryasaktii1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.suryasaktii1.navigation.AppNavigation
import com.example.suryasaktii1.ui.theme.SuryaShaktiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SuryaShaktiTheme {
                AppNavigation()
            }
        }
    }
}