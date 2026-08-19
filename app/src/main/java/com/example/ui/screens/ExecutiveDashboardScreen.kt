package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SafleRepository
import com.example.data.local.SyncLogEntity
import com.example.model.ForensicCase
import com.example.ui.components.BehaviorDistributionCard
import com.example.ui.components.NativeColombiaGeoMap
import com.example.ui.components.RoomSyncStatusIndicator
import com.example.ui.components.SectorDistributionBarChart
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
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
import com.example.viewmodel.SafleTab

@Composable
fun ExecutiveDashboardScreen(
    syncLog: SyncLogEntity?,
    isSyncing: Boolean,
    onTriggerSync: () -> Unit,
    onSelectCase: (ForensicCase) -> Unit,
    onNavigateTab: (SafleTab) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("executive_dashboard_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(4.dp))
            // Real-time Room Sync Status Indicator
            RoomSyncStatusIndicator(
                syncLog = syncLog,
                isSyncing = isSyncing,
                onTriggerSync = onTriggerSync
            )
        }

        item {
            // Hero Detriment Card
            HeroDetrimentCard(
                onExploreLitigation = { onNavigateTab(SafleTab.WORKBENCH) }
            )
        }

        item {
            // 4-Card Quick Stat Grid
            KpiStatsGrid(onNavigateTab = onNavigateTab)
        }

        item {
            // Interactive Map Section in Executive Dashboard
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "DISTRIBUCIÓN GEORREFERENCIADA",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                            Text(
                                text = "Mapa interactivo nacional de casos y cuantías",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }

                        Button(
                            onClick = { onNavigateTab(SafleTab.GEO_MAP) },
                            colors = ButtonDefaults.buttonColors(containerColor = NavySurface),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Ver Pantalla Completa", color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    NativeColombiaGeoMap(
                        cases = SafleRepository.allCases,
                        selectedCase = SafleRepository.top10Cases.firstOrNull(),
                        selectedDepartment = null,
                        litigationSelectedIds = emptySet(),
                        onSelectCase = { onSelectCase(it) },
                        onSelectDepartment = { onNavigateTab(SafleTab.GEO_MAP) },
                        onOpenCaseDetail = { onSelectCase(it) },
                        onToggleLitigation = { /* Handled in full view */ }
                    )
                }
            }
        }

        item {
            // Analytical Modules Shortcuts (Economics, Spreadsheet & Accountability)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigateTab(SafleTab.SPREADSHEET) },
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.TableChart, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Ofimática", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("Tabla tipo Excel, HHI y fórmulas", style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark, lineHeight = 13.sp)
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigateTab(SafleTab.ECONOMIC_ANALYSIS) },
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BlueLight.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = BlueLight, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Economía", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = BlueLight)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("Detrimento macro y equivalencias", style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark, lineHeight = 13.sp)
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigateTab(SafleTab.LEGAL_ACCOUNTABILITY) },
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Gavel, contentDescription = null, tint = BlueAccent, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Rutas Jurídicas", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = BlueAccent)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("6 Rutas de Accountability", style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark, lineHeight = 13.sp)
                    }
                }
            }
        }

        item {
            // Sector Distribution Chart
            SectorDistributionBarChart(sectorData = SafleRepository.getSectorDistribution())
        }

        item {
            // Behavior Concentration Card
            BehaviorDistributionCard(behaviorData = SafleRepository.getBehaviorDistribution())
        }

        item {
            // Top 10 Critical Cases Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "TOP 10 CASOS CRÍTICOS",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = GoldAccent
                    )
                    Text(
                        text = "Hallazgos forenses de mayor cuantía e impacto institucional",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark
                    )
                }

                Text(
                    text = "Ver todos 59",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = BlueLight,
                    modifier = Modifier
                        .clickable { onNavigateTab(SafleTab.FORENSIC_CASES) }
                        .padding(4.dp)
                )
            }
        }

        items(SafleRepository.top10Cases) { case ->
            Top10CaseItemCard(
                case = case,
                onClick = { onSelectCase(case) }
            )
        }

        item {
            // Bottom Action CTA
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = NavySurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ACCIONAR JURÍDICO & LITIGIO ESTRATÉGICO",
                        style = MaterialTheme.typography.labelLarge,
                        color = GoldAccent
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "El SAFLE-2026 cuenta con el Workbench para redactar denuncias penales, solicitudes de responsabilidad fiscal y quejas disciplinarias con sustento pericial.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { onNavigateTab(SafleTab.WORKBENCH) },
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().testTag("btn_dashboard_go_workbench")
                    ) {
                        Icon(Icons.Default.Gavel, contentDescription = null, tint = NavyDeep, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Ir al Constructor de Minutas", color = NavyDeep, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun HeroDetrimentCard(onExploreLitigation: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = NavyPrimary),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, RiskCriticalRed.copy(alpha = 0.6f)),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(RiskCriticalRed.copy(alpha = 0.2f))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "DETRIMENTO Y RIESGO GLOBAL ESTIMADO",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = RiskCriticalRed
                    )
                }

                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = RiskCriticalRed,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = SafleRepository.GLOBAL_DETRIMENT_AMOUNT,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                ),
                color = Color.White
            )

            Text(
                text = "164,8 Billones de pesos identificados en pasivos contingentes, descalces presupuestales, sobrecostos y contratos sin soporte en 20 sectores auditados.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondaryDark,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(NavyDeep)
                        .padding(8.dp)
                ) {
                    Column {
                        Text("22 Mesas de Empalme", style = MaterialTheme.typography.labelSmall, color = TextMutedDark, fontSize = 10.sp)
                        Text("1.256 Voluntarios", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(NavyDeep)
                        .padding(8.dp)
                ) {
                    Column {
                        Text("23 Casos Élite", style = MaterialTheme.typography.labelSmall, color = TextMutedDark, fontSize = 10.sp)
                        Text("FGN • CGR • PGN", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = BlueLight)
                    }
                }
            }
        }
    }
}

@Composable
private fun KpiStatsGrid(onNavigateTab: (SafleTab) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatPill(
            title = "9 Patrones",
            subtitle = "Transversales",
            icon = Icons.Default.Warning,
            color = GoldAccent,
            modifier = Modifier
                .weight(1f)
                .clickable { onNavigateTab(SafleTab.BEHAVIORS) }
        )
        StatPill(
            title = "59 Casos",
            subtitle = "Sustanciados",
            icon = Icons.Default.AssignmentTurnedIn,
            color = BlueLight,
            modifier = Modifier
                .weight(1f)
                .clickable { onNavigateTab(SafleTab.FORENSIC_CASES) }
        )
        StatPill(
            title = "23 Élite",
            subtitle = "Litigio Inmediato",
            icon = Icons.Default.Gavel,
            color = RiskHighOrange,
            modifier = Modifier
                .weight(1f)
                .clickable { onNavigateTab(SafleTab.ELITE_LITIGATION) }
        )
        StatPill(
            title = "20 Min.",
            subtitle = "Capítulo IV",
            icon = Icons.Default.AccountBalance,
            color = SuccessGreen,
            modifier = Modifier
                .weight(1f)
                .clickable { onNavigateTab(SafleTab.MINISTERIAL) }
        )
    }
}

@Composable
private fun StatPill(
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = TextPrimaryDark)
            Text(text = subtitle, style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), color = TextMutedDark, maxLines = 1)
        }
    }
}

@Composable
private fun Top10CaseItemCard(
    case: ForensicCase,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("top10_case_${case.number}"),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rank Badge
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(RiskCriticalRed.copy(alpha = 0.2f))
                    .border(1.dp, RiskCriticalRed, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#${case.top10Rank}",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Black),
                    color = RiskCriticalRed
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = case.sector,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = GoldAccent
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "• ${case.behaviorCode}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMutedDark
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = case.title,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = TextPrimaryDark,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = case.amountFormatted,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFFFFD54F)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "Ver detalle",
                tint = TextMutedDark,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
