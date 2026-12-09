package com.labs.barnaton.core.data.mapper

import com.labs.barnaton.core.model.ErrorType
import java.io.IOException
import retrofit2.HttpException

internal fun Throwable.toErrorType(): ErrorType {
    return when (this) {
        is IOException -> ErrorType.NoInternet
        is HttpException -> when (val code = code()) {
            401 -> ErrorType.Unauthorized
            404 -> ErrorType.NotFound
            in 400..499 -> ErrorType.ClientError(code, message())
            in 500..599 -> ErrorType.ServerError(code, message())
            else -> ErrorType.Unknown(message())
        }
        else -> ErrorType.Unknown(localizedMessage)
    }
}
