package com.mv.showstream.data.repository

import android.content.Context
import androidx.room.Room
import com.mv.showstream.data.local.SerieEntity
import com.mv.showstream.data.local.ShowStreamDatabase
import com.mv.showstream.data.remote.SerieApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class SerieRepository(context: Context) {

    private val baseDatos = Room.databaseBuilder(
        context.applicationContext,
        ShowStreamDatabase::class.java,
        "showstream.db"
    ).build()

    private val dao = baseDatos.serieDao()

    private val api = Retrofit.Builder()
        .baseUrl("https://api.tvmaze.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(SerieApi::class.java)

    suspend fun obtenerSeries(): List<SerieEntity> {

        val series = api.obtenerSeries()

        val registros = series.map { serie ->
            SerieEntity(
                id = serie.id,
                name = serie.name,
                genres = serie.genres.joinToString(", "),
                status = serie.status,
                premiered = serie.premiered,
                language = serie.language,
                summary = serie.summary,
                officialSite = serie.officialSite,
                imagenMedium = serie.image?.medium,
                imagenOriginal = serie.image?.original,
                rating = serie.rating?.average
            )
        }

        dao.guardarSeries(registros)

        return registros
    }

    suspend fun obtenerSeriesLocales(): List<SerieEntity> {
        return dao.obtenerSeries()
    }

    suspend fun eliminarSeries() {
        dao.eliminarSeries()
    }
}