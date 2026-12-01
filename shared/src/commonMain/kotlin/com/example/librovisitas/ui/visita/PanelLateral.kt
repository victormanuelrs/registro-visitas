package com.example.librovisitas.ui.visita

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librovisitas.ui.theme.azulResplandor
import librovisitas.shared.generated.resources.Res
import librovisitas.shared.generated.resources.ic_logo
import librovisitas.shared.generated.resources.img_grifo
import org.jetbrains.compose.resources.painterResource

private val AnchoPanel = 368.dp
private val PaddingPanel = 26.dp
private val AnchoContenido = 294.dp
private val DiametroResplandor = 444.dp

@Composable
fun PanelLateral(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .width(AnchoPanel)
            .fillMaxHeight(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.primary
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    val radio = DiametroResplandor.toPx() / 2
                    val centro = Offset(x = size.width / 2, y = size.height)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                azulResplandor.copy(alpha = 0.5f),
                                azulResplandor.copy(alpha = 0f)
                            ),
                            center = centro,
                            radius = radio
                        ),
                        radius = radio,
                        center = centro
                    )
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(PaddingPanel),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_logo),
                    contentDescription = "Logo de Ramón Soler",
                    modifier = Modifier
                        .padding(top = 34.dp)
                        .widthIn(max = AnchoContenido)
                )
                Text(
                    text = "Complete la información solicitada para el registro de tu visita.",
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .width(AnchoContenido)
                )
                Icon(
                    painter = painterResource(Res.drawable.img_grifo),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = 60.dp)
                        .widthIn(max = 214.dp)
                )
            }

            Text(
                text = "¡Gracias por visitarnos!",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(PaddingPanel)
            )
        }
    }
}