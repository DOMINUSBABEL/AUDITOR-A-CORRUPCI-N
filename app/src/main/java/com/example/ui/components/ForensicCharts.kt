package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldLight
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.RiskHighOrange
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark

@Composable
fun SectorDistributionBarChart(
    sectorData: Map<String, Double>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "DISTRIBUCIÓN DEL RIESGO POR SECTOR",
                style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.5.sp),
                color = GoldAccent
            )
            Text(
                text = "Cuantificación de pasivos y recursos comprometidos (en Billones COP)",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondaryDark
            )

            Spacer(modifier = Modifier.height(14.dp))

            val maxVal = sectorData.values.maxOrNull()?.takeIf { it > 0 } ?: 1.0
            val sortedSectors = sectorData.entries.sortedByDescending { it.value }.take(6)

            sortedSectors.forEachIndexed { index, entry ->
                val barColor = when (index) {
                    0 -> RiskCriticalRed
                    1 -> RiskHighOrange
                    2 -> GoldAccent
                    3 -> BlueAccent
                    4 -> BlueLight
                    else -> SuccessGreen
                }
                val fraction = (entry.value / maxVal).toFloat().coerceIn(0.05f, 1f)

                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = entry.key,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = TextPrimaryDark,
                            maxLines = 1,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "$${String.format("%.1f", entry.value)}B",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = barColor
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(NavyDeep)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(barColor)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BehaviorDistributionCard(
    behaviorData: Map<String, Double>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "CONCENTRACIÓN POR LOS 9 COMPORTAMIENTOS",
                style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.5.sp),
                color = BlueLight
            )
            Text(
                text = "Patrones transversales nocivos tipificados en el Libro de la Verdad",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondaryDark
            )

            Spacer(modifier = Modifier.height(12.dp))

            val behaviorsInfo = listOf(
                "C1" to "Destrucción Rigor Técnico",
                "C2" to "Colapso Tecnológico",
                "C3" to "Opacidad Información",
                "C4" to "Parálisis Operativa",
                "C5" to "Captura Contractual",
                "C6" to "Riesgo Litigioso",
                "C7" to "Pérdida Control Terr.",
                "C8" to "Fragmentación Estatal",
                "C9" to "Capacidad Fiscal (Transv.)"
            )

            behaviorsInfo.forEach { (code, name) ->
                val amount = behaviorData[code] ?: 0.0
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(NavyDeep)
                                .border(1.dp, GoldAccent.copy(alpha = 0.4f), RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(code, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = GoldAccent, fontSize = 10.sp)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = name,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextPrimaryDark,
                            maxLines = 1
                        )
                    }

                    Text(
                        text = if (amount > 0) "$${String.format("%.1f", amount)}B" else "Tipificado",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = if (amount > 5.0) RiskCriticalRed else TextSecondaryDark
                    )
                }
            }
        }
    }
}
