package com.labs.barnaton.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.labs.barnaton.core.database.dao.MovieDao
import com.labs.barnaton.core.database.entity.GenreEntity
import com.labs.barnaton.core.database.entity.MovieEntity

@Database(
    entities = [
        GenreEntity::class,
        MovieEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class MovieDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}
