package com.motosurimbo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.motosurimbo.presentation.navigation.NavGraph
import com.motosurimbo.ui.theme.MotoSurimboAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Esto hace que la app se vea detrás de la barra de estado (moderno)

        setContent {
            MotoSurimboAppTheme {
                // Usamos Surface para aplicar el color de fondo del tema automáticamente
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llama directo al NavGraph.
                    // El padding se maneja DENTRO de cada Screen con sus propios Scaffolds.
                    NavGraph()
                }
            }
        }
    }
}