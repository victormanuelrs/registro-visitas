package com.example.librovisitas.domain

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual fun horaActual(): String =
    SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())

actual fun fechaHoy(): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())