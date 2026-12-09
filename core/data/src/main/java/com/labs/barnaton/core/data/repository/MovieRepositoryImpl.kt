package com.labs.barnaton.core.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.labs.barnaton.core.data.mapper.toDomain
import com.labs.barnaton.core.data.mapper.toEntity
import com.labs.barnaton.core.data.mapper.toErrorType
import com.labs.barnaton.core.data.mapper.toYouTubeTrailers
import com.labs.barnaton.core.data.paging.MovieReviewsPagingSource
import com.labs.barnaton.core.data.paging.MoviesPagingSource
import com.labs.barnaton.core.database.dao.MovieDao
import com.labs.barnaton.core.model.Genre
import com.labs.barnaton.core.model.Movie
import com.labs.barnaton.core.model.MovieDetail
import com.labs.barnaton.core.model.MovieVideo
import com.labs.barnaton.core.model.Resource
import com.labs.barnaton.core.model.Review
import com.labs.barnaton.core.network.api.MoviesService
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow

@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val moviesService: MoviesService,
    private val movieDao: MovieDao,
) : MovieRepository {

    override suspend fun getGenres(): Resource<List<Genre>> {
        return try {
            val genres = moviesService.getGenres().genres.map { it.toDomain() }
            movieDao.saveGenres(genres.map { it.toEntity() })
            Resource.Success(genres)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            val localGenres = movieDao.getGenres().map { it.toDomain() }
            if (localGenres.isNotEmpty()) {
                Resource.Success(localGenres)
            } else {
                Resource.Error(e.toErrorType(), e)
            }
        }
    }

    override suspend fun getNowPlayingMovies(): Resource<List<Movie>> {
        return try {
            val movies = moviesService.getNowPlayingMovies().results.map { it.toDomain() }
            movieDao.saveNowPlaying(
                movies.mapIndexed { index, movie -> movie.toEntity(index) },
            )
            Resource.Success(movies)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            val localMovies = movieDao.getNowPlaying().map { it.toDomain() }
            if (localMovies.isNotEmpty()) {
                Resource.Success(localMovies)
            } else {
                Resource.Error(e.toErrorType(), e)
            }
        }
    }

    override suspend fun searchMovies(query: String): Resource<List<Movie>> {
        return try {
            val movies = moviesService.searchMovies(query = query).results.map { it.toDomain() }
            Resource.Success(movies)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Resource.Error(e.toErrorType(), e)
        }
    }

    override fun getMoviesByGenre(genreId: Int): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                prefetchDistance = PREFETCH_DISTANCE,
                enablePlaceholders = false,
                initialLoadSize = PAGE_SIZE,
            ),
            pagingSourceFactory = { MoviesPagingSource(moviesService, genreId) },
        ).flow
    }

    override suspend fun getMovieDetail(movieId: Int): Resource<MovieDetail> {
        return try {
            val detail = moviesService.getMovieDetail(movieId).toDomain()
            Resource.Success(detail)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Resource.Error(e.toErrorType(), e)
        }
    }

    override suspend fun getMovieTrailers(movieId: Int): Resource<List<MovieVideo>> {
        return try {
            val trailers = moviesService.getMovieVideos(movieId).results.toYouTubeTrailers()
            Resource.Success(trailers)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Resource.Error(e.toErrorType(), e)
        }
    }

    override suspend fun getMovieReviewsPreview(movieId: Int): Resource<List<Review>> {
        return try {
            val reviews = moviesService.getMovieReviews(movieId = movieId, page = 1)
                .results
                .map { it.toDomain() }
            Resource.Success(reviews)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Resource.Error(e.toErrorType(), e)
        }
    }

    override fun getMovieReviewsPaged(movieId: Int): Flow<PagingData<Review>> {
        return Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                prefetchDistance = PREFETCH_DISTANCE,
                enablePlaceholders = false,
                initialLoadSize = PAGE_SIZE,
            ),
            pagingSourceFactory = { MovieReviewsPagingSource(moviesService, movieId) },
        ).flow
    }

    companion object {
        private const val PAGE_SIZE = 20
        private const val PREFETCH_DISTANCE = 4
    }
}
