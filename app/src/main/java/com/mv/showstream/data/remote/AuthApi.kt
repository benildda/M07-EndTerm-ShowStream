package com.mv.showstream.data.remote

import com.mv.showstream.data.model.CredencialesLogin
import com.mv.showstream.data.model.RespuestaLogin
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface AuthApi {

    @Headers("Content-Type: application/json")
    @POST("login")
    suspend fun login(
        @Header("X-Api-Key") claveApi: String,
        @Body credenciales: CredencialesLogin
    ): Response<RespuestaLogin>
}