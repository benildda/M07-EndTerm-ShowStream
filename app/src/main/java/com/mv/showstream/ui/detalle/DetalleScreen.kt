package com.mv.showstream.ui.detalle

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.text.HtmlCompat
import coil3.compose.AsyncImage
import com.mv.showstream.data.local.SerieEntity

@Composable
fun DetalleScreen(
    serie: SerieEntity,
    alVolver: () -> Unit
) {

    val contexto = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = alVolver) {
            Text("Volver")
        }

        Spacer(modifier = Modifier.height(16.dp))

        AsyncImage(
            model = serie.imagenOriginal ?: serie.imagenMedium,
            contentDescription = "Póster de " + serie.name,
            fallback = painterResource(android.R.drawable.ic_menu_gallery),
            error = painterResource(android.R.drawable.ic_menu_gallery),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = serie.name,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Géneros: " + serie.genres)
        Text("Estreno: " + (serie.premiered ?: "Desconocido"))
        Text("Puntuación: " + (serie.rating ?: "Sin valorar"))
        Text("Estado: " + (serie.status ?: "Desconocido"))
        Text("Idioma: " + (serie.language ?: "Desconocido"))

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Descripción",
            fontSize = 22.sp
        )

        Text(
            text = HtmlCompat.fromHtml(
                serie.summary ?: "Sin descripción",
                HtmlCompat.FROM_HTML_MODE_LEGACY
            ).toString()
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (!serie.officialSite.isNullOrBlank()) {

            Button(
                onClick = {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(serie.officialSite)
                    )

                    contexto.startActivity(intent)
                }
            ) {
                Text("Más info (sitio oficial)")
            }
        }
    }
}