package com.example.trabajonavidades_endikavaquero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.trabajonavidades_endikavaquero.ui.theme.TrabajoNavidades_EndikaVaqueroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pantalla(cuadros = sampleCuadros)
        }
    }
}

@Composable
fun Pantalla (cuadros: List<Cuadros>){

    var blancoNegro by remember { mutableStateOf(false) }
    var cuadroSelecionado by remember { mutableStateOf<Int>(0) }
    val favorito = remember { mutableStateListOf<Int>() }


}