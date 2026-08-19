package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.SafleCommunicationData
import com.example.model.ForensicCase
import com.example.ui.theme.AlertRed
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.RiskHigh
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark

enum class CaseDetailTab {
    FORENSIC_FACTS,
    LEGAL_PROJECTION,
    COMMUNICATION_STRATEGY
}

@Composable
fun CaseDetailDialog(
    case: ForensicCase,
    isSelectedForLitigation: Boolean,
    onToggleLitigation: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var currentTab by remember { mutableStateOf(CaseDetailTab.FORENSIC_FACTS) }
    val commStrategy = remember(case) { SafleCommunicationData.getStrategyForCase(case) }

    fun copyCaseData() {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val text = """
            AUDITORÍA FORENSE SAFLE-2026
            Caso #${case.number}: ${case.title}
            Cuantía: ${case.amountFormatted}
            Sector: ${case.sector} | Entidad: ${case.entity}
            Ubicación: ${case.department} (${case.locationName})
            Patrón de Conducta: ${case.behaviorCode}
            Hechos: ${case.facts}
            Calificación Jurídica: ${case.legalClassification}
            Estado de Control: ${case.controlStatus}
        """.trimIndent()
        val clip = ClipData.newPlainText("Caso ${case.number}", text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "✅ Ficha pericial copiada al portapapeles", Toast.LENGTH_SHORT).show()
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = NavyPrimary,
            border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .testTag("case_detail_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = GoldAccent.copy(alpha = 0.2f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "CASO #${case.number} • ${case.behaviorCode}",
                                color = GoldAccent,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        if (case.isTop10) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = RiskCriticalRed.copy(alpha = 0.25f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, AlertRed)
                            ) {
                                Text(
                                    text = "TOP #${case.top10Rank} CRÍTICO",
                                    color = AlertRed,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { copyCaseData() },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(Icons.Default.ContentCopy, contentDescription = "Copiar Ficha", tint = GoldAccent, modifier = Modifier.size(16.dp))
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.size(32.dp).testTag("btn_close_case_detail")
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = TextSecondaryDark, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Case Title
                Text(
                    text = case.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        lineHeight = 20.sp
                    ),
                    color = TextPrimaryDark
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Scope Metadata
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = NavyCard),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text("CUANTÍA ESTIMADA", style = MaterialTheme.typography.labelSmall, color = TextMutedDark)
                            Text(case.amountFormatted, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = NavyCard),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text("UBICACIÓN GEO", style = MaterialTheme.typography.labelSmall, color = TextMutedDark)
                            Text("${case.department} (${case.locationName})", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = TextPrimaryDark, maxLines = 1)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 3-Way Zoom Mode Selector Tabs
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = currentTab == CaseDetailTab.FORENSIC_FACTS,
                        onClick = { currentTab = CaseDetailTab.FORENSIC_FACTS },
                        label = { Text("🔍 1. Hechos & Peritaje", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyCard,
                            selectedContainerColor = GoldAccent,
                            labelColor = TextSecondaryDark,
                            selectedLabelColor = NavyDeep
                        )
                    )

                    FilterChip(
                        selected = currentTab == CaseDetailTab.LEGAL_PROJECTION,
                        onClick = { currentTab = CaseDetailTab.LEGAL_PROJECTION },
                        label = { Text("⚖️ 2. Proyección Jurídica", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyCard,
                            selectedContainerColor = BlueAccent,
                            labelColor = TextSecondaryDark,
                            selectedLabelColor = Color.White
                        )
                    )

                    FilterChip(
                        selected = currentTab == CaseDetailTab.COMMUNICATION_STRATEGY,
                        onClick = { currentTab = CaseDetailTab.COMMUNICATION_STRATEGY },
                        label = { Text("📢 3. Comunicación & Prensa", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyCard,
                            selectedContainerColor = AlertRed,
                            labelColor = TextSecondaryDark,
                            selectedLabelColor = Color.White
                        )
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // TAB 1: FORENSIC FACTS & AUDIT
                if (currentTab == CaseDetailTab.FORENSIC_FACTS) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = NavyCard),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("ENTIDAD RESPONSABLE / CONTRATANTE", style = MaterialTheme.typography.labelSmall, color = GoldAccent)
                            Text("${case.entity} (${case.sector})", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = TextPrimaryDark)

                            Spacer(modifier = Modifier.height(10.dp))
                            Text("HECHOS FORENSES DOCUMENTADOS", style = MaterialTheme.typography.labelSmall, color = GoldAccent)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(case.facts, style = MaterialTheme.typography.bodySmall, color = TextPrimaryDark, lineHeight = 18.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("HALLAZGOS ESPECÍFICOS & MODUS OPERANDI", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                    Spacer(modifier = Modifier.height(6.dp))

                    case.details.forEach { detail ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 5.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(AlertRed)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = detail,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondaryDark,
                                lineHeight = 17.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Citizen Harm Box
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = NavySurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AlertRed.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("DAÑO Y AFECTACIÓN CIUDADANA", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = AlertRed)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(case.citizenImpact, style = MaterialTheme.typography.bodySmall, color = TextSecondaryDark)
                        }
                    }
                }

                // TAB 2: LEGAL & ACCOUNTABILITY PROJECTION
                if (currentTab == CaseDetailTab.LEGAL_PROJECTION) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        // Criminal Pathway (Penal)
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NavyCard),
                            border = androidx.compose.foundation.BorderStroke(1.dp, AlertRed.copy(alpha = 0.6f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Gavel, contentDescription = null, tint = AlertRed, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("RUTA PENAL (FGN)", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = AlertRed)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Tipificación: ${case.legalClassification}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimaryDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Medidas: Solicitud de medida de aseguramiento intramural y medidas cautelares de Extinción de Dominio (Ley 1708/2014) sobre bienes de contratistas e interventores.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondaryDark,
                                    lineHeight = 16.sp
                                )
                            }
                        }

                        // Fiscal Pathway (CGR)
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NavyCard),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.AccountBalance, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("RUTA DE RESPONSABILIDAD FISCAL (CGR)", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Cuantía a resarcir: ${case.amountFormatted} (Solidaria entre ordenador del gasto, contratista y supervisor).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimaryDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Acción: Apertura de PRF (Ley 610/2000), embargo de cuentas fiduciarias y llamamiento a garantía a compañías de seguros (pólizas de cumplimiento y buen manejo del anticipo).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondaryDark,
                                    lineHeight = 16.sp
                                )
                            }
                        }

                        // Disciplinary Pathway (PGN)
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NavyCard),
                            border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent.copy(alpha = 0.6f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Balance, contentDescription = null, tint = BlueAccent, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("RUTA DISCIPLINARIA (PGN)", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = BlueAccent)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Falta gravísima a título de dolo o culpa gravísima (Código General Disciplinario Ley 1952/2019).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimaryDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Sanción proyectada: Destitución e inhabilidad general para el ejercicio de funciones públicas de 10 a 20 años.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondaryDark,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }

                // TAB 3: COMMUNICATION STRATEGY & COUNTER-GASLIGHTING
                if (currentTab == CaseDetailTab.COMMUNICATION_STRATEGY) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        // Press Headline
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NavyCard),
                            border = androidx.compose.foundation.BorderStroke(1.dp, AlertRed.copy(alpha = 0.7f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("TITULAR PERIODÍSTICO & CIUDADANO", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = AlertRed)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(commStrategy.headline, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = TextPrimaryDark)
                            }
                        }

                        // 30-Second Elevator Pitch
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NavyCard),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("PITCH CIUDADANO DE 30 SEGUNDOS", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(commStrategy.elevatorPitch30s, style = MaterialTheme.typography.bodySmall, color = TextPrimaryDark, lineHeight = 18.sp)
                            }
                        }

                        // Counter-Gaslighting Box
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = NavyDeep),
                            border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent.copy(alpha = 0.5f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("DESACTIVADOR DE RETÓRICA OFICIAL (GASLIGHTING)", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = BlueLight)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "🔴 Narrativa Gubernamental: ${commStrategy.governmentGaslightingNarrative}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondaryDark
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "🟢 Evidencia Pericial Real: ${commStrategy.forensicEvidenceCounter}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = GoldAccent
                                )
                            }
                        }

                        // Social Media Callout
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = NavyCard,
                            border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("LLAMADO A REDES SOCIALES & VEEDURÍAS", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = GoldAccent)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(commStrategy.socialMediaCallout, style = MaterialTheme.typography.bodySmall, color = TextPrimaryDark, lineHeight = 16.sp)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Bottom Action: Toggle Litigation
                Button(
                    onClick = onToggleLitigation,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .testTag("btn_toggle_case_litigation"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelectedForLitigation) AlertRed.copy(alpha = 0.85f) else GoldAccent,
                        contentColor = if (isSelectedForLitigation) Color.White else NavyDeep
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(
                        imageVector = if (isSelectedForLitigation) Icons.Default.Check else Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isSelectedForLitigation) "En Expediente de Litigio (Quitar)" else "Agregar a Expediente de Litigio",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
