package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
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
import com.example.ui.theme.BlueAccent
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
fun ForensicCasesScreen(
    searchQuery: String,
    selectedSector: String,
    selectedBehavior: String,
    litigationSelectedIds: Set<Int>,
    onSearchChange: (String) -> Unit,
    onSectorChange: (String) -> Unit,
    onBehaviorChange: (String) -> Unit,
    onSelectCase: (ForensicCase) -> Unit,
    onToggleLitigation: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredCases = SafleRepository.searchCases(
        query = searchQuery,
        sectorFilter = selectedSector,
        behaviorFilter = selectedBehavior
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDeep)
            .padding(horizontal = 16.dp)
            .testTag("forensic_cases_screen")
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("input_search_cases"),
            placeholder = { Text("Buscar por entidad, sector, hechos o cuantía...", color = TextMutedDark, fontSize = 13.sp) },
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

        Spacer(modifier = Modifier.height(10.dp))

        // Sector Filter Chips
        val sectorList = listOf("Todos") + SafleRepository.uniqueSectors
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            sectorList.take(12).forEach { sector ->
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

        // Behavior Filter Chips
        val behaviorList = listOf("Todos", "C1", "C2", "C3", "C4", "C5", "C6", "C7", "C8", "C9")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 4.dp),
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

        // Results Count Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${filteredCases.size} casos encontrados",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = TextSecondaryDark
            )

            if (selectedSector != "Todos" || selectedBehavior != "Todos" || searchQuery.isNotBlank()) {
                Text(
                    text = "Restablecer filtros",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = BlueAccent,
                    modifier = Modifier
                        .clickable {
                            onSearchChange("")
                            onSectorChange("Todos")
                            onBehaviorChange("Todos")
                        }
                        .padding(4.dp)
                )
            }
        }

        // Case Cards List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filteredCases, key = { it.id }) { case ->
                ForensicCaseItemRow(
                    case = case,
                    isInLitigation = litigationSelectedIds.contains(case.id),
                    onCaseClick = { onSelectCase(case) },
                    onToggleLitigation = { onToggleLitigation(case.id) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun ForensicCaseItemRow(
    case: ForensicCase,
    isInLitigation: Boolean,
    onCaseClick: () -> Unit,
    onToggleLitigation: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onCaseClick)
            .testTag("forensic_case_item_${case.number}"),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isInLitigation) GoldAccent.copy(alpha = 0.8f) else NavyBorder
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Meta Row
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
                        text = "• ${case.behaviorCode} • ${case.sector}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMutedDark
                    )
                }

                IconButton(
                    onClick = onToggleLitigation,
                    modifier = Modifier
                        .size(28.dp)
                        .testTag("btn_litigation_toggle_${case.number}")
                ) {
                    Icon(
                        imageVector = if (isInLitigation) Icons.Default.Check else Icons.Default.Add,
                        contentDescription = "Litigar",
                        tint = if (isInLitigation) GoldAccent else TextSecondaryDark,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Title
            Text(
                text = case.title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = TextPrimaryDark,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Facts Preview
            Text(
                text = case.facts,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondaryDark,
                maxLines = 2,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Bottom Figures & Entity
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = case.entity,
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
