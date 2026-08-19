package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SafleRepository
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldLight
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.RiskHighOrange
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import java.util.Locale

@Composable
fun EconomicAnalysisScreen(
    modifier: Modifier = Modifier
) {
    var recoveryTargetPercent by remember { mutableFloatStateOf(35f) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("economic_analysis_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(6.dp))

            // Hero Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(RiskCriticalRed.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MonetizationOn,
                                contentDescription = null,
                                tint = RiskCriticalRed,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "ANÁLISIS ECONÓMICO Y DETRIMENTO",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                                color = GoldAccent
                            )
                            Text(
                                text = "Cuantificación Forense & Impacto Macroeconómico",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column {
                            Text(
                                text = "Detrimento Patrimonial Consolidado",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMutedDark
                            )
                            Text(
                                text = SafleRepository.GLOBAL_DETRIMENT_AMOUNT,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.5.sp
                                ),
                                color = RiskCriticalRed
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(NavyDeep)
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "~11,8% DEL PIB",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = BlueLight
                            )
                        }
                    }
                }
            }
        }

        item {
            // Breakdown by Financial Typology
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "DESGLOSE POR TIPOLOGÍA DE PÉRDIDA FINANCIERA",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = GoldAccent
                    )
                    Text(
                        text = "Clasificación forense del origen de la desviación presupuestal",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondaryDark
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    val typologies = listOf(
                        FinancialTypology("Sobreprecios y Adiciones Contractuales", 48.2, 29.2, RiskCriticalRed),
                        FinancialTypology("Elefantes Blancos y Obras Inconclusas", 41.6, 25.2, RiskHighOrange),
                        FinancialTypology("Fiducias y Subsidios Desviados", 33.4, 20.3, GoldAccent),
                        FinancialTypology("Nóminas Paralelas y CPS Injustificadas", 24.1, 14.6, BlueAccent),
                        FinancialTypology("Anticipos No Amortizados e Intereses", 17.5, 10.7, BlueLight)
                    )

                    typologies.forEach { item ->
                        Column(modifier = Modifier.padding(vertical = 5.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(item.title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = TextPrimaryDark)
                                Text("$${item.amountBillions}B (${item.percentage}%)", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = item.color)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { (item.percentage.toFloat() / 35.0f).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = item.color,
                                trackColor = NavyDeep,
                                strokeCap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }

        item {
            // Social Opportunity Cost & Equivalencies
            Text(
                text = "COSTO DE OPORTUNIDAD SOCIAL Y EQUIVALENCIAS",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = BlueLight
            )

            Spacer(modifier = Modifier.height(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OpportunityCostCard(
                    icon = Icons.Default.LocalHospital,
                    metric = "824 Hospitales Universitarios Nivel III",
                    description = "Construidos y dotados completamente para la red hospitalaria pública nacional.",
                    accentColor = SuccessGreen
                )
                OpportunityCostCard(
                    icon = Icons.Default.School,
                    metric = "4.120 Megacolegios y Centros Educativos",
                    description = "Capacidad de cobertura de jornada única para 2.4 millones de niños y jóvenes.",
                    accentColor = BlueAccent
                )
                OpportunityCostCard(
                    icon = Icons.Default.Policy,
                    metric = "5.5 Años de Renta Básica Extrema",
                    description = "Garantía de subsistencia para las 1.8 millones de familias en pobreza extrema.",
                    accentColor = GoldAccent
                )
                OpportunityCostCard(
                    icon = Icons.Default.Train,
                    metric = "2.8x Red Férrea Nacional & Vías 4G/5G",
                    description = "Financiación integral de la reactivación férrea Central y corredores de carga.",
                    accentColor = RiskHighOrange
                )
            }
        }

        item {
            // Sectoral Detriment Concentration
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CONCENTRACIÓN SECTORIAL DEL DETRIMENTO",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent
                        )
                        Text("Índice HHI Alto", style = MaterialTheme.typography.labelSmall, color = RiskCriticalRed)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    val sectors = listOf(
                        SectorMetric("Salud & Sistema EPS", "$42,5 Billones", 0.85f, RiskCriticalRed),
                        SectorMetric("Infraestructura y Transporte", "$38,2 Billones", 0.76f, RiskHighOrange),
                        SectorMetric("Minas, Energía y Ecopetrol", "$29,4 Billones", 0.58f, GoldAccent),
                        SectorMetric("Defensa, Seguridad y Logística", "$18,6 Billones", 0.37f, BlueAccent),
                        SectorMetric("Gestión de Desastres (UNGRD)", "$16,8 Billones", 0.33f, RiskCriticalRed),
                        SectorMetric("Educación, PAE y Menores", "$11,5 Billones", 0.23f, BlueLight),
                        SectorMetric("Agricultura, Tierras y Fondos", "$7,8 Billones", 0.15f, SuccessGreen)
                    )

                    sectors.forEach { s ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(s.color)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(s.name, style = MaterialTheme.typography.bodySmall, color = TextPrimaryDark)
                            }
                            Text(s.amount, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = s.color)
                        }
                    }
                }
            }
        }

        item {
            // Interactive Recovery Simulator
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavySurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Calculate, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(22.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SIMULADOR DE RECUPERACIÓN DE FONDOS",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Ajuste el porcentaje meta de recuperación efectiva mediante Cobro Coactivo CGR, Siniestro de Pólizas y Extinción de Dominio FGN:",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Meta de Recuperación:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimaryDark
                        )
                        Text(
                            text = "${recoveryTargetPercent.toInt()}%",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                            color = GoldAccent
                        )
                    }

                    Slider(
                        value = recoveryTargetPercent,
                        onValueChange = { recoveryTargetPercent = it },
                        valueRange = 10f..90f,
                        steps = 15,
                        colors = SliderDefaults.colors(
                            thumbColor = GoldAccent,
                            activeTrackColor = GoldAccent,
                            inactiveTrackColor = NavyDeep
                        )
                    )

                    val recoveredBillions = (164.8 * (recoveryTargetPercent / 100.0))
                    val formattedRecovered = String.format(Locale.US, "%.1f", recoveredBillions)

                    Card(
                        colors = CardDefaults.cardColors(containerColor = NavyDeep),
                        border = androidx.compose.foundation.BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("PROYECCIÓN DE RECAUDO COACTIVO", style = MaterialTheme.typography.labelSmall, color = TextMutedDark)
                            Text(
                                text = "$$formattedRecovered Billones de Pesos",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                                color = SuccessGreen
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Equivale a reducir el déficit fiscal en un ${(recoveryTargetPercent * 0.45).toInt()}% e inyectar liquidez inmediata a salud y vías.",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

private data class FinancialTypology(
    val title: String,
    val amountBillions: Double,
    val percentage: Double,
    val color: Color
)

private data class SectorMetric(
    val name: String,
    val amount: String,
    val ratio: Float,
    val color: Color
)

@Composable
private fun OpportunityCostCard(
    icon: ImageVector,
    metric: String,
    description: String,
    accentColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(accentColor.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = accentColor, modifier = Modifier.size(22.dp))
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = metric,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = accentColor
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondaryDark,
                    lineHeight = 15.sp
                )
            }
        }
    }
}
