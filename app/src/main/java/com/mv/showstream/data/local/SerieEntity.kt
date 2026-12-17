package com.mv.showstream.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "series")
data class SerieEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val genres: String,
    val status: String?,
    val premiered: String?,
    val language: String?,
    val summary: String?,
    val officialSite: String?,
    val imagenMedium: String?,
    val imagenOriginal: String?,
    val rating: Double?
)