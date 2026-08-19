package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DepartmentGeo
import com.example.data.SafleGeoData
import com.example.data.SafleRepository
import com.example.model.ForensicCase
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
import kotlin.math.roundToInt

@Composable
fun InteractiveColombiaMap(
    cases: List<ForensicCase>,
    selectedCase: ForensicCase?,
    selectedDepartment: String?,
    litigationSelectedIds: Set<Int>,
    onSelectCase: (ForensicCase) -> Unit,
    onSelectDepartment: (String?) -> Unit,
    onOpenCaseDetail: (ForensicCase) -> Unit,
    onToggleLitigation: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpandedMap by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "map_pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_radius"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha"
    )

    // Group cases by department
    val departmentCases = remember(cases) {
        cases.groupBy { it.department }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("interactive_colombia_map_card"),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Info Row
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
                            .background(GoldAccent.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "MAPA FORENSE GEORREFERENCIADO",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent
                        )
                        Text(
                            text = "${cases.size} casos geolocalizados en Colombia",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondaryDark
                        )
                    }
                }

                if (selectedDepartment != null) {
                    Surface(
                        onClick = { onSelectDepartment(null) },
                        shape = RoundedCornerShape(20.dp),
                        color = NavySurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = selectedDepartment,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent,
                                fontSize = 10.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.Close, contentDescription = "Quitar filtro", tint = GoldAccent, modifier = Modifier.size(12.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Interactive Map Canvas Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(NavyDeep)
                    .border(1.dp, NavyBorder, RoundedCornerShape(14.dp))
            ) {
                // Background Vector Silhouette of Colombia
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawColombiaSilhouette(size.width, size.height)
                }

                // Department Node Markers
                SafleGeoData.departments.forEach { dept ->
                    val deptCaseList = departmentCases[dept.name] ?: emptyList()
                    val hasCases = deptCaseList.isNotEmpty()
                    val isSelected = selectedDepartment == dept.name

                    if (hasCases || isSelected) {
                        val totalBillion = deptCaseList.sumOf { it.amountNumericBillions }
                        val isCriticalRisk = totalBillion >= 1.0

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            // Normalized coordinates placement
                            val offsetX = dept.mapNormX
                            val offsetY = dept.mapNormY

                            DepartmentMarkerPin(
                                dept = dept,
                                caseCount = deptCaseList.size,
                                totalBillion = totalBillion,
                                isSelected = isSelected,
                                isCritical = isCriticalRisk,
                                pulseRadius = if (isCriticalRisk || isSelected) pulseRadius else 1.0f,
                                pulseAlpha = if (isCriticalRisk || isSelected) pulseAlpha else 0f,
                                normX = offsetX,
                                normY = offsetY,
                                onClick = {
                                    onSelectDepartment(if (isSelected) null else dept.name)
                                    if (deptCaseList.isNotEmpty()) {
                                        onSelectCase(deptCaseList.first())
                                    }
                                }
                            )
                        }
                    }
                }

                // Map Legend / Instructions
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(NavyCard.copy(alpha = 0.85f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(RiskCriticalRed)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Toque un departamento para ver casos",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMutedDark,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Selected Case Summary / Callout Banner
            AnimatedVisibility(
                visible = selectedCase != null,
                enter = fadeIn() + slideInVertically(),
                exit = fadeOut() + slideOutVertically()
            ) {
                selectedCase?.let { c ->
                    CaseMapCalloutCard(
                        case = c,
                        isInLitigation = litigationSelectedIds.contains(c.id),
                        onOpenDetail = { onOpenCaseDetail(c) },
                        onToggleLitigation = { onToggleLitigation(c.id) }
                    )
                }
            }

            // Department Quick Filter Chips
            if (selectedDepartment != null && departmentCases[selectedDepartment]?.isNotEmpty() == true) {
                val currentDeptCases = departmentCases[selectedDepartment] ?: emptyList()
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Casos en $selectedDepartment (${currentDeptCases.size}):",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = GoldAccent
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(currentDeptCases) { c ->
                        val isCaseActive = selectedCase?.id == c.id
                        Surface(
                            onClick = { onSelectCase(c) },
                            shape = RoundedCornerShape(8.dp),
                            color = if (isCaseActive) NavySurface else NavyDeep,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isCaseActive) GoldAccent else NavyBorder
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "#${c.number} ${c.entity}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = if (isCaseActive) GoldAccent else TextPrimaryDark,
                                    fontSize = 11.sp
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = c.amountFormatted,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFD54F),
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DepartmentMarkerPin(
    dept: DepartmentGeo,
    caseCount: Int,
    totalBillion: Double,
    isSelected: Boolean,
    isCritical: Boolean,
    pulseRadius: Float,
    pulseAlpha: Float,
    normX: Float,
    normY: Float,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Layout inside Box with fractional offsets
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 0.dp, y = 0.dp)
                .fillMaxSize()
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(dept.name) {
                        detectTapGestures { offset ->
                            val x = normX * size.width
                            val y = normY * size.height
                            val touchRadius = 32.dp.toPx()
                            val distSq = (offset.x - x) * (offset.x - x) + (offset.y - y) * (offset.y - y)
                            if (distSq <= touchRadius * touchRadius) {
                                onClick()
                            }
                        }
                    }
            ) {
                val cx = normX * size.width
                val cy = normY * size.height
                val baseRadius = if (isSelected) 14.dp.toPx() else 10.dp.toPx()

                // Pulsing outer ripple
                if (pulseAlpha > 0f) {
                    drawCircle(
                        color = if (isCritical) RiskCriticalRed.copy(alpha = pulseAlpha) else GoldAccent.copy(alpha = pulseAlpha),
                        radius = baseRadius * pulseRadius,
                        center = Offset(cx, cy)
                    )
                }

                // Pin base glow
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            (if (isCritical) RiskCriticalRed else GoldAccent).copy(alpha = 0.6f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = baseRadius * 1.5f
                    ),
                    radius = baseRadius * 1.5f,
                    center = Offset(cx, cy)
                )

                // Main Marker Circle
                drawCircle(
                    color = if (isSelected) GoldAccent else if (isCritical) RiskCriticalRed else NavyPrimary,
                    radius = baseRadius,
                    center = Offset(cx, cy)
                )

                // Border
                drawCircle(
                    color = if (isSelected) TextPrimaryDark else GoldAccent,
                    radius = baseRadius,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2.dp.toPx())
                )
            }
        }
    }
}

private fun DrawScope.drawColombiaSilhouette(w: Float, h: Float) {
    // Map grid lines
    val gridColor = NavyBorder.copy(alpha = 0.4f)
    for (i in 1..4) {
        drawLine(
            color = gridColor,
            start = Offset(0f, h * i / 5f),
            end = Offset(w, h * i / 5f),
            strokeWidth = 1f
        )
        drawLine(
            color = gridColor,
            start = Offset(w * i / 5f, 0f),
            end = Offset(w * i / 5f, h),
            strokeWidth = 1f
        )
    }

    // Stylized outline polygon representing Colombia geography
    val outlinePath = Path().apply {
        // Northern point (La Guajira)
        moveTo(w * 0.49f, h * 0.05f)
        // Peninsula curve
        lineTo(w * 0.53f, h * 0.08f)
        lineTo(w * 0.47f, h * 0.16f) // Cesar / Venezuelan border
        lineTo(w * 0.54f, h * 0.25f) // Norte de Santander (Catatumbo)
        lineTo(w * 0.52f, h * 0.32f)
        lineTo(w * 0.72f, h * 0.30f) // Arauca frontier
        lineTo(w * 0.82f, h * 0.47f) // Vichada (Puerto Carreño)
        lineTo(w * 0.88f, h * 0.58f) // Guainía
        lineTo(w * 0.75f, h * 0.69f) // Vaupés
        lineTo(w * 0.64f, h * 0.87f) // Leticia / Amazonas
        lineTo(w * 0.58f, h * 0.85f)
        lineTo(w * 0.25f, h * 0.74f) // Putumayo
        lineTo(w * 0.11f, h * 0.68f) // Nariño (Tumaco / Pacific coast)
        lineTo(w * 0.16f, h * 0.55f) // Valle del Cauca (Buenaventura)
        lineTo(w * 0.17f, h * 0.39f) // Chocó
        lineTo(w * 0.23f, h * 0.23f) // Golfo de Urabá
        lineTo(w * 0.28f, h * 0.18f) // Córdoba coast
        lineTo(w * 0.35f, h * 0.09f) // Barranquilla / Magdalena
        lineTo(w * 0.39f, h * 0.11f) // Santa Marta
        close()
    }

    // Fill polygon with deep institutional elevation gradient
    drawPath(
        path = outlinePath,
        brush = Brush.verticalGradient(
            colors = listOf(
                NavyPrimary.copy(alpha = 0.7f),
                NavySurface.copy(alpha = 0.5f),
                NavyDeep.copy(alpha = 0.8f)
            )
        )
    )

    // Draw outline stroke with gold sheen
    drawPath(
        path = outlinePath,
        color = GoldAccent.copy(alpha = 0.5f),
        style = Stroke(width = 2.dp.toPx())
    )

    // San Andrés / Insular representation
    drawCircle(
        color = BlueAccent.copy(alpha = 0.8f),
        radius = 5.dp.toPx(),
        center = Offset(w * 0.10f, h * 0.04f)
    )
    drawCircle(
        color = GoldAccent,
        radius = 5.dp.toPx(),
        center = Offset(w * 0.10f, h * 0.04f),
        style = Stroke(width = 1.5.dp.toPx())
    )
}

@Composable
fun CaseMapCalloutCard(
    case: ForensicCase,
    isInLitigation: Boolean,
    onOpenDetail: () -> Unit,
    onToggleLitigation: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("map_case_callout_${case.number}"),
        colors = CardDefaults.cardColors(containerColor = NavySurface),
        border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(GoldAccent.copy(alpha = 0.25f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "CASO #${case.number}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent,
                            fontSize = 11.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "${case.department} • ${case.locationName}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = BlueLight,
                        maxLines = 1
                    )
                }

                IconButton(
                    onClick = onToggleLitigation,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = if (isInLitigation) Icons.Default.Check else Icons.Default.Add,
                        contentDescription = "Agregar a litigio",
                        tint = if (isInLitigation) GoldAccent else TextSecondaryDark,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = case.title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimaryDark,
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Patrón: ${case.behaviorCode} • ${case.sector}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMutedDark
                )

                Text(
                    text = case.amountFormatted,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Black),
                    color = Color(0xFFFFD54F)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                onClick = onOpenDetail,
                shape = RoundedCornerShape(8.dp),
                color = NavyDeep,
                border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = BlueAccent, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Ver Ficha Pericial Completa y Evidencias",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = BlueAccent
                    )
                }
            }
        }
    }
}
