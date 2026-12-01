package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.components.Boton
import com.example.librovisitas.ui.components.Modal
import com.example.librovisitas.ui.components.VarianteBoton
import com.example.librovisitas.ui.theme.textoCuerpo
import com.example.librovisitas.ui.theme.tinta

// Los apartados del texto legal: título to contenido
private val apartadosPrivacidad = listOf(
    "1. Responsable del tratamiento" to
            "INDUSTRIAS RAMON SOLER, S.L. (B08221582)",
    "2. Finalidad del tratamiento" to
            "Gestionar el registro y control de las visitas a las instalaciones, así como mantener la seguridad de las mismas.",
    "3. Legitimación del tratamiento" to
            "Interés legítimo del responsable en garantizar la seguridad de las instalaciones y el cumplimiento de las obligaciones legales en materia de control de accesos.",
    "4. Conservación de los datos" to
            "Los datos se conservarán durante el tiempo necesario para cumplir con la finalidad indicada o durante los plazos exigidos por la normativa aplicable.",
    "5. Destinatarios" to
            "Prestadores de servicios o colaboradores que actúen como encargados del tratamiento.",
    "6. Derechos" to
            "Derecho a retirar el consentimiento en cualquier momento. Derecho de acceso, rectificación, portabilidad y supresión de sus datos y a la limitación u oposición al su tratamiento. Datos de contacto para ejercer sus derechos:"
)

@Composable
fun DialogoPrivacidad(
    onCancelar: () -> Unit,
    onAceptar: () -> Unit
) {
    Modal(
        onCerrar = onCancelar,
        modifier = Modifier.width(560.dp)
    ) {
        Text(
            text = "Información básica de protección de datos",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = tinta,
            modifier = Modifier.padding(end = 32.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f, fill = false)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            apartadosPrivacidad.forEach { (titulo, texto) ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = titulo, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = tinta)
                    Text(text = texto, fontSize = 14.sp, lineHeight = 20.sp, color = textoCuerpo)
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End)
        ) {
            Boton(texto = "Cancelar", onClick = onCancelar, variante = VarianteBoton.SECUNDARIO)
            Boton(texto = "Acepto", onClick = onAceptar)
        }
    }
}