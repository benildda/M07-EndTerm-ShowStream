package com.mv.showstream.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SerieDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarSeries(series: List<SerieEntity>)

    @Query("SELECT * FROM series")
    suspend fun obtenerSeries(): List<SerieEntity>

    @Query("DELETE FROM series")
    suspend fun eliminarSeries()
}