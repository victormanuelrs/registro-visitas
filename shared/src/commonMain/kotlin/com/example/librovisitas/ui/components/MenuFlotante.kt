package com.example.librovisitas.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.example.librovisitas.ui.theme.fondoPanel
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta
import librovisitas.shared.generated.resources.Res
import librovisitas.shared.generated.resources.ic_check
import org.jetbrains.compose.resources.painterResource

internal val PaddingMenu = 4.dp

private val FormaMenu = RoundedCornerShape(12.dp)
private val SeparacionMenu = 6.dp
private val AltoMaximoMenu = 240.dp
private val ElevacionMenu = 3.dp
private val AltoDegradadoMenu = 24.dp
private val MargenSombraMenu = 4.dp

@Composable
internal fun MenuFlotante(
    anchoPx: Int,
    onCerrar: () -> Unit,
    properties: PopupProperties,
    contenido: LazyListScope.() -> Unit
) {
    val densidad = LocalDensity.current
    val estadoLista = rememberLazyListState()
    val posicion = remember(densidad) {
        with(densidad) {
            PosicionMenu(
                separacionPx = SeparacionMenu.roundToPx(),
                margenPx = MargenSombraMenu.roundToPx()
            )
        }
    }

    Popup(
        popupPositionProvider = posicion,
        onDismissRequest = onCerrar,
        properties = properties
    ) {
        LazyColumn(
            state = estadoLista,
            contentPadding = PaddingValues(vertical = PaddingMenu),
            modifier = Modifier
                .padding(MargenSombraMenu)
                .width(with(densidad) { anchoPx.toDp() })
                .heightIn(max = AltoMaximoMenu)
                .shadow(elevation = ElevacionMenu, shape = FormaMenu)
                .clip(FormaMenu)
                .background(Color.White)
                .degradadoMenu(
                    puedeSubir = { estadoLista.canScrollBackward },
                    puedeBajar = { estadoLista.canScrollForward }
                ),
            content = contenido
        )
    }
}

@Composable
internal fun OpcionMenu(
    texto: String,
    seleccionada: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = PaddingMenu)
            .clip(FormaCampo)
            .background(if (seleccionada) fondoPanel else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = texto,
            fontSize = 14.sp,
            color = tinta,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (seleccionada) {
            Icon(
                painter = painterResource(Res.drawable.ic_check),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
internal fun MensajeMenuVacio(texto: String) {
    Text(
        text = texto,
        fontSize = 14.sp,
        color = textoSutil,
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
    )
}

private class PosicionMenu(
    private val separacionPx: Int,
    private val margenPx: Int
) : PopupPositionProvider {

    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize
    ): IntOffset {
        val maxX = maxOf(0, windowSize.width - popupContentSize.width)
        val x = (anchorBounds.left - margenPx).coerceIn(0, maxX)
        val y = anchorBounds.bottom + separacionPx - margenPx
        return IntOffset(x, y)
    }
}

private fun Modifier.degradadoMenu(
    puedeSubir: () -> Boolean,
    puedeBajar: () -> Boolean
): Modifier = drawWithContent {
    drawContent()
    val alto = AltoDegradadoMenu.toPx()
    if (puedeSubir()) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color.White, Color.Transparent),
                startY = 0f,
                endY = alto
            ),
            size = Size(size.width, alto)
        )
    }
    if (puedeBajar()) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color.Transparent, Color.White),
                startY = size.height - alto,
                endY = size.height
            ),
            topLeft = Offset(0f, size.height - alto),
            size = Size(size.width, alto)
        )
    }
}