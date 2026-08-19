package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.SafleLegalMatrix
import com.example.data.SafleRepository
import com.example.model.Behavior
import com.example.model.EliteCase
import com.example.model.ForensicCase
import com.example.model.GeneratedMinuta
import com.example.model.JurisdictionType
import com.example.model.MinisterialReport
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class SafleTab(val title: String, val badge: String? = null) {
    DASHBOARD("Tablero", "KPI"),
    BEHAVIORS("9 Patrones", "C1-C9"),
    FORENSIC_CASES("59 Casos", "Cap. II"),
    ELITE_LITIGATION("Litigio Élite", "23 Élite"),
    MINISTERIAL("20 Ministerios", "Cap. IV"),
    WORKBENCH("Constructor Minutas", "Workbench"),
    METHODOLOGY("Metodología", "Empalme")
}

data class SafleUiState(
    val currentTab: SafleTab = SafleTab.DASHBOARD,
    val searchQuery: String = "",
    val selectedSectorFilter: String = "Todos",
    val selectedBehaviorFilter: String = "Todos",
    val selectedJurisdictionFilter: JurisdictionType? = null,
    val selectedCaseForDetail: ForensicCase? = null,
    val selectedEliteCaseForDetail: EliteCase? = null,
    val selectedMinisterReport: MinisterialReport? = null,
    
    // Litigation Builder State
    val selectedCasesForLitigation: Set<Int> = setOf(14, 26, 8), // Defaulting to top critical cases for ready demonstration
    val litigationActionType: JurisdictionType = JurisdictionType.PENAL,
    val complainantName: String = "Equipo Jurídico y Forense - SAFLE 2026",
    val additionalLegalNotes: String = "",
    val generatedMinuta: GeneratedMinuta? = null,
    val isMinutaGenerated: Boolean = false,
    val userNotice: String? = null
)

class SafleViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SafleUiState())
    val uiState: StateFlow<SafleUiState> = _uiState.asStateFlow()

    init {
        // Auto-generate initial sample minuta so workbench is immediately functional
        regenerateMinuta()
    }

    fun setTab(tab: SafleTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setSectorFilter(sector: String) {
        _uiState.update { it.copy(selectedSectorFilter = sector) }
    }

    fun setBehaviorFilter(behaviorCode: String) {
        _uiState.update { it.copy(selectedBehaviorFilter = behaviorCode) }
    }

    fun setJurisdictionFilter(jurisdiction: JurisdictionType?) {
        _uiState.update { it.copy(selectedJurisdictionFilter = jurisdiction) }
    }

    fun openCaseDetail(case: ForensicCase) {
        _uiState.update { it.copy(selectedCaseForDetail = case) }
    }

    fun closeCaseDetail() {
        _uiState.update { it.copy(selectedCaseForDetail = null) }
    }

    fun openEliteCaseDetail(case: EliteCase) {
        _uiState.update { it.copy(selectedEliteCaseForDetail = case) }
    }

    fun closeEliteCaseDetail() {
        _uiState.update { it.copy(selectedEliteCaseForDetail = null) }
    }

    fun openMinisterReport(report: MinisterialReport) {
        _uiState.update { it.copy(selectedMinisterReport = report) }
    }

    fun closeMinisterReport() {
        _uiState.update { it.copy(selectedMinisterReport = null) }
    }

    fun toggleCaseSelectionForLitigation(caseId: Int) {
        _uiState.update { state ->
            val updated = state.selectedCasesForLitigation.toMutableSet()
            if (updated.contains(caseId)) {
                updated.remove(caseId)
            } else {
                updated.add(caseId)
            }
            state.copy(selectedCasesForLitigation = updated)
        }
        regenerateMinuta()
    }

    fun addCaseToLitigation(case: ForensicCase) {
        _uiState.update { state ->
            val updated = state.selectedCasesForLitigation.toMutableSet()
            updated.add(case.id)
            state.copy(
                selectedCasesForLitigation = updated,
                userNotice = "Caso #${case.number} agregado al expediente de litigio"
            )
        }
        regenerateMinuta()
    }

    fun setLitigationActionType(type: JurisdictionType) {
        _uiState.update { it.copy(litigationActionType = type) }
        regenerateMinuta()
    }

    fun setComplainantName(name: String) {
        _uiState.update { it.copy(complainantName = name) }
        regenerateMinuta()
    }

    fun setAdditionalLegalNotes(notes: String) {
        _uiState.update { it.copy(additionalLegalNotes = notes) }
        regenerateMinuta()
    }

    fun clearUserNotice() {
        _uiState.update { it.copy(userNotice = null) }
    }

    fun regenerateMinuta() {
        val state = _uiState.value
        val cases = SafleRepository.allCases.filter { state.selectedCasesForLitigation.contains(it.id) }
        val minuta = SafleLegalMatrix.generateMinutaDocument(
            actionType = state.litigationActionType,
            complainantName = state.complainantName,
            selectedCases = if (cases.isEmpty()) SafleRepository.allCases.take(3) else cases,
            additionalNotes = state.additionalLegalNotes
        )
        _uiState.update { it.copy(generatedMinuta = minuta, isMinutaGenerated = true) }
    }

    fun getFullMinutaMarkdown(): String {
        val minuta = _uiState.value.generatedMinuta ?: return ""
        return """
# ${minuta.title}
**Fecha:** ${minuta.date}  
**Destinatario:** ${minuta.destinationEntity}  
**Accionante/Quejoso:** ${minuta.complainant}  
**Jurisdicción:** ${minuta.actionType.displayName} (${minuta.actionType.institution})  
**Normas Invocadas:** ${minuta.legalArticles.joinToString(", ")}  

---

${minuta.factsDraft}

${minuta.legalFoundation}

${minuta.claimsAndPetitions}

${minuta.probationaryInventory}
        """.trimIndent()
    }

    fun getFullExportJson(): String {
        val totalDetriment = SafleRepository.GLOBAL_DETRIMENT_AMOUNT
        val totalCases = SafleRepository.TOTAL_CASES_COUNT
        val eliteCount = SafleRepository.TOTAL_ELITE_CASES_COUNT
        val minCount = SafleRepository.TOTAL_MINISTRIES_COUNT
        
        return """
{
  "system": "SAFLE-2026",
  "document": "Libro de la Verdad - Empalme Anticorrupción 2026",
  "exportTimestamp": "2026-08-18T20:15:00Z",
  "globalKPIs": {
    "totalDetrimentEstimated": "$totalDetriment",
    "totalForensicCases": $totalCases,
    "eliteCasesCount": $eliteCount,
    "ministriesAudited": $minCount,
    "volunteersMobilized": 1256,
    "sectorTeams": 22,
    "validationMechanisms": 6
  },
  "top10CriticalCases": [
    ${SafleRepository.top10Cases.joinToString(",\n    ") { c ->
        """{"rank": ${c.top10Rank}, "caseNumber": ${c.number}, "title": "${c.title.replace("\"", "\\\"")}", "entity": "${c.entity}", "amount": "${c.amountFormatted}"}"""
    }}
  ]
}
        """.trimIndent()
    }
}
