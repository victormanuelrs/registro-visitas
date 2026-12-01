package com.example.librovisitas.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.gris300
import com.example.librovisitas.ui.theme.textoSutil
import com.example.librovisitas.ui.theme.tinta

@Composable
fun CampoContador(
    etiqueta: String,
    valor: Int,
    onValorCambia: (Int) -> Unit,
    modifier: Modifier = Modifier,
    minimo: Int = 1,              // tu min={1}
    maximo: Int = 99
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EtiquetaCampo(etiqueta)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(AltoCampo)                         // h-10, como los demás campos
                .background(Color.White, FormaCampo)
                .border(1.dp, gris300, FormaCampo),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BotonContador(
                texto = "−",
                habilitado = valor > minimo,               // no baja de 1
                onClick = { onValorCambia(valor - 1) }
            )
            Text(
                text = valor.toString(),
                fontSize = 14.sp,
                color = tinta,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)             // el número ocupa el centro
            )
            BotonContador(
                texto = "+",
                habilitado = valor < maximo,
                onClick = { onValorCambia(valor + 1) }
            )
        }
    }
}

@Composable
private fun BotonContador(
    texto: String,
    habilitado: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(AltoCampo)                               // cuadrado de 40 × 40
            .clip(FormaCampo)
            .clickable(enabled = habilitado, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            fontSize = 18.sp,
            color = if (habilitado) tinta else textoSutil  // apagado cuando no se puede pulsar
        )
    }
}