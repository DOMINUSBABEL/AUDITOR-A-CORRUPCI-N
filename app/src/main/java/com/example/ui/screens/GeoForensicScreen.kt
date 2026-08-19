package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SafleRepository
import com.example.model.ForensicCase
import com.example.ui.components.InteractiveColombiaMap
import com.example.ui.components.NativeColombiaGeoMap
import com.example.ui.components.OpenStreetMapColombiaView
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark

@Composable
fun GeoForensicScreen(
    searchQuery: String,
    selectedSector: String,
    selectedBehavior: String,
    selectedDepartment: String?,
    selectedCase: ForensicCase?,
    litigationSelectedIds: Set<Int>,
    onSearchChange: (String) -> Unit,
    onSectorChange: (String) -> Unit,
    onBehaviorChange: (String) -> Unit,
    onDepartmentChange: (String?) -> Unit,
    onSelectCase: (ForensicCase) -> Unit,
    onOpenCaseDetail: (ForensicCase) -> Unit,
    onToggleLitigation: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredCases = SafleRepository.searchCases(
        query = searchQuery,
        sectorFilter = selectedSector,
        behaviorFilter = selectedBehavior,
        departmentFilter = selectedDepartment
    )

    val departmentBreakdown = remember(filteredCases) {
        filteredCases.groupBy { it.department }
            .mapValues { (_, cases) ->
                Pair(cases.size, cases.sumOf { it.amountNumericBillions })
            }
            .toList()
            .sortedByDescending { it.second.second }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("geo_forensic_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))

            // Header Banner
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
                            Icon(Icons.Default.Explore, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(24.dp))
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "GEORREFERENCIACIÓN FORENSE NACIONAL",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                            Text(
                                text = "Distribución territorial del detrimento fiscal",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Visualice la concentración geográfica de los 59 casos del empalme. Filtre por sector institucional, entidad ejecutora o patrón de conducta para analizar el impacto regional.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        item {
            // Search Input Field
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_search_geo"),
                placeholder = { Text("Buscar por entidad, municipio o departamento...", color = TextMutedDark, fontSize = 13.sp) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GoldAccent) },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Limpiar", tint = TextSecondaryDark)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = NavyCard,
                    unfocusedContainerColor = NavyCard,
                    focusedBorderColor = GoldAccent,
                    unfocusedBorderColor = NavyBorder,
                    focusedTextColor = TextPrimaryDark,
                    unfocusedTextColor = TextPrimaryDark
                )
            )
        }

        item {
            // Sector Filter Chips
            val sectorList = listOf("Todos") + SafleRepository.uniqueSectors
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                sectorList.forEach { sector ->
                    val isSelected = selectedSector == sector
                    FilterChip(
                        selected = isSelected,
                        onClick = { onSectorChange(sector) },
                        label = { Text(sector, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyCard,
                            selectedContainerColor = NavySurface,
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
            // Behavior Filter Chips
            val behaviorList = listOf("Todos", "C1", "C2", "C3", "C4", "C5", "C6", "C7", "C8", "C9")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                behaviorList.forEach { code ->
                    val isSelected = selectedBehavior == code
                    FilterChip(
                        selected = isSelected,
                        onClick = { onBehaviorChange(code) },
                        label = { Text(code, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyCard,
                            selectedContainerColor = GoldAccent.copy(alpha = 0.2f),
                            labelColor = TextMutedDark,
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
            // Map Mode Selector (Native Vectorial vs OSM Web)
            var mapEngineMode by remember { mutableStateOf("NATIVE") } // "NATIVE" or "OSM"

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(NavyCard)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterChip(
                        selected = mapEngineMode == "NATIVE",
                        onClick = { mapEngineMode = "NATIVE" },
                        label = { Text("🇨🇴 Mapa Nativo Vectorial", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyDeep,
                            selectedContainerColor = GoldAccent,
                            labelColor = TextMutedDark,
                            selectedLabelColor = NavyDeep
                        ),
                        modifier = Modifier.height(28.dp)
                    )

                    FilterChip(
                        selected = mapEngineMode == "OSM",
                        onClick = { mapEngineMode = "OSM" },
                        label = { Text("🌐 OpenStreetMap Web", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = NavyDeep,
                            selectedContainerColor = BlueAccent,
                            labelColor = TextMutedDark,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.height(28.dp)
                    )
                }

                Text(
                    text = "${filteredCases.size} Casos",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = GoldAccent
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (mapEngineMode == "NATIVE") {
                NativeColombiaGeoMap(
                    cases = filteredCases,
                    selectedCase = selectedCase,
                    selectedDepartment = selectedDepartment,
                    litigationSelectedIds = litigationSelectedIds,
                    onSelectCase = onSelectCase,
                    onSelectDepartment = { dept -> onDepartmentChange(dept.ifBlank { null }) },
                    onOpenCaseDetail = onOpenCaseDetail,
                    onToggleLitigation = onToggleLitigation
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(380.dp)
                ) {
                    OpenStreetMapColombiaView(
                        cases = filteredCases,
                        selectedCase = selectedCase,
                        onSelectCase = { case ->
                            onSelectCase(case)
                            onOpenCaseDetail(case)
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        item {
            // Departmental Ranking / Breakdown
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "CONCENTRACIÓN DE RIESGO POR DEPARTAMENTO",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = GoldAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    departmentBreakdown.take(8).forEach { (deptName, stats) ->
                        val count = stats.first
                        val amount = stats.second
                        val isDeptSelected = selectedDepartment == deptName

                        Surface(
                            onClick = { onDepartmentChange(if (isDeptSelected) null else deptName) },
                            shape = RoundedCornerShape(8.dp),
                            color = if (isDeptSelected) NavySurface else NavyDeep,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isDeptSelected) GoldAccent else NavyBorder
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = if (isDeptSelected) GoldAccent else TextMutedDark, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = deptName,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = if (isDeptSelected) GoldAccent else TextPrimaryDark
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "($count ${if (count == 1) "caso" else "casos"})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextMutedDark
                                    )
                                }

                                Text(
                                    text = "$${String.format("%.2f", amount).replace('.', ',')} B",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color(0xFFFFD54F)
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            // Results Count Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Casos en la selección (${filteredCases.size})",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextSecondaryDark
                )

                if (selectedSector != "Todos" || selectedBehavior != "Todos" || selectedDepartment != null || searchQuery.isNotBlank()) {
                    Text(
                        text = "Restablecer filtros",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = BlueAccent,
                        modifier = Modifier
                            .clickable {
                                onSearchChange("")
                                onSectorChange("Todos")
                                onBehaviorChange("Todos")
                                onDepartmentChange(null)
                            }
                            .padding(4.dp)
                    )
                }
            }
        }

        items(filteredCases, key = { it.id }) { case ->
            GeoCaseRowItem(
                case = case,
                isInLitigation = litigationSelectedIds.contains(case.id),
                onClick = {
                    onSelectCase(case)
                    onOpenCaseDetail(case)
                },
                onToggleLitigation = { onToggleLitigation(case.id) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun GeoCaseRowItem(
    case: ForensicCase,
    isInLitigation: Boolean,
    onClick: () -> Unit,
    onToggleLitigation: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("geo_case_item_${case.number}"),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isInLitigation) GoldAccent.copy(alpha = 0.8f) else NavyBorder
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(GoldAccent.copy(alpha = 0.2f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "CASO #${case.number}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = GoldAccent,
                            fontSize = 11.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = "• ${case.department} • ${case.locationName}",
                        style = MaterialTheme.typography.labelSmall,
                        color = BlueLight,
                        maxLines = 1
                    )
                }

                IconButton(
                    onClick = onToggleLitigation,
                    modifier = Modifier.size(26.dp)
                ) {
                    Icon(
                        imageVector = if (isInLitigation) Icons.Default.Check else Icons.Default.Add,
                        contentDescription = "Litigar",
                        tint = if (isInLitigation) GoldAccent else TextSecondaryDark,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = case.title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = TextPrimaryDark,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${case.behaviorCode} • ${case.entity}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMutedDark,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = case.amountFormatted,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFFFFD54F)
                )
            }
        }
    }
}
