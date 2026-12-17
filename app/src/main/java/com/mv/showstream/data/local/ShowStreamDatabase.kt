package com.mv.showstream.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [SerieEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ShowStreamDatabase : RoomDatabase() {

    abstract fun serieDao(): SerieDao
}