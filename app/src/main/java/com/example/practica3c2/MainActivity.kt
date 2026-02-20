package com.example.practica3c2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.practica3c2.core.ui.theme.Practica3C2Theme
import com.example.practica3c2.features.JsonApi.presentationes.screens.RecipesScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica3C2Theme {
                RecipesScreen()
            }
        }
    }
}
