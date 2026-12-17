package com.mv.showstream.data.model

data class Serie(
    val id: Int,
    val name: String,
    val genres: List<String>,
    val status: String?,
    val premiered: String?,
    val language: String?,
    val summary: String?,
    val officialSite: String?,
    val image: Imagen?,
    val rating: Puntuacion?
)

data class Imagen(
    val medium: String?,
    val original: String?
)

data class Puntuacion(
    val average: Double?
)