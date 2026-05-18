package com.example.flightsearch.presentation.utils

import java.text.NumberFormat
import java.util.Locale

fun Int.formatWithSpaces(): String {
    return NumberFormat.getNumberInstance(Locale.US).format(this)
}

fun String.uppercaseFirst(): String {
    return if (isEmpty()) this else this[0].uppercase() + substring(1).lowercase()
}

fun String.truncate(maxLength: Int = 30): String {
    return if (length <= maxLength) this else take(maxLength - 3) + "..."
}
