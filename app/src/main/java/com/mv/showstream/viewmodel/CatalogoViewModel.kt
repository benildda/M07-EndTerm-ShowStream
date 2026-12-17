package com.mv.showstream.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mv.showstream.data.local.SerieEntity
import com.mv.showstream.data.repository.SerieRepository
import com.mv.showstream.data.repository.AuthRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class CatalogoViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repositorio = SerieRepository(application)
    private val authRepository = AuthRepository(application)

    var series by mutableStateOf<List<SerieEntity>>(emptyList())
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var sesionCerrada by mutableStateOf(false)
        private set

    init {
        cargarSeries()
    }

    fun cargarSeries() {

        if (cargando) return

        cargando = true
        mensajeError = null

        viewModelScope.launch {
            try {
                series = repositorio.obtenerSeries()

            } catch (error: CancellationException) {
                throw error

            } catch (error: Exception) {
                try {
                    series = repositorio.obtenerSeriesLocales()

                    if (series.isEmpty()) {
                        mensajeError = "Error al cargar. Verifica tu conexión."
                    }
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    mensajeError = "No se han podido recuperar las series."
                }

            } finally {
                cargando = false
            }
        }
    }

    fun cerrarSesion() {

        if (cargando) return

        cargando = true

        viewModelScope.launch {
            try {
                repositorio.eliminarSeries()
                authRepository.cerrarSesion()
                series = emptyList()
                sesionCerrada = true

            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                mensajeError = "No se ha podido cerrar la sesión."
            } finally {
                cargando = false
            }
        }
    }
}