package com.labs.barnaton.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.labs.barnaton.core.database.entity.GenreEntity
import com.labs.barnaton.core.database.entity.MovieEntity

@Dao
interface MovieDao {

    @Query("SELECT * FROM genres ORDER BY name ASC")
    suspend fun getGenres(): List<GenreEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGenres(genres: List<GenreEntity>)

    @Query("DELETE FROM genres")
    suspend fun deleteGenres()

    @Transaction
    suspend fun saveGenres(genres: List<GenreEntity>) {
        deleteGenres()
        insertGenres(genres)
    }

    @Query("SELECT * FROM now_playing ORDER BY position ASC")
    suspend fun getNowPlaying(): List<MovieEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNowPlaying(movies: List<MovieEntity>)

    @Query("DELETE FROM now_playing")
    suspend fun deleteNowPlaying()

    @Transaction
    suspend fun saveNowPlaying(movies: List<MovieEntity>) {
        deleteNowPlaying()
        insertNowPlaying(movies)
    }
}
