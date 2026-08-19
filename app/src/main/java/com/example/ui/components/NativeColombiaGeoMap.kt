package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DepartmentGeo
import com.example.data.SafleGeoData
import com.example.model.ForensicCase
import com.example.ui.theme.AlertRed
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldMuted
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskHigh
import com.example.ui.theme.RiskMedium
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import kotlin.math.sqrt

enum class MapHeatmapMode {
    DETRIMENT_AMOUNT, // Heatmap based on total billion pesos
    CASE_COUNT,       // Heatmap based on count of forensic cases
    PLAIN_INSTITUTIONAL
}

@Composable
fun NativeColombiaGeoMap(
    cases: List<ForensicCase>,
    selectedCase: ForensicCase?,
    selectedDepartment: String?,
    litigationSelectedIds: Set<Int>,
    modifier: Modifier = Modifier,
    onSelectCase: (ForensicCase) -> Unit,
    onSelectDepartment: (String) -> Unit,
    onOpenCaseDetail: (ForensicCase) -> Unit,
    onToggleLitigation: (Int) -> Unit
) {
    // Map Transformations (Zoom & Pan)
    var scale by remember { mutableFloatStateOf(1.0f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    var heatmapMode by remember { mutableStateOf(MapHeatmapMode.DETRIMENT_AMOUNT) }
    var hoveredDept by remember { mutableStateOf<String?>(null) }
    var focusedCase by remember(selectedCase) { mutableStateOf(selectedCase) }

    val textMeasurer = rememberTextMeasurer()

    // Aggregate statistics per department
    val departmentStats = remember(cases) {
        SafleGeoData.departments.associate { dept ->
            val deptCases = cases.filter { it.department.equals(dept.name, ignoreCase = true) }
            val totalAmount = deptCases.sumOf { it.amountNumericBillions }
            dept.name to Pair(deptCases.size, totalAmount)
        }
    }

    val maxDeptAmount = remember(departmentStats) {
        departmentStats.values.maxOfOrNull { it.second } ?: 1.0
    }

    // Top Departments for Quick Filter Carousel
    val topDepts = remember(departmentStats) {
        departmentStats.entries
            .filter { it.key != "Nacional" && it.value.first > 0 }
            .sortedByDescending { it.value.second }
            .map { it.key }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("native_colombia_geo_map"),
        colors = CardDefaults.cardColors(containerColor = NavySurface),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // Header Toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyCard)
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(GoldAccent, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "MAPA FORENSE VECTORIAL • COLOMBIA",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = GoldAccent
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Heatmap Mode Toggle
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = NavyDeep,
                        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                        modifier = Modifier.height(28.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 6.dp)
                        ) {
                            Text(
                                text = when (heatmapMode) {
                                    MapHeatmapMode.DETRIMENT_AMOUNT -> "Calor: $ Billones"
                                    MapHeatmapMode.CASE_COUNT -> "Calor: Nº Casos"
                                    MapHeatmapMode.PLAIN_INSTITUTIONAL -> "Modo Político"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = BlueLight
                            )
                            IconButton(
                                onClick = {
                                    heatmapMode = when (heatmapMode) {
                                        MapHeatmapMode.DETRIMENT_AMOUNT -> MapHeatmapMode.CASE_COUNT
                                        MapHeatmapMode.CASE_COUNT -> MapHeatmapMode.PLAIN_INSTITUTIONAL
                                        MapHeatmapMode.PLAIN_INSTITUTIONAL -> MapHeatmapMode.DETRIMENT_AMOUNT
                                    }
                                },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(Icons.Default.Layers, contentDescription = "Cambiar modo mapa", tint = GoldAccent, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }

            // Quick Department Selector Carousel
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = selectedDepartment == null,
                    onClick = {
                        onSelectDepartment("")
                        scale = 1.0f
                        offsetX = 0f
                        offsetY = 0f
                    },
                    label = { Text("🇨🇴 Toda Colombia (${cases.size})", fontSize = 11.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GoldAccent,
                        selectedLabelColor = NavyDeep,
                        containerColor = NavyCard,
                        labelColor = TextPrimaryDark
                    )
                )

                topDepts.forEach { deptName ->
                    val stats = departmentStats[deptName]
                    val isSelected = selectedDepartment.equals(deptName, ignoreCase = true)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            onSelectDepartment(deptName)
                            // Smoothly center on department
                            val deptGeo = SafleGeoData.getGeoForDepartment(deptName)
                            scale = 1.8f
                            // Center normalized offset
                            offsetX = -(deptGeo.mapNormX - 0.45f) * 300f
                            offsetY = -(deptGeo.mapNormY - 0.45f) * 300f
                        },
                        label = {
                            Text(
                                text = "$deptName (${stats?.first ?: 0})",
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BlueAccent,
                            selectedLabelColor = Color.White,
                            containerColor = NavyCard,
                            labelColor = TextSecondaryDark
                        )
                    )
                }
            }

            // Map Interactive Canvas Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .background(NavyDeep)
                    .clipToBounds()
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            scale = (scale * zoom).coerceIn(0.9f, 5.0f)
                            offsetX = (offsetX + pan.x).coerceIn(-600f, 600f)
                            offsetY = (offsetY + pan.y).coerceIn(-600f, 600f)
                        }
                    }
                    .pointerInput(cases, scale, offsetX, offsetY) {
                        detectTapGestures { tapOffset ->
                            // Find closest department or case marker
                            val mapW = size.width.toFloat()
                            val mapH = size.height.toFloat()

                            var clickedCase: ForensicCase? = null
                            var minDistance = Float.MAX_VALUE

                            cases.forEach { case ->
                                val deptGeo = SafleGeoData.getGeoForDepartment(case.department)
                                val normX = deptGeo.mapNormX
                                val normY = deptGeo.mapNormY

                                // Transform to canvas coordinates with zoom/pan
                                val pinX = (normX * mapW) * scale + offsetX + (mapW * (1f - scale) / 2f)
                                val pinY = (normY * mapH) * scale + offsetY + (mapH * (1f - scale) / 2f)

                                val dx = tapOffset.x - pinX
                                val dy = tapOffset.y - pinY
                                val dist = sqrt(dx * dx + dy * dy)

                                if (dist < 40f && dist < minDistance) {
                                    minDistance = dist
                                    clickedCase = case
                                }
                            }

                            if (clickedCase != null) {
                                focusedCase = clickedCase
                                onSelectCase(clickedCase!!)
                            } else {
                                // Check if tapped near any department center
                                SafleGeoData.departments.forEach { dept ->
                                    val dX = (dept.mapNormX * mapW) * scale + offsetX + (mapW * (1f - scale) / 2f)
                                    val dY = (dept.mapNormY * mapH) * scale + offsetY + (mapH * (1f - scale) / 2f)
                                    val dist = sqrt((tapOffset.x - dX) * (tapOffset.x - dX) + (tapOffset.y - dY) * (tapOffset.y - dY))
                                    if (dist < 50f) {
                                        hoveredDept = dept.name
                                        onSelectDepartment(dept.name)
                                        val firstCaseInDept = cases.firstOrNull { it.department.equals(dept.name, ignoreCase = true) }
                                        if (firstCaseInDept != null) {
                                            focusedCase = firstCaseInDept
                                            onSelectCase(firstCaseInDept)
                                        }
                                    }
                                }
                            }
                        }
                    }
            ) {
                // Compose Canvas for Rendering Colombia Regions and Pins
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val canvasWidth = size.width
                    val canvasHeight = size.height

                    // Background Grid / Coordinates Lines
                    drawGeographicGrid(canvasWidth, canvasHeight, scale, offsetX, offsetY)

                    // Draw Colombia Continental & Natural Regions Silhouettes
                    drawColombiaRegions(
                        canvasWidth = canvasWidth,
                        canvasHeight = canvasHeight,
                        scale = scale,
                        offsetX = offsetX,
                        offsetY = offsetY,
                        heatmapMode = heatmapMode,
                        departmentStats = departmentStats,
                        maxDeptAmount = maxDeptAmount,
                        selectedDepartment = selectedDepartment
                    )

                    // Draw Department Labels & Case Badges
                    SafleGeoData.departments.forEach { dept ->
                        if (dept.name != "Nacional") {
                            val stats = departmentStats[dept.name]
                            val caseCount = stats?.first ?: 0
                            val amount = stats?.second ?: 0.0

                            val dX = (dept.mapNormX * canvasWidth) * scale + offsetX + (canvasWidth * (1f - scale) / 2f)
                            val dY = (dept.mapNormY * canvasHeight) * scale + offsetY + (canvasHeight * (1f - scale) / 2f)

                            if (dX in -50f..(canvasWidth + 50f) && dY in -50f..(canvasHeight + 50f)) {
                                if (caseCount > 0 && scale >= 1.2f) {
                                    // Department Name Label
                                    val textResult = textMeasurer.measure(
                                        text = "${dept.name.take(9)} ($caseCount)",
                                        style = TextStyle(
                                            fontSize = (9 * scale.coerceIn(1f, 1.4f)).sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (selectedDepartment.equals(dept.name, ignoreCase = true)) GoldAccent else TextSecondaryDark
                                        )
                                    )
                                    drawText(
                                        textLayoutResult = textResult,
                                        topLeft = Offset(dX - textResult.size.width / 2f, dY + 12f)
                                    )
                                }
                            }
                        }
                    }

                    // Draw Case Forensic Pins
                    cases.forEach { case ->
                        val deptGeo = SafleGeoData.getGeoForDepartment(case.department)
                        val normX = deptGeo.mapNormX
                        val normY = deptGeo.mapNormY

                        val pinX = (normX * canvasWidth) * scale + offsetX + (canvasWidth * (1f - scale) / 2f)
                        val pinY = (normY * canvasHeight) * scale + offsetY + (canvasHeight * (1f - scale) / 2f)

                        val isCaseSelected = focusedCase?.number == case.number || selectedCase?.number == case.number
                        val isLitigation = litigationSelectedIds.contains(case.number)
                        val isTop10 = case.isTop10

                        if (pinX in -30f..(canvasWidth + 30f) && pinY in -30f..(canvasHeight + 30f)) {
                            // Pulsing / Glow Halo for Top 10 or Selected Cases
                            if (isTop10 || isCaseSelected) {
                                drawCircle(
                                    color = if (isTop10) AlertRed.copy(alpha = 0.35f) else GoldAccent.copy(alpha = 0.45f),
                                    radius = (14f + (if (isCaseSelected) 6f else 0f)) * scale.coerceIn(0.9f, 1.5f),
                                    center = Offset(pinX, pinY)
                                )
                            }

                            // Base Marker Circle
                            val markerColor = when {
                                isTop10 -> AlertRed
                                isLitigation -> GoldAccent
                                case.amountNumericBillions >= 1.0 -> RiskHigh
                                else -> BlueAccent
                            }

                            drawCircle(
                                color = markerColor,
                                radius = (7f + (if (isCaseSelected) 3f else 0f)) * scale.coerceIn(0.9f, 1.4f),
                                center = Offset(pinX, pinY)
                            )

                            // Inner Core Dot
                            drawCircle(
                                color = if (isCaseSelected) Color.White else NavyDeep,
                                radius = (3.5f) * scale.coerceIn(0.9f, 1.4f),
                                center = Offset(pinX, pinY)
                            )
                        }
                    }
                }

                // Floating Zoom / Controls Overlay (Bottom Right)
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IconButton(
                        onClick = { scale = (scale * 1.3f).coerceAtMost(5.0f) },
                        modifier = Modifier
                            .size(32.dp)
                            .background(NavyCard, CircleShape)
                            .border(1.dp, NavyBorder, CircleShape)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Zoom In", tint = TextPrimaryDark, modifier = Modifier.size(16.dp))
                    }

                    IconButton(
                        onClick = { scale = (scale / 1.3f).coerceAtLeast(0.9f) },
                        modifier = Modifier
                            .size(32.dp)
                            .background(NavyCard, CircleShape)
                            .border(1.dp, NavyBorder, CircleShape)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Zoom Out", tint = TextPrimaryDark, modifier = Modifier.size(16.dp))
                    }

                    IconButton(
                        onClick = {
                            scale = 1.0f
                            offsetX = 0f
                            offsetY = 0f
                            onSelectDepartment("")
                        },
                        modifier = Modifier
                            .size(32.dp)
                            .background(NavyCard, CircleShape)
                            .border(1.dp, NavyBorder, CircleShape)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset Zoom", tint = GoldAccent, modifier = Modifier.size(16.dp))
                    }
                }

                // Department / National Legend (Top Left Overlay)
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    color = NavyCard.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(8.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(AlertRed, CircleShape))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("Top 10 / Alerta Crítica", fontSize = 9.sp, color = TextPrimaryDark)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(GoldAccent, CircleShape))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("Litigio Élite / >$1B", fontSize = 9.sp, color = TextPrimaryDark)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(BlueAccent, CircleShape))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("Hallazgos Regionales", fontSize = 9.sp, color = TextPrimaryDark)
                        }
                    }
                }
            }

            // Case Inspector Card (Below Canvas)
            val activeCase = focusedCase ?: cases.firstOrNull()
            if (activeCase != null) {
                val isLitigationSelected = litigationSelectedIds.contains(activeCase.number)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    colors = CardDefaults.cardColors(containerColor = NavyCard),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (activeCase.isTop10) AlertRed.copy(alpha = 0.7f) else GoldAccent.copy(alpha = 0.5f)
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        color = if (activeCase.isTop10) AlertRed else BlueAccent,
                                        shape = RoundedCornerShape(4.dp)
                                    ) {
                                        Text(
                                            text = if (activeCase.isTop10) "TOP 10 CRÍTICO" else activeCase.behaviorCode,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "📍 ${activeCase.department} • ${activeCase.locationName}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = GoldAccent
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Caso #${activeCase.number}: ${activeCase.title}",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextPrimaryDark,
                                    maxLines = 2
                                )
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = activeCase.amountFormatted,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (activeCase.isTop10) AlertRed else GoldAccent
                                )
                                Text(
                                    text = activeCase.entity,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondaryDark,
                                    maxLines = 1
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = activeCase.facts,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondaryDark,
                            maxLines = 2,
                            lineHeight = 15.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Action Buttons for the Selected Pin
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { onOpenCaseDetail(activeCase) },
                                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(1f).height(36.dp)
                            ) {
                                Icon(Icons.Default.OpenInNew, contentDescription = null, tint = NavyDeep, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Zoom Forense Completo", color = NavyDeep, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }

                            OutlinedButton(
                                onClick = { onToggleLitigation(activeCase.number) },
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isLitigationSelected) GoldAccent.copy(alpha = 0.2f) else NavySurface
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isLitigationSelected) GoldAccent else NavyBorder
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Icon(
                                    if (isLitigationSelected) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = null,
                                    tint = if (isLitigationSelected) GoldAccent else TextSecondaryDark,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    if (isLitigationSelected) "En Litigio" else "+ Litigio",
                                    color = if (isLitigationSelected) GoldAccent else TextPrimaryDark,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Geographic Reference Grid Lines
private fun DrawScope.drawGeographicGrid(
    width: Float,
    height: Float,
    scale: Float,
    offsetX: Float,
    offsetY: Float
) {
    val gridColor = NavyBorder.copy(alpha = 0.35f)
    val step = 40f * scale.coerceIn(0.8f, 2.0f)

    var x = (offsetX % step)
    while (x < width) {
        drawLine(
            color = gridColor,
            start = Offset(x, 0f),
            end = Offset(x, height),
            strokeWidth = 0.75f
        )
        x += step
    }

    var y = (offsetY % step)
    while (y < height) {
        drawLine(
            color = gridColor,
            start = Offset(0f, y),
            end = Offset(width, y),
            strokeWidth = 0.75f
        )
        y += step
    }
}

// Draw accurate geographic regional boundaries and polygons for Colombia
private fun DrawScope.drawColombiaRegions(
    canvasWidth: Float,
    canvasHeight: Float,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    heatmapMode: MapHeatmapMode,
    departmentStats: Map<String, Pair<Int, Double>>,
    maxDeptAmount: Double,
    selectedDepartment: String?
) {
    // Transform coordinates helper
    fun tx(normX: Float): Float = (normX * canvasWidth) * scale + offsetX + (canvasWidth * (1f - scale) / 2f)
    fun ty(normY: Float): Float = (normY * canvasHeight) * scale + offsetY + (canvasHeight * (1f - scale) / 2f)

    // Colombia Continental Outline Polygon
    val mainlandPath = Path().apply {
        // Punta Gallinas (La Guajira - North extreme)
        moveTo(tx(0.50f), ty(0.06f))
        // Caribe Coastline
        lineTo(tx(0.42f), ty(0.08f)) // Santa Marta / Magdalena
        lineTo(tx(0.35f), ty(0.09f)) // Barranquilla / Atlántico
        lineTo(tx(0.32f), ty(0.14f)) // Cartagena / Bolívar
        lineTo(tx(0.24f), ty(0.20f)) // Golfo de Morrosquillo / Sucre
        lineTo(tx(0.21f), ty(0.24f)) // Golfo de Urabá / Antioquia
        // Pacific Coastline
        lineTo(tx(0.18f), ty(0.35f)) // Chocó Norte
        lineTo(tx(0.16f), ty(0.50f)) // Buenaventura / Valle
        lineTo(tx(0.14f), ty(0.62f)) // Guapi / Cauca
        lineTo(tx(0.10f), ty(0.70f)) // Tumaco / Nariño
        // Southern Border with Ecuador & Peru
        lineTo(tx(0.15f), ty(0.75f)) // Ipiales / Nariño
        lineTo(tx(0.22f), ty(0.76f)) // Putumayo
        lineTo(tx(0.35f), ty(0.80f)) // Caquetá / Putumayo
        lineTo(tx(0.55f), ty(0.92f)) // Trapecio Amazónico / Leticia (South extreme)
        // Eastern Border with Brazil
        lineTo(tx(0.68f), ty(0.80f)) // Amazonas / Vaupés
        lineTo(tx(0.78f), ty(0.68f)) // Mitú / Vaupés
        lineTo(tx(0.86f), ty(0.58f)) // Inírida / Guainía
        // Eastern Border with Venezuela
        lineTo(tx(0.78f), ty(0.46f)) // Vichada / Puerto Carreño
        lineTo(tx(0.68f), ty(0.32f)) // Arauca / Saravena
        lineTo(tx(0.58f), ty(0.28f)) // Cúcuta / Norte de Santander
        lineTo(tx(0.52f), ty(0.18f)) // Cesar / Serranía del Perijá
        lineTo(tx(0.55f), ty(0.10f)) // La Guajira Oriental (Maicao)
        close()
    }

    // Fill Continental Base
    drawPath(
        path = mainlandPath,
        color = NavyPrimary
    )

    // Draw Department Regions & Choropleth Heatmap Shapes
    SafleGeoData.departments.forEach { dept ->
        if (dept.name != "Nacional" && dept.name != "San Andrés y Providencia") {
            val stats = departmentStats[dept.name]
            val count = stats?.first ?: 0
            val amount = stats?.second ?: 0.0

            val isSelected = selectedDepartment.equals(dept.name, ignoreCase = true)

            val regionColor = when (heatmapMode) {
                MapHeatmapMode.DETRIMENT_AMOUNT -> {
                    if (amount > 0.0) {
                        val fraction = (amount / maxDeptAmount).toFloat().coerceIn(0.15f, 0.9f)
                        if (amount > 1.0) AlertRed.copy(alpha = fraction * 0.75f)
                        else GoldAccent.copy(alpha = fraction * 0.65f)
                    } else {
                        NavyPrimary
                    }
                }
                MapHeatmapMode.CASE_COUNT -> {
                    if (count > 0) {
                        val fraction = (count / 8f).coerceIn(0.2f, 0.85f)
                        BlueAccent.copy(alpha = fraction)
                    } else {
                        NavyPrimary
                    }
                }
                MapHeatmapMode.PLAIN_INSTITUTIONAL -> {
                    if (isSelected) GoldAccent.copy(alpha = 0.35f) else NavyPrimary
                }
            }

            // Department bounding bubble
            val cx = tx(dept.mapNormX)
            val cy = ty(dept.mapNormY)
            val radius = (18f + (if (count > 0) 6f else 0f)) * scale.coerceIn(0.85f, 1.4f)

            if (count > 0 || isSelected) {
                drawCircle(
                    color = if (isSelected) GoldAccent.copy(alpha = 0.45f) else regionColor,
                    radius = radius,
                    center = Offset(cx, cy)
                )
            }
        }
    }

    // Mainland Stroke Border
    drawPath(
        path = mainlandPath,
        color = GoldAccent.copy(alpha = 0.6f),
        style = Stroke(width = 2.0f * scale.coerceIn(0.8f, 1.3f))
    )

    // Insular Region (San Andrés y Providencia Box)
    val insularX = tx(0.12f)
    val insularY = ty(0.06f)
    drawRoundRect(
        color = NavyCard,
        topLeft = Offset(insularX - 16f, insularY - 14f),
        size = Size(32f, 28f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    drawRoundRect(
        color = BlueAccent,
        topLeft = Offset(insularX - 16f, insularY - 14f),
        size = Size(32f, 28f),
        cornerRadius = CornerRadius(4f, 4f),
        style = Stroke(width = 1f)
    )
    drawCircle(
        color = GoldAccent,
        radius = 3.5f,
        center = Offset(insularX, insularY)
    )
}
