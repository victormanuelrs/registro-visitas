package com.example.librovisitas.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.gris300
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta

enum class VarianteBoton { PRINCIPAL, SECUNDARIO }       // tu variant='secondary'
enum class PosicionIcono { IZQUIERDA, DERECHA }          // tu iconPosition='left'

@Composable
fun Boton(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variante: VarianteBoton = VarianteBoton.PRINCIPAL,
    icono: Painter? = null,                              // null = botón sin icono
    posicionIcono: PosicionIcono = PosicionIcono.DERECHA,
    habilitado: Boolean = true                           // tu disabled
) {
    val esPrincipal = variante == VarianteBoton.PRINCIPAL
    val primario = MaterialTheme.colorScheme.primary

    Button(
        onClick = onClick,
        enabled = habilitado,
        modifier = modifier.height(40.dp),                              // h-10
        shape = RoundedCornerShape(8.dp),                               // rounded-lg
        colors = ButtonDefaults.buttonColors(
            containerColor = if (esPrincipal) primario else Color.White,
            contentColor = if (esPrincipal) MaterialTheme.colorScheme.onPrimary else tinta,
            disabledContainerColor = if (esPrincipal) primario.copy(alpha = 0.4f) else Color.White,
            disabledContentColor = if (esPrincipal) Color.White else textoSutil
        ),
        border = if (esPrincipal) null else BorderStroke(1.dp, gris300),  // el secundario lleva borde
        elevation = null,                                               // sin sombra de Material
        contentPadding = PaddingValues(horizontal = 16.dp)              // px-4
    ) {
        if (icono != null && posicionIcono == PosicionIcono.IZQUIERDA) {
            Icon(painter = icono, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))                     // gap-2
        }

        Text(text = texto, fontSize = 14.sp, fontWeight = FontWeight.Medium)

        if (icono != null && posicionIcono == PosicionIcono.DERECHA) {
            Spacer(modifier = Modifier.width(8.dp))
            Icon(painter = icono, contentDescription = null, modifier = Modifier.size(16.dp))
        }
    }
}