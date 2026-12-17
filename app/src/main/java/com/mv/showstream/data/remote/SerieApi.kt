package com.mv.showstream.data.remote

import com.mv.showstream.data.model.Serie
import retrofit2.http.GET

interface SerieApi {

    @GET("shows")
    suspend fun obtenerSeries(): List<Serie>
}