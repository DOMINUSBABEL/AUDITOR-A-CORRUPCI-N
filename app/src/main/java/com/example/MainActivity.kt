package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.ui.components.CaseDetailDialog
import com.example.ui.components.EliteDetailDialog
import com.example.ui.components.MinisterDetailDialog
import com.example.ui.components.SafleBottomNav
import com.example.ui.components.SafleTopBar
import com.example.ui.screens.BehaviorsMatrixScreen
import com.example.ui.screens.EconomicAnalysisScreen
import com.example.ui.screens.EliteLitigationScreen
import com.example.ui.screens.ExecutiveDashboardScreen
import com.example.ui.screens.ForensicCasesScreen
import com.example.ui.screens.ForensicSpreadsheetScreen
import com.example.ui.screens.GeoForensicScreen
import com.example.ui.screens.LegalAccountabilityScreen
import com.example.ui.screens.LitigationWorkbenchScreen
import com.example.ui.screens.MethodologyScreen
import com.example.ui.screens.MinisterialMonitorScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NavyDeep
import com.example.viewmodel.SafleTab
import com.example.viewmodel.SafleViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: SafleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                SafleMainApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun SafleMainApp(viewModel: SafleViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.userNotice) {
        uiState.userNotice?.let { msg ->
            snackbarHostState.showSnackbar(
                message = msg,
                duration = SnackbarDuration.Short
            )
            viewModel.clearUserNotice()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = NavyDeep,
        topBar = {
            SafleTopBar(
                title = "SAFLE-2026",
                subtitle = when (uiState.currentTab) {
                    SafleTab.DASHBOARD -> "Tablero Ejecutivo • $164,8 Billones"
                    SafleTab.GEO_MAP -> "Mapa Forense • Georreferenciación Nacional"
                    SafleTab.SPREADSHEET -> "Ofimática Forense • Hoja de Cálculo & Fórmulas en Vivo"
                    SafleTab.ECONOMIC_ANALYSIS -> "Análisis Económico • Desglose Macroeconómico & Costos"
                    SafleTab.LEGAL_ACCOUNTABILITY -> "Estrategia Jurídica & 6 Rutas de Accountability"
                    SafleTab.BEHAVIORS -> "Matriz de 9 Comportamientos Críticos"
                    SafleTab.FORENSIC_CASES -> "Explorador Forense de 59 Casos"
                    SafleTab.ELITE_LITIGATION -> "Equipo Élite • 23 Casos Judicializados"
                    SafleTab.MINISTERIAL -> "Monitor de 20 Carteras Ministeriales"
                    SafleTab.WORKBENCH -> "Constructor de Minutas & Litigio"
                    SafleTab.METHODOLOGY -> "1.256 Voluntarios & Metodología"
                },
                isSyncing = uiState.isSyncing,
                onStatusClick = { viewModel.triggerDataSync() }
            )
        },
        bottomBar = {
            SafleBottomNav(
                currentTab = uiState.currentTab,
                onTabSelected = { viewModel.setTab(it) }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState.currentTab) {
                SafleTab.DASHBOARD -> {
                    ExecutiveDashboardScreen(
                        syncLog = uiState.syncLog,
                        isSyncing = uiState.isSyncing,
                        onTriggerSync = { viewModel.triggerDataSync() },
                        onSelectCase = { viewModel.openCaseDetail(it) },
                        onNavigateTab = { viewModel.setTab(it) }
                    )
                }

                SafleTab.GEO_MAP -> {
                    GeoForensicScreen(
                        searchQuery = uiState.searchQuery,
                        selectedSector = uiState.selectedSectorFilter,
                        selectedBehavior = uiState.selectedBehaviorFilter,
                        selectedDepartment = uiState.selectedDepartmentFilter,
                        selectedCase = uiState.selectedMapCase ?: uiState.selectedCaseForDetail,
                        litigationSelectedIds = uiState.selectedCasesForLitigation,
                        onSearchChange = { viewModel.setSearchQuery(it) },
                        onSectorChange = { viewModel.setSectorFilter(it) },
                        onBehaviorChange = { viewModel.setBehaviorFilter(it) },
                        onDepartmentChange = { viewModel.setDepartmentFilter(it) },
                        onSelectCase = { viewModel.setSelectedMapCase(it) },
                        onOpenCaseDetail = { viewModel.openCaseDetail(it) },
                        onToggleLitigation = { viewModel.toggleCaseSelectionForLitigation(it) }
                    )
                }

                SafleTab.SPREADSHEET -> {
                    ForensicSpreadsheetScreen(
                        onSelectCase = { viewModel.openCaseDetail(it) }
                    )
                }

                SafleTab.ECONOMIC_ANALYSIS -> {
                    EconomicAnalysisScreen()
                }

                SafleTab.LEGAL_ACCOUNTABILITY -> {
                    LegalAccountabilityScreen(
                        onNavigateToWorkbench = { viewModel.setTab(SafleTab.WORKBENCH) }
                    )
                }

                SafleTab.BEHAVIORS -> {
                    BehaviorsMatrixScreen(
                        onSelectBehaviorFilter = { code ->
                            viewModel.setBehaviorFilter(code)
                            viewModel.setTab(SafleTab.FORENSIC_CASES)
                        }
                    )
                }

                SafleTab.FORENSIC_CASES -> {
                    ForensicCasesScreen(
                        searchQuery = uiState.searchQuery,
                        selectedSector = uiState.selectedSectorFilter,
                        selectedBehavior = uiState.selectedBehaviorFilter,
                        litigationSelectedIds = uiState.selectedCasesForLitigation,
                        onSearchChange = { viewModel.setSearchQuery(it) },
                        onSectorChange = { viewModel.setSectorFilter(it) },
                        onBehaviorChange = { viewModel.setBehaviorFilter(it) },
                        onSelectCase = { viewModel.openCaseDetail(it) },
                        onToggleLitigation = { viewModel.toggleCaseSelectionForLitigation(it) }
                    )
                }

                SafleTab.ELITE_LITIGATION -> {
                    EliteLitigationScreen(
                        searchQuery = uiState.searchQuery,
                        selectedJurisdiction = uiState.selectedJurisdictionFilter,
                        onSearchChange = { viewModel.setSearchQuery(it) },
                        onJurisdictionChange = { viewModel.setJurisdictionFilter(it) },
                        onSelectEliteCase = { viewModel.openEliteCaseDetail(it) }
                    )
                }

                SafleTab.MINISTERIAL -> {
                    MinisterialMonitorScreen(
                        onSelectMinisterReport = { viewModel.openMinisterReport(it) }
                    )
                }

                SafleTab.WORKBENCH -> {
                    LitigationWorkbenchScreen(
                        selectedCaseIds = uiState.selectedCasesForLitigation,
                        currentActionType = uiState.litigationActionType,
                        complainantName = uiState.complainantName,
                        additionalNotes = uiState.additionalLegalNotes,
                        generatedMinuta = uiState.generatedMinuta,
                        onActionTypeChange = { viewModel.setLitigationActionType(it) },
                        onComplainantChange = { viewModel.setComplainantName(it) },
                        onNotesChange = { viewModel.setAdditionalLegalNotes(it) },
                        onRemoveCase = { viewModel.toggleCaseSelectionForLitigation(it) },
                        onRegenerate = { viewModel.regenerateMinuta() },
                        fullMinutaMarkdown = viewModel.getFullMinutaMarkdown()
                    )
                }

                SafleTab.METHODOLOGY -> {
                    MethodologyScreen(
                        onExportJson = { viewModel.getFullExportJson() }
                    )
                }
            }

            // Case Detail Dialog
            uiState.selectedCaseForDetail?.let { case ->
                CaseDetailDialog(
                    case = case,
                    isSelectedForLitigation = uiState.selectedCasesForLitigation.contains(case.id),
                    onToggleLitigation = {
                        viewModel.toggleCaseSelectionForLitigation(case.id)
                    },
                    onDismiss = { viewModel.closeCaseDetail() }
                )
            }

            // Elite Case Detail Dialog
            uiState.selectedEliteCaseForDetail?.let { eliteCase ->
                EliteDetailDialog(
                    case = eliteCase,
                    onDismiss = { viewModel.closeEliteCaseDetail() }
                )
            }

            // Minister Report Detail Dialog
            uiState.selectedMinisterReport?.let { report ->
                MinisterDetailDialog(
                    report = report,
                    onDismiss = { viewModel.closeMinisterReport() }
                )
            }
        }
    }
}

