package com.example.homeworkandroidscreens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.homeworkandroidscreens.ui.theme.HomeWorkAndroidScreensTheme
import com.example.homeworkandroidscreens.view.Screen1


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeWorkAndroidScreensTheme {
                Screen1()
            }
        }
    }
}