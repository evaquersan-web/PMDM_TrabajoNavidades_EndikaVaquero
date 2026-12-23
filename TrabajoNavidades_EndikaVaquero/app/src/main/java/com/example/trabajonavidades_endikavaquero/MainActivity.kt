package com.example.trabajonavidades_endikavaquero

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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
    var cuadroSeleccionado by remember { mutableStateOf<Int?>(null) }
    var favoritos by rememberSaveable { mutableStateOf(intArrayOf()) }

    val filtroBlancoNegro = remember { ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) } )}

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
                text = "${cuadros.size} obras - ${favoritos.size} favoritos",
                style = MaterialTheme.typography.bodyMedium
            )}
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "B/N "
                )
                Switch(checked = blancoNegro, onCheckedChange = {blancoNegro = it})
            }
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cuadros) { cuadro ->
                Card(modifier = Modifier.fillMaxWidth(),
                    onClick = {cuadroSeleccionado = if (cuadroSeleccionado==cuadro.id)
                        null else cuadro.id}) {
                    Image(painter = painterResource(id = cuadro.imagen as Int),
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth().aspectRatio(1f),
                        contentScale = ContentScale.Crop)
                    Column(
                        modifier = Modifier.padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = cuadro.titulo)

                        if (cuadroSeleccionado == cuadro.id) {
                            Text(text = cuadro.artista)
                            Text(text = cuadro.anyo)
                            Text(text = cuadro.tecnica)
                            Text(text = cuadro.museo)
                        }
            }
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
    }}}