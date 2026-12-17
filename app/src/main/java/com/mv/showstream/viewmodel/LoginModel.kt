package com.mv.showstream.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mv.showstream.data.repository.AuthRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) :
    AndroidViewModel(application) {


    private val repositorio = AuthRepository(application)

    var cargando by mutableStateOf(false)
        private set

    var errorEmail by mutableStateOf<String?>(null)
        private set

    var errorPassword by mutableStateOf<String?>(null)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var autenticado by mutableStateOf(false)
        private set

    fun iniciarSesion(email: String, password: String) {

        if (cargando) return

        errorEmail = if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
            "Introduce un correo electrónico válido"
        } else null

        errorPassword = if (password.isBlank()) {
            "Introduce la contraseña"
        } else null

        if (errorEmail != null || errorPassword != null) {
            return
        }

        viewModelScope.launch {

            cargando = true
            mensajeError = null

            try {

                autenticado = repositorio.iniciarSesion(
                    email.trim(),
                    password
                )

                if (!autenticado) {
                    mensajeError = "No se ha podido iniciar sesión. Revisa tus credenciales."
                }

            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                mensajeError = "Error de conexión. Inténtalo de nuevo."
            } finally {
                cargando = false
            }
        }
    }

    fun limpiarError() {
        mensajeError = null
    }
}