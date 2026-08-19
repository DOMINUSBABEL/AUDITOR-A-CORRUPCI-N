package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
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
import com.example.model.GeneratedMinuta
import com.example.model.JurisdictionType
import com.example.ui.theme.BlueAccent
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
fun LitigationWorkbenchScreen(
    selectedCaseIds: Set<Int>,
    currentActionType: JurisdictionType,
    complainantName: String,
    additionalNotes: String,
    generatedMinuta: GeneratedMinuta?,
    onActionTypeChange: (JurisdictionType) -> Unit,
    onComplainantChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onRemoveCase: (Int) -> Unit,
    onRegenerate: () -> Unit,
    fullMinutaMarkdown: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val casesInFolder = SafleRepository.allCases.filter { selectedCaseIds.contains(it.id) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("litigation_workbench_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))

            // Header Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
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
                            Icon(Icons.Default.EditNote, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(24.dp))
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "CONSTRUCTOR DE LITIGIO FORENSE",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                            Text(
                                text = "Asistente Jurídico Automatizado SAFLE-2026",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Genere minutas técnicas de Denuncia Penal (FGN), Proceso Fiscal (CGR), Queja Disciplinaria (PGN), Nulidad Simple (Consejo de Estado) o Tutela basándose en las evidencias del empalme.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        item {
            // Step 1: Select Jurisdiction
            Text(
                text = "1. SELECCIONE LA JURISDICCIÓN E INSTANCIA",
                style = MaterialTheme.typography.labelLarge,
                color = GoldAccent
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                JurisdictionType.values().forEach { jType ->
                    val isSelected = currentActionType == jType
                    FilterChip(
                        selected = isSelected,
                        onClick = { onActionTypeChange(jType) },
                        label = {
                            Column(modifier = Modifier.padding(vertical = 2.dp)) {
                                Text(jType.displayName, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                Text(jType.institution, fontSize = 9.sp)
                            }
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyCard,
                            selectedContainerColor = GoldAccent.copy(alpha = 0.25f),
                            labelColor = TextSecondaryDark,
                            selectedLabelColor = GoldAccent
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = NavyBorder,
                            selectedBorderColor = GoldAccent
                        )
                    )
                }
            }
        }

        item {
            // Step 2: Selected Cases
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "2. CASOS EN EL EXPEDIENTE (${casesInFolder.size})",
                    style = MaterialTheme.typography.labelLarge,
                    color = GoldAccent
                )

                if (casesInFolder.isNotEmpty()) {
                    Text(
                        text = "Autogenerando...",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuccessGreen
                    )
                }
            }
        }

        if (casesInFolder.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No hay casos seleccionados",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = TextPrimaryDark
                        )
                        Text(
                            text = "Vaya a '59 Casos' o al 'Tablero' y toque '+' para agregar casos a este expediente.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMutedDark,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(casesInFolder) { c ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(GoldAccent.copy(alpha = 0.2f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("#${c.number}", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(c.title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = TextPrimaryDark, maxLines = 1)
                            Text("${c.sector} • ${c.amountFormatted}", style = MaterialTheme.typography.labelSmall, color = TextMutedDark)
                        }

                        IconButton(
                            onClick = { onRemoveCase(c.id) },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Quitar", tint = RiskCriticalRed, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }

        item {
            // Step 3: Complainant and Observations
            Text(
                text = "3. DATOS DEL ACCIONANTE Y NOTAS PERICIALES",
                style = MaterialTheme.typography.labelLarge,
                color = GoldAccent
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = complainantName,
                onValueChange = onComplainantChange,
                label = { Text("Nombre del Quejoso / Accionante / Entidad") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_complainant_name"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = NavyCard,
                    unfocusedContainerColor = NavyCard,
                    focusedBorderColor = GoldAccent,
                    unfocusedBorderColor = NavyBorder,
                    focusedTextColor = TextPrimaryDark,
                    unfocusedTextColor = TextPrimaryDark,
                    focusedLabelColor = GoldAccent,
                    unfocusedLabelColor = TextSecondaryDark
                ),
                shape = RoundedCornerShape(10.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = additionalNotes,
                onValueChange = onNotesChange,
                label = { Text("Observaciones periciales adicionales (opcional)") },
                placeholder = { Text("Ej: Se adjunta informe de auditoría forense con fecha agosto 2026...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_additional_notes"),
                minLines = 2,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = NavyCard,
                    unfocusedContainerColor = NavyCard,
                    focusedBorderColor = GoldAccent,
                    unfocusedBorderColor = NavyBorder,
                    focusedTextColor = TextPrimaryDark,
                    unfocusedTextColor = TextPrimaryDark,
                    focusedLabelColor = GoldAccent,
                    unfocusedLabelColor = TextSecondaryDark
                ),
                shape = RoundedCornerShape(10.dp)
            )
        }

        item {
            // Action Buttons Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Minuta SAFLE-2026", fullMinutaMarkdown)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(context, "¡Minuta copiada al portapapeles!", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_copy_minuta"),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.ContentCopy, contentDescription = null, tint = NavyDeep, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Copiar Minuta", color = NavyDeep, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                OutlinedButton(
                    onClick = onRegenerate,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_regenerate_minuta"),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = BlueAccent, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Actualizar", color = BlueAccent, fontSize = 13.sp)
                }
            }
        }

        if (generatedMinuta != null) {
            item {
                // Minuta Formal Document Preview
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = NavySurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "VISTA PREVIA DEL DOCUMENTO JURÍDICO",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = generatedMinuta.title,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = TextPrimaryDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Destinatario: ${generatedMinuta.destinationEntity}",
                            style = MaterialTheme.typography.labelSmall,
                            color = BlueAccent
                        )
                        Text(
                            text = "Fecha: ${generatedMinuta.date} • Radicado: ${generatedMinuta.id}",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMutedDark
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(NavyDeep)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = fullMinutaMarkdown,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                                    fontSize = 11.sp
                                ),
                                color = TextPrimaryDark,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
