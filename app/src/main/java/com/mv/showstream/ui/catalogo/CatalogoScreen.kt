package com.mv.showstream.ui.catalogo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.mv.showstream.viewmodel.CatalogoViewModel


@Composable
fun CatalogoScreen(
    alCerrarSesion: () -> Unit,
    alSeleccionarSerie: (Int) -> Unit,
    modelo: CatalogoViewModel = viewModel()
) {

    LaunchedEffect(modelo.sesionCerrada) {
        if (modelo.sesionCerrada) {
            alCerrarSesion()
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ShowStream",
                    fontSize = 24.sp,
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = { modelo.cerrarSesion() },
                    enabled = !modelo.cargando
                ) {
                    Text("Cerrar sesión")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {

                if (modelo.cargando) {

                    CircularProgressIndicator()

                } else if (modelo.mensajeError != null) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = modelo.mensajeError ?: "",
                            modifier = Modifier.semantics {
                                liveRegion = LiveRegionMode.Polite
                            }
                        )

                        Button(
                            onClick = { modelo.cargarSeries() }
                        ) {
                            Text("Reintentar")
                        }
                    }

                } else {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(modelo.series) { serie ->

                            Card(
                                onClick = {
                                    alSeleccionarSerie(serie.id)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    AsyncImage(
                                        model = serie.imagenMedium,
                                        contentDescription = "Póster de " + serie.name,
                                        placeholder = painterResource(
                                            android.R.drawable.ic_menu_gallery
                                        ),
                                        error = painterResource(
                                            android.R.drawable.ic_menu_gallery
                                        ),
                                        fallback = painterResource(
                                            android.R.drawable.ic_menu_gallery
                                        ),
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.size(70.dp, 100.dp)
                                    )

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Text(
                                        text = serie.name,
                                        fontSize = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
