package com.labs.barnaton.core.data.mapper

import com.labs.barnaton.core.database.entity.GenreEntity
import com.labs.barnaton.core.database.entity.MovieEntity
import com.labs.barnaton.core.model.Genre
import com.labs.barnaton.core.model.Movie

internal fun GenreEntity.toDomain(): Genre {
    return Genre(id = id, name = name)
}

internal fun Genre.toEntity(): GenreEntity {
    return GenreEntity(id = id, name = name)
}

internal fun MovieEntity.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterUrl = posterUrl,
        backdropUrl = backdropUrl,
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        voteCount = voteCount,
    )
}

internal fun Movie.toEntity(position: Int): MovieEntity {
    return MovieEntity(
        id = id,
        title = title,
        overview = overview,
        posterUrl = posterUrl,
        backdropUrl = backdropUrl,
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        voteCount = voteCount,
        position = position,
    )
}
