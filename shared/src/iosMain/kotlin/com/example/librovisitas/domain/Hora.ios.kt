package com.example.librovisitas.domain

import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter

actual fun horaActual(): String {
    val formato = NSDateFormatter()
    formato.dateFormat = "HH:mm"
    return formato.stringFromDate(NSDate())
}

actual fun fechaHoy(): String {
    val formato = NSDateFormatter()
    formato.dateFormat = "yyyy-MM-dd"
    return formato.stringFromDate(NSDate())
}