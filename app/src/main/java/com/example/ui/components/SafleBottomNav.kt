package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FolderShared
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Badge
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import com.example.viewmodel.SafleTab

@Composable
fun SafleBottomNav(
    currentTab: SafleTab,
    onTabSelected: (SafleTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = NavyDeep,
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .testTag("safle_bottom_nav"),
        tonalElevation = 8.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
    ) {
        val scrollState = rememberScrollState()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SafleTabItem(
                title = "Tablero",
                badgeText = "KPI",
                icon = Icons.Default.Assessment,
                isSelected = currentTab == SafleTab.DASHBOARD,
                onClick = { onTabSelected(SafleTab.DASHBOARD) }
            )

            SafleTabItem(
                title = "Mapa Forense",
                badgeText = "Geo",
                icon = Icons.Default.Explore,
                isSelected = currentTab == SafleTab.GEO_MAP,
                onClick = { onTabSelected(SafleTab.GEO_MAP) }
            )

            SafleTabItem(
                title = "Ofimática",
                badgeText = "Excel",
                icon = Icons.Default.TableChart,
                isSelected = currentTab == SafleTab.SPREADSHEET,
                onClick = { onTabSelected(SafleTab.SPREADSHEET) }
            )

            SafleTabItem(
                title = "Economía",
                badgeText = "Econ",
                icon = Icons.Default.MonetizationOn,
                isSelected = currentTab == SafleTab.ECONOMIC_ANALYSIS,
                onClick = { onTabSelected(SafleTab.ECONOMIC_ANALYSIS) }
            )

            SafleTabItem(
                title = "Rutas",
                badgeText = "Accountability",
                icon = Icons.Default.Balance,
                isSelected = currentTab == SafleTab.LEGAL_ACCOUNTABILITY,
                onClick = { onTabSelected(SafleTab.LEGAL_ACCOUNTABILITY) }
            )

            SafleTabItem(
                title = "9 Patrones",
                badgeText = "C1-C9",
                icon = Icons.Default.WarningAmber,
                isSelected = currentTab == SafleTab.BEHAVIORS,
                onClick = { onTabSelected(SafleTab.BEHAVIORS) }
            )

            SafleTabItem(
                title = "59 Casos",
                badgeText = "Cap. II",
                icon = Icons.Default.FolderShared,
                isSelected = currentTab == SafleTab.FORENSIC_CASES,
                onClick = { onTabSelected(SafleTab.FORENSIC_CASES) }
            )

            SafleTabItem(
                title = "Litigio Élite",
                badgeText = "23 Élite",
                icon = Icons.Default.Gavel,
                isSelected = currentTab == SafleTab.ELITE_LITIGATION,
                onClick = { onTabSelected(SafleTab.ELITE_LITIGATION) }
            )

            SafleTabItem(
                title = "Ministerios",
                badgeText = "20",
                icon = Icons.Default.AccountBalance,
                isSelected = currentTab == SafleTab.MINISTERIAL,
                onClick = { onTabSelected(SafleTab.MINISTERIAL) }
            )

            SafleTabItem(
                title = "Minutas",
                badgeText = "Workbench",
                icon = Icons.Default.EditNote,
                isSelected = currentTab == SafleTab.WORKBENCH,
                onClick = { onTabSelected(SafleTab.WORKBENCH) }
            )

            SafleTabItem(
                title = "Metodología",
                badgeText = "Info",
                icon = Icons.Default.Info,
                isSelected = currentTab == SafleTab.METHODOLOGY,
                onClick = { onTabSelected(SafleTab.METHODOLOGY) }
            )
        }
    }
}

@Composable
private fun SafleTabItem(
    title: String,
    badgeText: String?,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg = if (isSelected) NavySurface else androidx.compose.ui.graphics.Color.Transparent
    val contentColor = if (isSelected) GoldAccent else TextSecondaryDark
    val borderStroke = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f)) else null

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = bg,
        border = borderStroke,
        modifier = Modifier
            .testTag("nav_tab_${title.lowercase().replace(" ", "_")}")
            .padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = contentColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    ),
                    color = if (isSelected) TextPrimaryDark else TextSecondaryDark,
                    fontSize = 12.sp
                )
                if (badgeText != null) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                        color = if (isSelected) GoldAccent else TextMutedDark
                    )
                }
            }
        }
    }
}
