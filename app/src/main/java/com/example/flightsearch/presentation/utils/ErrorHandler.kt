package com.example.flightsearch.presentation.utils

import android.util.Log
import java.io.IOException

sealed class AppError(val message: String) {
    class DatabaseError(cause: Throwable) : AppError("Ошибка базы данных: ${cause.localizedMessage}")
    class DataStoreError(cause: Throwable) : AppError("Ошибка сохранения данных: ${cause.localizedMessage}")
    class NetworkError : AppError("Ошибка сети")
    class UnknownError(cause: Throwable) : AppError("Неизвестная ошибка: ${cause.localizedMessage}")
}

object ErrorHandler {
    private const val TAG = "FlightSearchError"

    fun handleThrowable(throwable: Throwable): AppError {
        Log.e(TAG, "Error occurred", throwable)

        return when (throwable) {
            is IOException -> AppError.NetworkError()
            is IllegalArgumentException -> AppError.DatabaseError(throwable)
            else -> AppError.UnknownError(throwable)
        }
    }

    fun getErrorMessage(error: AppError): String {
        return error.message
    }
}
