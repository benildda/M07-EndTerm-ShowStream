package com.mv.showstream.data.repository

import android.content.Context
import com.mv.showstream.BuildConfig
import com.mv.showstream.data.model.CredencialesLogin
import com.mv.showstream.data.remote.AuthApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AuthRepository(context: Context) {

    private val preferencias = context.getSharedPreferences(
        "sesion",
        Context.MODE_PRIVATE
    )

    private val api = Retrofit.Builder()
        .baseUrl("https://authfunction-vqjksimkta-ew.a.run.app/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(AuthApi::class.java)

    suspend fun iniciarSesion(
        email: String,
        password: String
    ): Boolean {

        val respuesta = api.login(
            BuildConfig.AUTH_API_KEY,
            CredencialesLogin(email, password)
        )
        println(respuesta.code())

        val correcto = respuesta.isSuccessful &&
                respuesta.body()?.ok == true

        if (correcto) {
            preferencias.edit()
                .putBoolean("autenticado", true)
                .apply()
        }

        return correcto
    }

    fun sesionActiva(): Boolean {
        return preferencias.getBoolean("autenticado", false)
    }

    fun cerrarSesion() {
        preferencias.edit().clear().apply()
    }
}