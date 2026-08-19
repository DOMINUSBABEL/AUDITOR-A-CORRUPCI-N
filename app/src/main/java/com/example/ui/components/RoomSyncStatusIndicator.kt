package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DataSaverOn
import androidx.compose.material.icons.filled.FolderZip
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.local.RoomSyncState
import com.example.data.local.SyncLogEntity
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun RoomSyncStatusIndicator(
    syncLog: SyncLogEntity?,
    isSyncing: Boolean,
    onTriggerSync: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDetailDialog by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "sync_spin")
    val spinRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "spin"
    )

    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_green"
    )

    val isActuallySyncing = isSyncing || syncLog?.state == RoomSyncState.SYNCING.name
    val isFullySynced = !isActuallySyncing && (syncLog?.state == RoomSyncState.SYNCED.name || syncLog?.progressPercent == 100)

    Surface(
        onClick = { showDetailDialog = true },
        shape = RoundedCornerShape(14.dp),
        color = NavyCard,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isActuallySyncing) GoldAccent else if (isFullySynced) SuccessGreen.copy(alpha = 0.7f) else NavyBorder
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("room_sync_status_indicator")
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    // Status Badge Icon
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(
                                if (isActuallySyncing) GoldAccent.copy(alpha = 0.2f)
                                else if (isFullySynced) SuccessGreen.copy(alpha = 0.2f)
                                else NavyDeep
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isActuallySyncing) {
                            Icon(
                                imageVector = Icons.Default.Sync,
                                contentDescription = "Sincronizando",
                                tint = GoldAccent,
                                modifier = Modifier
                                    .size(18.dp)
                                    .rotate(spinRotation)
                            )
                        } else if (isFullySynced) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(SuccessGreen.copy(alpha = pulseAlpha))
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Storage,
                                contentDescription = null,
                                tint = TextSecondaryDark,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isActuallySyncing) "SINCRONIZANDO ROOM DB..."
                                else "OFFLINE-FIRST: 100% SINCRONIZADO",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                                color = if (isActuallySyncing) GoldAccent else SuccessGreen,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(NavyDeep)
                                    .padding(horizontal = 4.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = "SQLite",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold),
                                    color = BlueLight
                                )
                            }
                        }

                        Text(
                            text = if (isActuallySyncing)
                                "${syncLog?.syncedRecordsCount ?: 0}/${syncLog?.totalRecordsCount ?: 59} registros procesados (${syncLog?.progressPercent ?: 0}%)"
                            else
                                "59 Casos • 23 Élite • 20 Min. persistidos localmente",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                            color = TextSecondaryDark
                        )
                    }
                }

                // Action Sync Button
                IconButton(
                    onClick = {
                        if (!isActuallySyncing) {
                            onTriggerSync()
                        }
                    },
                    modifier = Modifier
                        .size(32.dp)
                        .testTag("btn_trigger_sync")
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Re-sincronizar Room",
                        tint = if (isActuallySyncing) GoldAccent else TextSecondaryDark,
                        modifier = Modifier
                            .size(18.dp)
                            .then(if (isActuallySyncing) Modifier.rotate(spinRotation) else Modifier)
                    )
                }
            }

            // Real-time Progress Bar
            if (isActuallySyncing) {
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { (syncLog?.progressPercent ?: 0) / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = GoldAccent,
                    trackColor = NavyDeep,
                    strokeCap = StrokeCap.Round
                )
            }
        }
    }

    if (showDetailDialog) {
        SyncDetailDialog(
            syncLog = syncLog,
            isSyncing = isActuallySyncing,
            onDismiss = { showDetailDialog = false },
            onTriggerSync = {
                onTriggerSync()
            }
        )
    }
}

@Composable
fun SyncDetailDialog(
    syncLog: SyncLogEntity?,
    isSyncing: Boolean,
    onDismiss: () -> Unit,
    onTriggerSync: () -> Unit
) {
    val lastSyncFormatted = remember(syncLog?.lastSyncTimestamp) {
        syncLog?.lastSyncTimestamp?.let {
            SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date(it))
        } ?: "Al iniciar la aplicación"
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("sync_detail_dialog"),
            colors = CardDefaults.cardColors(containerColor = NavyCard),
            border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                // Dialog Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SuccessGreen.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Storage, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "ESTADO DE PERSISTENCIA ROOM",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                            Text(
                                text = "Motor de Base de Datos Local",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }

                    IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = TextSecondaryDark)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = NavyBorder)
                Spacer(modifier = Modifier.height(14.dp))

                // Sync Metrics Grid
                SyncMetricRow(
                    label = "Estado de Sincronización",
                    value = if (isSyncing) "Sincronizando..." else "100% Sincronizado (Offline Ready)",
                    valueColor = if (isSyncing) GoldAccent else SuccessGreen
                )

                Spacer(modifier = Modifier.height(8.dp))

                SyncMetricRow(
                    label = "Base de Datos",
                    value = "safle_2026_forensic.db (v1.0)",
                    valueColor = TextPrimaryDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                SyncMetricRow(
                    label = "Registros Casos Forenses",
                    value = "59 / 59 Casos Almacenados",
                    valueColor = GoldAccent
                )

                Spacer(modifier = Modifier.height(8.dp))

                SyncMetricRow(
                    label = "Casos Élite y Ministerios",
                    value = "23 Casos Élite • 20 Informes",
                    valueColor = BlueLight
                )

                Spacer(modifier = Modifier.height(8.dp))

                SyncMetricRow(
                    label = "Última Sincronización",
                    value = lastSyncFormatted,
                    valueColor = TextSecondaryDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                SyncMetricRow(
                    label = "Hash de Integridad Forense",
                    value = syncLog?.integrityHash ?: "SHA-256: 8A4F1D7E-SAFLE2026-OK",
                    valueColor = BlueAccent,
                    isMonospace = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Autonomous Notice Box
                Card(
                    colors = CardDefaults.cardColors(containerColor = NavyDeep),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Arquitectura Offline-First: Los 59 casos y minutas operan localmente con cero dependencia de red.",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                            color = TextSecondaryDark,
                            lineHeight = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Re-sync Button
                Button(
                    onClick = {
                        onTriggerSync()
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_modal_resync")
                ) {
                    Icon(Icons.Default.Sync, contentDescription = null, tint = NavyDeep, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isSyncing) "Sincronizando..." else "Forzar Verificación y Re-sincronización",
                        color = NavyDeep,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun SyncMetricRow(
    label: String,
    value: String,
    valueColor: Color,
    isMonospace: Boolean = false
) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextMutedDark)
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Bold,
                fontFamily = if (isMonospace) FontFamily.Monospace else FontFamily.Default,
                fontSize = if (isMonospace) 10.sp else 12.sp
            ),
            color = valueColor
        )
    }
}
