package com.example.librovisitas.ui.visita

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import com.example.librovisitas.ui.theme.azulCorporativo
import kotlin.io.encoding.Base64

private const val MARGEN = 10f
private const val GROSOR = 4f

internal expect fun ImageBitmap.aPng(): ByteArray

fun firmaADataUrl(firma: Firma): String {
    val puntos = firma.flatten()
    if (puntos.isEmpty()) return ""

    val minX = puntos.minOf { it.x } - MARGEN
    val minY = puntos.minOf { it.y } - MARGEN
    val ancho = (puntos.maxOf { it.x } - minX + MARGEN).toInt().coerceAtLeast(1)
    val alto = (puntos.maxOf { it.y } - minY + MARGEN).toInt().coerceAtLeast(1)
    val origen = Offset(minX, minY)

    val imagen = ImageBitmap(ancho, alto)
    val lienzo = Canvas(imagen)
    val pincel = Paint().apply {
        color = azulCorporativo
        style = PaintingStyle.Stroke
        strokeWidth = GROSOR
        strokeCap = StrokeCap.Round
        strokeJoin = StrokeJoin.Round
        isAntiAlias = true
    }

    firma.forEach { trazo ->
        val movidos = trazo.map { it - origen }
        if (movidos.size == 1) {
            lienzo.drawPoints(PointMode.Points, movidos, pincel)
        } else {
            val camino = Path().apply {
                moveTo(movidos[0].x, movidos[0].y)
                movidos.drop(1).forEach { lineTo(it.x, it.y) }
            }
            lienzo.drawPath(camino, pincel)
        }
    }

    return "data:image/png;base64," + Base64.encode(imagen.aPng())
}