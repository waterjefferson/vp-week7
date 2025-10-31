package com.jefferson.week7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jefferson.week7.soal1.View.WeatherAppScreen

class MainActivity : ComponentActivity() {
    // Use your API key
    private val apiKey = "aea2c67ae8df1dd5ab473e23b7da90be"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherAppScreen(apiKey)
        }
    }
}