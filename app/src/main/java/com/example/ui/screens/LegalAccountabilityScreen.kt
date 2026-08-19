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
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.HowToVote
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.JurisdictionType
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
fun LegalAccountabilityScreen(
    onNavigateToWorkbench: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expandedRouteId by remember { mutableStateOf<String?>("PENAL") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("legal_accountability_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(6.dp))

            // Header Banner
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
                                .background(GoldAccent.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Balance,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "ESTRATEGIA JURÍDICA & ACCOUNTABILITY",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                                color = GoldAccent
                            )
                            Text(
                                text = "6 Rutas de Judicialización, Control Político y Cero Impunidad",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Marco de acción integral para convertir los hallazgos forenses del Libro de la Verdad en imputaciones penales, fallos con responsabilidad fiscal, sanciones disciplinarias y control político efectivo.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        item {
            // Prescription & Term Alert Box
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, RiskCriticalRed.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.HourglassBottom, contentDescription = null, tint = RiskCriticalRed, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SEMÁFORO DE PRESCRIPCIÓN Y ACCIÓN INMEDIATA",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = RiskCriticalRed
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    PrescriptionRow(
                        jurisdiction = "Acción Fiscal (CGR)",
                        term = "5 Años desde ocurrencia",
                        status = "CRÍTICO: 14 Casos de 2022 requieren auto de apertura urgente.",
                        statusColor = RiskCriticalRed
                    )

                    PrescriptionRow(
                        jurisdiction = "Acción Disciplinaria (PGN)",
                        term = "5 Años para faltas gravísimas",
                        status = "ALERTA: Reclama pliego de cargos antes de liquidaciones.",
                        statusColor = RiskHighOrange
                    )

                    PrescriptionRow(
                        jurisdiction = "Acción Penal (FGN)",
                        term = "Hasta 20 Años (Peculado / Extinción)",
                        status = "VIGENTE: Permite persecución transnacional y comiso de bienes.",
                        statusColor = SuccessGreen
                    )
                }
            }
        }

        item {
            Text(
                text = "MATRIZ DE LAS 6 RUTAS DE ACCOUNTABILITY",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = GoldAccent
            )
        }

        val routes = listOf(
            AccountabilityRoute(
                id = "PENAL",
                title = "1. Ruta Penal (Fiscalía General de la Nación)",
                institution = "FGN • Unidad Delegada ante la Corte & Anticorrupción",
                icon = Icons.Default.Lock,
                badge = "Cárcel & Extinción",
                badgeColor = RiskCriticalRed,
                applicableArticles = listOf("Art. 397 C.P. (Peculado por Apropiación)", "Art. 410 C.P. (Contrato sin Cumplimiento de Requisitos)", "Art. 405 C.P. (Cohecho)", "Art. 340 C.P. (Concierto para Delinquir)", "Ley 1708 de 2014 (Extinción de Dominio)"),
                immediateActions = listOf(
                    "Radicación de denuncia penal con soporte probatorio pericial consolidado.",
                    "Solicitud urgente de audiencia de formulación de imputación de cargos.",
                    "Petición de medida de aseguramiento privativa de la libertad por peligro para la comunidad.",
                    "Medidas cautelares reales de embargo y secuestro sobre bienes y cuentas en el exterior."
                )
            ),
            AccountabilityRoute(
                id = "FISCAL",
                title = "2. Ruta de Control Fiscal (Contraloría CGR)",
                institution = "CGR • Sala Fiscal y Unidades Especiales de Investigaciones",
                icon = Icons.Default.Gavel,
                badge = "Embargo & Recuperación",
                badgeColor = GoldAccent,
                applicableArticles = listOf("Ley 610 de 2000 (Proceso de Responsabilidad Fiscal)", "D.L. 403 de 2020 (Control Fiscal Concomitante y Preventivo)", "Ley 1474 de 2011 (Estatuto Anticorrupción)"),
                immediateActions = listOf(
                    "Apertura formal de Proceso de Responsabilidad Fiscal (PRF) ordinario o verbal.",
                    "Decreto inmediato de medidas cautelares sobre bienes y cuentas de contratistas y ordenadores.",
                    "Vinculación y llamamiento en garantía a aseguradoras expedidoras de pólizas de anticipo.",
                    "Cobro coactivo forzoso con embargo de remanentes y derechos fiduciarios."
                )
            ),
            AccountabilityRoute(
                id = "DISCIPLINARIA",
                title = "3. Ruta Disciplinaria y Sancionatoria (Procuraduría PGN)",
                institution = "PGN • Sala Disciplinaria de Juzgamiento y Vigilancia Administrativa",
                icon = Icons.Default.Policy,
                badge = "Suspensión e Inhabilidad",
                badgeColor = RiskHighOrange,
                applicableArticles = listOf("Ley 1952 de 2019 / Ley 2094 de 2021 (Código General Disciplinario)", "Art. 54 Faltas Gravísimas contra el Patrimonio Público"),
                immediateActions = listOf(
                    "Suspensión provisional inmediata del cargo por 3 meses prorrogables para evitar reiteración.",
                    "Apertura de pliego de cargos disciplinarios por dolo manifiesto en la contratación.",
                    "Imposición de sanción de destitución e inhabilidad general para contratar de 10 a 20 años.",
                    "Traslado simultáneo de copias probatorias a la Fiscalía General de la Nación."
                )
            ),
            AccountabilityRoute(
                id = "CONTENCIOSO",
                title = "4. Ruta Contencioso-Administrativa (Consejo de Estado)",
                institution = "Tribunales Administrativos y Consejo de Estado (Sección Tercera)",
                icon = Icons.Default.AccountBalance,
                badge = "Nulidad & Moralidad",
                badgeColor = BlueAccent,
                applicableArticles = listOf("Art. 44 Ley 80 de 1993 (Nulidad Absoluta de Contratos Estatales)", "Ley 472 de 1998 (Acciones Populares por Moralidad Administrativa)", "Ley 1437 de 2011 (CPACA)"),
                immediateActions = listOf(
                    "Demanda de Acción Popular para proteger el patrimonio colectivo y la moralidad pública.",
                    "Solicitud de Medida Cautelar de suspensión de efectos del contrato y congelación de pagos.",
                    "Demanda de nulidad absoluta del contrato estatal por objeto ilícito y violación del régimen legal.",
                    "Restitución mutua e indemnización integral por daños y perjuicios al Estado."
                )
            ),
            AccountabilityRoute(
                id = "CONSTITUCIONAL",
                title = "5. Ruta Constitucional (Corte Constitucional / Tutela)",
                institution = "Jueces de Tutela y Corte Constitucional (Bloque de Constitucionalidad)",
                icon = Icons.Default.Shield,
                badge = "Protección Inmediata",
                badgeColor = SuccessGreen,
                applicableArticles = listOf("Art. 86 Constitución Política", "Decreto 2591 de 1991", "Sentencia T-302 de 2017 (Estado de Cosas Inconstitucional en La Guajira)"),
                immediateActions = listOf(
                    "Acción de Tutela con solicitud de medidas provisionales de protección inminente.",
                    "Protección urgente al derecho fundamental a la vida, agua potable, salud y alimentación de menores.",
                    "Orden judicial perentoria de provisión de agua y desbloqueo de servicios médicos hospitalarios.",
                    "Monitoreo de desacato con multas y arrestos para funcionarios renuentes."
                )
            ),
            AccountabilityRoute(
                id = "POLITICA",
                title = "6. Ruta de Control Político & Rendición Parlamentaria",
                institution = "Senado de la República • Cámara de Representantes • Veedurías",
                icon = Icons.Default.HowToVote,
                badge = "Censura & Veeduría",
                badgeColor = BlueLight,
                applicableArticles = listOf("Art. 135 Numeral 9 Constitución Política (Moción de Censura)", "Ley 5 de 1992 (Reglamento del Congreso)", "Ley 850 de 2003 (Veedurías Ciudadanas)"),
                immediateActions = listOf(
                    "Promoción de Moción de Censura a Ministros por negligencia y tolerancia ante el detrimento.",
                    "Debates de control político con transmisión nacional y citación a entes de control.",
                    "Constitución de Comisiones Accidentales de Seguimiento a Obras Críticas.",
                    "Remisión del dossier del Libro de la Verdad a organismos multilaterales (OCDE / Transparencia)."
                )
            )
        )

        items(routes) { route ->
            val isExpanded = expandedRouteId == route.id

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expandedRouteId = if (isExpanded) null else route.id
                    },
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    if (isExpanded) route.badgeColor else NavyBorder
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(route.badgeColor.copy(alpha = 0.18f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(imageVector = route.icon, contentDescription = null, tint = route.badgeColor, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = route.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimaryDark
                                )
                                Text(
                                    text = route.institution,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondaryDark
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(route.badgeColor.copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = route.badge,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = route.badgeColor,
                                fontSize = 10.sp
                            )
                        }
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(modifier = Modifier.padding(top = 12.dp)) {
                            HorizontalDivider(color = NavyBorder)
                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "NORMAS Y FUNDAMENTOS INVOCADOS:",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            route.applicableArticles.forEach { art ->
                                Row(modifier = Modifier.padding(vertical = 2.dp)) {
                                    Text("• ", color = GoldAccent, fontWeight = FontWeight.Bold)
                                    Text(art, style = MaterialTheme.typography.bodySmall, color = TextPrimaryDark)
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "ACCIONES ESTRATÉGICAS DE IMPACTO INMEDIATO:",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = BlueLight
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            route.immediateActions.forEach { act ->
                                Row(
                                    modifier = Modifier.padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.padding(top = 2.dp).size(14.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(act, style = MaterialTheme.typography.bodySmall, color = TextSecondaryDark)
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            // Action to Litigate in Workbench
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavySurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AssignmentTurnedIn, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "¿DESEA CONSTRUIR LA MINUTA DE RADICACIÓN?",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Acceda al Constructor Forense de Minutas para estructurar automáticamente la denuncia penal, queja disciplinaria o demanda popular con los casos seleccionados.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = onNavigateToWorkbench,
                        colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().testTag("btn_go_to_workbench_from_accountability")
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

private data class AccountabilityRoute(
    val id: String,
    val title: String,
    val institution: String,
    val icon: ImageVector,
    val badge: String,
    val badgeColor: Color,
    val applicableArticles: List<String>,
    val immediateActions: List<String>
)

@Composable
private fun PrescriptionRow(
    jurisdiction: String,
    term: String,
    status: String,
    statusColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .padding(top = 4.dp)
                .size(8.dp)
                .clip(CircleShape)
                .background(statusColor)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(jurisdiction, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = TextPrimaryDark)
                Text(term, style = MaterialTheme.typography.labelSmall, color = TextMutedDark)
            }
            Text(status, style = MaterialTheme.typography.labelSmall, color = statusColor)
        }
    }
}
