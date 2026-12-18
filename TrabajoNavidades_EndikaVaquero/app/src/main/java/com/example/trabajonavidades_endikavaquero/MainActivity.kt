package com.example.trabajonavidades_endikavaquero

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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


@Preview(showBackground = true)
@Composable
private fun GalleryScreenPreview() {
    MaterialTheme {
        Pantalla(cuadros = sampleCuadros)
    }
}

@Composable
fun Pantalla (cuadros: List<Cuadros>){

    var blancoNegro by remember { mutableStateOf(false) }
    var cuadroSelecionado by remember { mutableStateOf<Int>(0) }
    val favorito = remember { mutableStateListOf<Int>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 15.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column{Text(
                text = "Explorador de Arte",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${cuadros.size} obras - ${favorito.size} favoritos",
                style = MaterialTheme.typography.bodyMedium
            )}
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "B/N "
                )
                Switch(checked = blancoNegro, onCheckedChange = {})
            }
        }
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)){

        }
    }

}

@Composable
fun CuadroCard(
cuadro : Cuadros,
esblancoNegro: Boolean
){
    Card(modifier = Modifier
        .fillMaxWidth()
        .graphicsLayer{
        }
    ){

    }
}