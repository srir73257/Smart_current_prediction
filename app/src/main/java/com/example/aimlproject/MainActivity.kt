package com.example.aimlproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.aimlproject.Frontend.Homescreen
import com.example.aimlproject.ui.theme.AimlProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AimlProjectTheme {
                Homescreen()
            }
        }
    }
}

