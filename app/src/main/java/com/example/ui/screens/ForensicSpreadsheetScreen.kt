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
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Tune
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SafleRepository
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
import com.example.ui.theme.RiskHigh
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import java.text.DecimalFormat

enum class SpreadsheetSortColumn {
    NUMBER,
    TITLE,
    AMOUNT,
    SECTOR,
    ENTITY,
    DEPARTMENT,
    BEHAVIOR
}

enum class SortDirection {
    ASCENDING,
    DESCENDING
}

@Composable
fun ForensicSpreadsheetScreen(
    onSelectCase: (ForensicCase) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var selectedSector by remember { mutableStateOf("Todos") }
    var selectedBehavior by remember { mutableStateOf("Todos") }
    var amountThresholdFilter by remember { mutableStateOf(0.0) } // 0.0, 0.1, 0.5, 1.0, 5.0
    var sortColumn by remember { mutableStateOf(SpreadsheetSortColumn.AMOUNT) }
    var sortDirection by remember { mutableStateOf(SortDirection.DESCENDING) }
    var showPivotModal by remember { mutableStateOf(false) }

    // Filtered and Sorted Case List
    val filteredCases = remember(searchQuery, selectedSector, selectedBehavior, amountThresholdFilter, sortColumn, sortDirection) {
        var list = SafleRepository.allCases.filter { case ->
            val matchesQuery = searchQuery.isBlank() ||
                    case.title.contains(searchQuery, ignoreCase = true) ||
                    case.entity.contains(searchQuery, ignoreCase = true) ||
                    case.sector.contains(searchQuery, ignoreCase = true) ||
                    case.department.contains(searchQuery, ignoreCase = true) ||
                    case.facts.contains(searchQuery, ignoreCase = true) ||
                    case.legalClassification.contains(searchQuery, ignoreCase = true)

            val matchesSector = selectedSector == "Todos" || case.sector.equals(selectedSector, ignoreCase = true)
            val matchesBehavior = selectedBehavior == "Todos" || case.behaviorCode.equals(selectedBehavior, ignoreCase = true)
            val matchesAmount = case.amountNumericBillions >= amountThresholdFilter

            matchesQuery && matchesSector && matchesBehavior && matchesAmount
        }

        list = when (sortColumn) {
            SpreadsheetSortColumn.NUMBER -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.number } else list.sortedByDescending { it.number }
            SpreadsheetSortColumn.TITLE -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.title } else list.sortedByDescending { it.title }
            SpreadsheetSortColumn.AMOUNT -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.amountNumericBillions } else list.sortedByDescending { it.amountNumericBillions }
            SpreadsheetSortColumn.SECTOR -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.sector } else list.sortedByDescending { it.sector }
            SpreadsheetSortColumn.ENTITY -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.entity } else list.sortedByDescending { it.entity }
            SpreadsheetSortColumn.DEPARTMENT -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.department } else list.sortedByDescending { it.department }
            SpreadsheetSortColumn.BEHAVIOR -> if (sortDirection == SortDirection.ASCENDING) list.sortedBy { it.behaviorCode } else list.sortedByDescending { it.behaviorCode }
        }

        list
    }

    // Formulas and Statistical Metrics Calculations
    val count = filteredCases.size
    val sumAmount = filteredCases.sumOf { it.amountNumericBillions }
    val avgAmount = if (count > 0) sumAmount / count else 0.0
    val maxAmount = filteredCases.maxOfOrNull { it.amountNumericBillions } ?: 0.0
    val minAmount = filteredCases.minOfOrNull { it.amountNumericBillions } ?: 0.0

    // Herfindahl-Hirschman Index (HHI) for Entity Risk Concentration
    val hhi = remember(filteredCases, sumAmount) {
        if (sumAmount > 0) {
            val entityShares = filteredCases.groupBy { it.entity }
                .mapValues { (_, cases) -> (cases.sumOf { it.amountNumericBillions } / sumAmount) * 100.0 }
            entityShares.values.sumOf { it * it }.toInt()
        } else 0
    }

    val df = remember { DecimalFormat("#,##0.00") }

    fun copyToClipboard(content: String, label: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, content)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "✅ $label copiado al portapapeles", Toast.LENGTH_SHORT).show()
    }

    fun exportAsCsv(): String {
        val sb = StringBuilder()
        sb.append("ID,Caso,Cuantia_Billones,Entidad,Sector,Departamento,Municipio,Patron_Conducta,Top10,Estado_Control,Clasificacion_Juridica\n")
        filteredCases.forEach { c ->
            sb.append("${c.number},\"${c.title.replace("\"", "\"\"")}\",${c.amountNumericBillions},\"${c.entity}\",\"${c.sector}\",\"${c.department}\",\"${c.locationName}\",\"${c.behaviorCode}\",${c.isTop10},\"${c.controlStatus}\",\"${c.legalClassification.replace("\"", "\"\"")}\"\n")
        }
        return sb.toString()
    }

    fun exportAsTsv(): String {
        val sb = StringBuilder()
        sb.append("ID\tCaso\tCuantia_Billones\tEntidad\tSector\tDepartamento\tPatron\tTop10\tEstado_Control\n")
        filteredCases.forEach { c ->
            sb.append("${c.number}\t${c.title}\t${c.amountNumericBillions}\t${c.entity}\t${c.sector}\t${c.department}\t${c.behaviorCode}\t${c.isTop10}\t${c.controlStatus}\n")
        }
        return sb.toString()
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 14.dp)
            .testTag("forensic_spreadsheet_screen"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(6.dp))

            // Header Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(GoldAccent.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.TableChart, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(22.dp))
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "OFIMÁTICA FORENSE & TABLA ANALÍTICA",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = GoldAccent
                                )
                                Text(
                                    text = "Entorno matricial tipo hoja de cálculo con fórmulas en vivo",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondaryDark
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Realice análisis cuantitativos multicriterio, ordenamiento vectorial, cálculos agregados en tiempo real y exportación de matrices periciales hacia Excel, R y herramientas jurídicas.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondaryDark,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        item {
            // Live Excel-Style Formulas Bar
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Functions, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "BARRA DE FÓRMULAS & ESTADÍSTICA FORENSE",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = GoldAccent
                            )
                        }

                        Text(
                            text = "n = $count registros",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = BlueLight
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatFormulaChip(title = "SUMA TOTAL", value = "$${df.format(sumAmount)}B", color = GoldAccent)
                        StatFormulaChip(title = "PROMEDIO (x̄)", value = "$${df.format(avgAmount)}B", color = BlueAccent)
                        StatFormulaChip(title = "MÁXIMO (max)", value = "$${df.format(maxAmount)}B", color = AlertRed)
                        StatFormulaChip(title = "MÍNIMO (min)", value = "$${df.format(minAmount)}B", color = BlueLight)
                        StatFormulaChip(title = "CONCENTRACIÓN HHI", value = "$hhi pts", color = if (hhi > 2500) AlertRed else GoldAccent)
                    }
                }
            }
        }

        item {
            // Search Input & Threshold Chips
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth().testTag("spreadsheet_search_input"),
                    placeholder = { Text("Buscar en celdas (hechos, entidad, sector, delito)...", color = TextMutedDark, fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp)) },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Limpiar", tint = TextSecondaryDark, modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = NavyCard,
                        unfocusedContainerColor = NavyCard,
                        focusedBorderColor = GoldAccent,
                        unfocusedBorderColor = NavyBorder,
                        focusedTextColor = TextPrimaryDark,
                        unfocusedTextColor = TextPrimaryDark
                    )
                )

                // Quick Amount Threshold Filter Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val thresholds = listOf(
                        0.0 to "Todos ($count)",
                        0.1 to "≥ $100 Millones",
                        0.5 to "≥ $500 Millones",
                        1.0 to "≥ $1,0 Billón",
                        5.0 to "≥ $5,0 Billones (Mega-Casos)"
                    )

                    thresholds.forEach { (threshold, label) ->
                        val isSelected = amountThresholdFilter == threshold
                        FilterChip(
                            selected = isSelected,
                            onClick = { amountThresholdFilter = threshold },
                            label = { Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = NavyCard,
                                selectedContainerColor = if (threshold >= 1.0) AlertRed.copy(alpha = 0.25f) else GoldAccent.copy(alpha = 0.25f),
                                labelColor = TextSecondaryDark,
                                selectedLabelColor = if (threshold >= 1.0) AlertRed else GoldAccent
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = NavyBorder,
                                selectedBorderColor = if (threshold >= 1.0) AlertRed else GoldAccent
                            )
                        )
                    }
                }
            }
        }

        item {
            // Export Toolbar (CSV & TSV)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { copyToClipboard(exportAsCsv(), "CSV para Excel") },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(36.dp)
                ) {
                    Icon(Icons.Default.ContentCopy, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Copiar CSV (Excel)", color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { copyToClipboard(exportAsTsv(), "TSV para Google Sheets") },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BlueAccent),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(36.dp)
                ) {
                    Icon(Icons.Default.ContentCopy, contentDescription = null, tint = BlueAccent, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Copiar TSV (Sheets)", color = BlueAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            // Spreadsheet Table Container (Horizontal & Vertical Scroll)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavySurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                ) {
                    // Table Header Row
                    Row(
                        modifier = Modifier
                            .background(NavyPrimary)
                            .padding(vertical = 10.dp, horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HeaderCell(
                            title = "# ID",
                            width = 54.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.NUMBER,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.NUMBER) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.NUMBER
                                    sortDirection = SortDirection.ASCENDING
                                }
                            }
                        )

                        HeaderCell(
                            title = "CUANTÍA (\$B)",
                            width = 110.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.AMOUNT,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.AMOUNT) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.AMOUNT
                                    sortDirection = SortDirection.DESCENDING
                                }
                            }
                        )

                        HeaderCell(
                            title = "PATRÓN",
                            width = 75.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.BEHAVIOR,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.BEHAVIOR) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.BEHAVIOR
                                    sortDirection = SortDirection.ASCENDING
                                }
                            }
                        )

                        HeaderCell(
                            title = "CASO / DESCRIPCIÓN FORENSE",
                            width = 250.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.TITLE,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.TITLE) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.TITLE
                                    sortDirection = SortDirection.ASCENDING
                                }
                            }
                        )

                        HeaderCell(
                            title = "ENTIDAD",
                            width = 150.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.ENTITY,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.ENTITY) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.ENTITY
                                    sortDirection = SortDirection.ASCENDING
                                }
                            }
                        )

                        HeaderCell(
                            title = "SECTOR",
                            width = 130.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.SECTOR,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.SECTOR) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.SECTOR
                                    sortDirection = SortDirection.ASCENDING
                                }
                            }
                        )

                        HeaderCell(
                            title = "DEPTO",
                            width = 100.dp,
                            isSorted = sortColumn == SpreadsheetSortColumn.DEPARTMENT,
                            direction = sortDirection,
                            onClick = {
                                if (sortColumn == SpreadsheetSortColumn.DEPARTMENT) {
                                    sortDirection = if (sortDirection == SortDirection.ASCENDING) SortDirection.DESCENDING else SortDirection.ASCENDING
                                } else {
                                    sortColumn = SpreadsheetSortColumn.DEPARTMENT
                                    sortDirection = SortDirection.ASCENDING
                                }
                            }
                        )

                        Text(
                            text = "ACCIÓN",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TextSecondaryDark,
                            modifier = Modifier.width(60.dp).padding(horizontal = 4.dp)
                        )
                    }

                    HorizontalDivider(color = NavyBorder)

                    // Table Body Data Rows
                    filteredCases.forEachIndexed { index, item ->
                        val isEven = index % 2 == 0
                        val rowBg = if (isEven) NavyCard else NavySurface

                        Row(
                            modifier = Modifier
                                .background(rowBg)
                                .clickable { onSelectCase(item) }
                                .padding(vertical = 8.dp, horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // ID
                            Text(
                                text = "#${item.number}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace),
                                color = if (item.isTop10) AlertRed else GoldAccent,
                                modifier = Modifier.width(54.dp)
                            )

                            // Amount
                            Text(
                                text = item.amountFormatted,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = if (item.amountNumericBillions >= 1.0) AlertRed else GoldAccent,
                                modifier = Modifier.width(110.dp)
                            )

                            // Behavior Code
                            Surface(
                                color = NavyDeep,
                                shape = RoundedCornerShape(4.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
                                modifier = Modifier.width(65.dp)
                            ) {
                                Text(
                                    text = item.behaviorCode,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BlueLight,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))

                            // Title
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimaryDark,
                                maxLines = 1,
                                modifier = Modifier.width(250.dp)
                            )

                            // Entity
                            Text(
                                text = item.entity,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondaryDark,
                                maxLines = 1,
                                modifier = Modifier.width(150.dp)
                            )

                            // Sector
                            Text(
                                text = item.sector,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondaryDark,
                                maxLines = 1,
                                modifier = Modifier.width(130.dp)
                            )

                            // Department
                            Text(
                                text = item.department,
                                style = MaterialTheme.typography.bodySmall,
                                color = GoldAccent,
                                maxLines = 1,
                                modifier = Modifier.width(100.dp)
                            )

                            // Action Icon
                            IconButton(
                                onClick = { onSelectCase(item) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(Icons.Default.OpenInNew, contentDescription = "Ver Zoom", tint = GoldAccent, modifier = Modifier.size(16.dp))
                            }
                        }

                        HorizontalDivider(color = NavyBorder.copy(alpha = 0.5f))
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun HeaderCell(
    title: String,
    width: androidx.compose.ui.unit.Dp,
    isSorted: Boolean,
    direction: SortDirection,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .width(width)
            .clickable { onClick() }
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = if (isSorted) GoldAccent else TextSecondaryDark,
            maxLines = 1
        )
        if (isSorted) {
            Spacer(modifier = Modifier.width(2.dp))
            Icon(
                if (direction == SortDirection.ASCENDING) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward,
                contentDescription = null,
                tint = GoldAccent,
                modifier = Modifier.size(12.dp)
            )
        }
    }
}

@Composable
private fun StatFormulaChip(
    title: String,
    value: String,
    color: Color
) {
    Surface(
        color = NavyDeep,
        shape = RoundedCornerShape(8.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
            Text(title, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark)
            Text(value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = color)
        }
    }
}
