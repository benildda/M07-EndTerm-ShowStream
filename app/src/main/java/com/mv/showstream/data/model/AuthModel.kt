package com.mv.showstream.data.model

data class CredencialesLogin(
    val email: String,
    val password: String
)

data class RespuestaLogin(
    val ok: Boolean,
    val message: String?,
    val token: String?
)