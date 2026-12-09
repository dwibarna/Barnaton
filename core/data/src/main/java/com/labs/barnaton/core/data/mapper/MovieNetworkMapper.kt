package com.labs.barnaton.core.data.mapper

import com.labs.barnaton.core.model.Genre
import com.labs.barnaton.core.model.Movie
import com.labs.barnaton.core.model.MovieDetail
import com.labs.barnaton.core.model.MovieVideo
import com.labs.barnaton.core.model.Review
import com.labs.barnaton.core.network.response.GenreItemResponse
import com.labs.barnaton.core.network.response.MovieDetailResponse
import com.labs.barnaton.core.network.response.MovieItemResponse
import com.labs.barnaton.core.network.response.ReviewItemResponse
import com.labs.barnaton.core.network.response.VideoItemResponse

private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/"

private fun posterUrl(path: String?): String? {
    if (path.isNullOrBlank()) return null
    return "${IMAGE_BASE_URL}w500$path"
}

private fun backdropUrl(path: String?): String? {
    if (path.isNullOrBlank()) return null
    return "${IMAGE_BASE_URL}w780$path"
}

private fun avatarUrl(path: String?): String? {
    val cleanPath = path?.trim()
    if (cleanPath.isNullOrEmpty()) return null
    return when {
        cleanPath.startsWith("/http://") || cleanPath.startsWith("/https://") -> cleanPath.removePrefix("/")
        cleanPath.startsWith("http://") || cleanPath.startsWith("https://") -> cleanPath
        else -> "${IMAGE_BASE_URL}w185$cleanPath"
    }
}

internal fun GenreItemResponse.toDomain(): Genre {
    return Genre(id = id, name = name)
}

internal fun MovieItemResponse.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterUrl = posterUrl(posterPath),
        backdropUrl = backdropUrl(backdropPath),
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        voteCount = voteCount,
    )
}

internal fun MovieDetailResponse.toDomain(): MovieDetail {
    return MovieDetail(
        id = id,
        title = title,
        tagline = tagline ?: "",
        overview = overview ?: "",
        posterUrl = posterUrl(posterPath),
        backdropUrl = backdropUrl(backdropPath),
        releaseDate = releaseDate ?: "",
        runtimeMinutes = runtime?.takeIf { it > 0 },
        voteAverage = voteAverage,
        voteCount = voteCount,
        genres = genres.map { it.toDomain() },
        status = status ?: "",
    )
}

internal fun ReviewItemResponse.toDomain(): Review {
    val authorName = author.ifBlank {
        authorDetails?.username.orEmpty().ifBlank { "Anonymous" }
    }
    return Review(
        id = id,
        author = authorName,
        username = authorDetails?.username?.takeIf { it.isNotBlank() },
        avatarUrl = avatarUrl(authorDetails?.avatarPath),
        rating = authorDetails?.rating,
        content = content,
        createdAt = createdAt,
    )
}

internal fun List<VideoItemResponse>.toYouTubeTrailers(): List<MovieVideo> {
    return filter { video ->
        video.site.equals("YouTube", ignoreCase = true) &&
            (video.type.equals("Trailer", ignoreCase = true) ||
                video.type.equals("Teaser", ignoreCase = true)) &&
            video.key.isNotBlank()
    }
        .map { video ->
            MovieVideo(
                id = video.id,
                key = video.key,
                name = video.name,
                site = video.site,
                type = video.type,
                official = video.official,
            )
        }
        .sortedWith(
            compareByDescending<MovieVideo> { it.type.equals("Trailer", ignoreCase = true) }
                .thenByDescending { it.official },
        )
}
