package com.mv.showstream.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mv.showstream.data.repository.AuthRepository
import com.mv.showstream.ui.splash.SplashScreen
import com.mv.showstream.ui.login.LoginScreen
import com.mv.showstream.ui.catalogo.CatalogoScreen
import com.mv.showstream.ui.detalle.DetalleScreen
import com.mv.showstream.viewmodel.CatalogoViewModel

@Composable
fun Navegacion() {

    val navController = rememberNavController()
    val contexto = LocalContext.current

    val repositorio = remember {
        AuthRepository(contexto.applicationContext)
    }

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            SplashScreen(
                alFinalizar = {

                    val destino = if (repositorio.sesionActiva()) {
                        "catalogo"
                    } else {
                        "login"
                    }

                    navController.navigate(destino) {
                        popUpTo("splash") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("login") {
            LoginScreen(
                alIniciarSesion = {
                    navController.navigate("catalogo") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("catalogo") {

            CatalogoScreen(
                alCerrarSesion = {
                    navController.navigate("login") {
                        popUpTo("catalogo") {
                            inclusive = true
                        }
                    }
                },
                alSeleccionarSerie = { id ->
                    navController.navigate("detalle/" + id)
                }
            )
        }

        composable("detalle/{id}") { entrada ->

            val id = entrada.arguments
                ?.getString("id")
                ?.toIntOrNull()

            val entradaCatalogo = remember(entrada) {
                navController.getBackStackEntry("catalogo")
            }

            val modelo: CatalogoViewModel = viewModel(
                viewModelStoreOwner = entradaCatalogo
            )

            val serie = modelo.series.find {
                it.id == id
            }

            if (serie != null) {
                DetalleScreen(
                    serie = serie,
                    alVolver = {
                        navController.popBackStack()
                    }
                )
            } else if (modelo.cargando) {
                Text("Cargando serie...")
            } else {
                Text("Serie no encontrada")
            }
        }
    }
}