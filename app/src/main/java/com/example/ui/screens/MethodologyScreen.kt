package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SafleRepository
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark

@Composable
fun MethodologyScreen(
    onExportJson: () -> String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("methodology_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))

            // Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(GoldAccent.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(24.dp))
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "METODOLOGÍA DEL EMPALME 2026",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                            Text(
                                text = "Rigor Técnico, Evidencia y Control Forense",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "El 'Libro de la Verdad' es el resultado del proceso de empalme ciudadano y técnico más riguroso en la historia republicana de Colombia, fundamentado en auditoría de datos oficiales y cruces con organismos de control.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        item {
            // Volunteer Mobilization Stats
            Text(
                text = "FUERZA TÉCNICA Y VOLUNTARIADO",
                style = MaterialTheme.typography.labelLarge,
                color = GoldAccent
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("TOTAL VOLUNTARIOS", style = MaterialTheme.typography.labelSmall, color = TextMutedDark, fontSize = 10.sp)
                        Text(SafleRepository.VOLUNTEERS_TOTAL, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black), color = GoldAccent)
                        Text("Profesionales y expertos", style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark)
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("POR PLATAFORMA", style = MaterialTheme.typography.labelSmall, color = TextMutedDark, fontSize = 10.sp)
                        Text(SafleRepository.VOLUNTEERS_PLATFORM, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black), color = BlueLight)
                        Text("Auditores digitales", style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark)
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("TERRITORIALES", style = MaterialTheme.typography.labelSmall, color = TextMutedDark, fontSize = 10.sp)
                        Text(SafleRepository.VOLUNTEERS_REGIONAL, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black), color = SuccessGreen)
                        Text("En territorio", style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark)
                    }
                }
            }
        }

        item {
            // 6 Validation Mechanisms
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "6 MECANISMOS DE VALIDACIÓN Y CONTROL",
                        style = MaterialTheme.typography.labelLarge,
                        color = BlueAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    val mechanisms = listOf(
                        "1. Cruce Directo SECOP I & II" to "Trazabilidad de contratos, modificaciones, adendas y pagos.",
                        "2. Conciliación SIIF Nación II" to "Verificación de PAC, reservas presupuestales y cuentas por pagar.",
                        "3. Reportes de Control Fiscal (CGR)" to "Dictámenes periciales, hallazgos fiscales e informes de auditoría.",
                        "4. Fichas de Vigilancia Preventiva (PGN)" to "Indagaciones preliminares y procesos disciplinarios activos.",
                        "5. Inspecciones Periciales en Terreno" to "Constatación física del estado de obras y convenios solidarios.",
                        "6. Triangulación con Denuncias Ciudadanas" to "Verificación documental de alertas recibidas de veedurías y gremios."
                    )

                    mechanisms.forEach { (title, desc) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.padding(top = 2.dp).size(14.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = TextPrimaryDark)
                                Text(desc, style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark)
                            }
                        }
                    }
                }
            }
        }

        item {
            // Room SQLite Offline-First Engine Specification
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Security, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "ARQUITECTURA OFFLINE-FIRST (ROOM DB)",
                            style = MaterialTheme.typography.labelLarge,
                            color = SuccessGreen
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "El sistema utiliza una base de datos local SQLite administrada con Android Room 2.6.1 y Kotlin Flow reactivo. Todos los 59 casos forenses, 23 litigios élite y 20 carteras ministeriales se almacenan cifrados y persistidos en el almacenamiento seguro del dispositivo para garantizar disponibilidad ininterrumpida y soberanía probatoria.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        item {
            // 5 Principles of Patria Milagro
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "PRINCIPIOS RESTAURADORES (PATRIA MILAGRO)",
                        style = MaterialTheme.typography.labelLarge,
                        color = GoldAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    val principles = listOf(
                        "1. Rigor Técnico y Mérito" to "Nombramiento de profesionales idóneos y desmonte de nóminas paralelas.",
                        "2. Transparencia Absoluta" to "Publicación irrestricta de datos abiertos y erradicación de trámites secretos.",
                        "3. Eficiencia en la Inversión" to "Priorización de proyectos por impacto ciudadano real y no por anuncio mediático.",
                        "4. Seguridad Jurídica y Confianza" to "Respeto a las reglas de juego, descentralización y estabilidad regulatoria.",
                        "5. Cero Tolerancia a la Corrupción" to "Litigio estratégico preventivo y articulación permanente con FGN, CGR y PGN."
                    )

                    principles.forEach { (title, desc) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(Icons.Default.MilitaryTech, contentDescription = null, tint = GoldAccent, modifier = Modifier.padding(top = 2.dp).size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = TextPrimaryDark)
                                Text(desc, style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark)
                            }
                        }
                    }
                }
            }
        }

        item {
            // Data Export Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavySurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "EXPORTACIÓN DE DATOS & INTEROPERABILIDAD",
                        style = MaterialTheme.typography.labelLarge,
                        color = BlueLight
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Exporte la base de datos estructural del Libro de la Verdad (JSON) para integración con sistemas de analítica, bases de datos o radicación institucional.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            val json = onExportJson()
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = ClipData.newPlainText("SAFLE-2026 Dataset", json)
                            clipboard.setPrimaryClip(clip)
                            Toast.makeText(context, "¡Dataset JSON copiado al portapapeles!", Toast.LENGTH_SHORT).show()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NavyDeep),
                        border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().testTag("btn_export_json")
                    ) {
                        Icon(Icons.Default.DataObject, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Copiar Dataset Completo (JSON)", color = GoldAccent, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
