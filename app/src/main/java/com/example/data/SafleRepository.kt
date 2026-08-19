package com.example.data

import com.example.model.Behavior
import com.example.model.EliteCase
import com.example.model.ForensicCase
import com.example.model.JurisdictionType
import com.example.model.MinisterialReport

object SafleRepository {
    val allBehaviors: List<Behavior> get() = SafleBehaviors.behaviorsList

    val allCases: List<ForensicCase> get() = SafleCasesPart1.cases + SafleCasesPart2.cases + SafleCasesPart3.cases

    val eliteCases: List<EliteCase> get() = SafleEliteCases.cases

    val ministersReports: List<MinisterialReport> get() = SafleMinisters.reports

    val top10Cases: List<ForensicCase> get() = allCases.filter { it.isTop10 }.sortedBy { it.top10Rank ?: 99 }

    // Summary Statistics
    const val GLOBAL_DETRIMENT_AMOUNT = "$164,8 Billones"
    const val TOTAL_CASES_COUNT = 59
    const val TOTAL_ELITE_CASES_COUNT = 23
    const val TOTAL_MINISTRIES_COUNT = 20
    const val VOLUNTEERS_TOTAL = "1.256"
    const val VOLUNTEERS_PLATFORM = "753"
    const val VOLUNTEERS_REGIONAL = "503"
    const val SECTOR_TEAMS = "22"
    const val VALIDATION_MECHANISMS = "6"

    val uniqueSectors: List<String> by lazy {
        allCases.map { it.sector }.distinct().sorted()
    }

    fun getSectorDistribution(): Map<String, Double> {
        return allCases.groupBy { it.sector }
            .mapValues { (_, caseList) -> caseList.sumOf { it.amountNumericBillions } }
    }

    fun getBehaviorDistribution(): Map<String, Double> {
        return allCases.groupBy { it.behaviorCode }
            .mapValues { (_, caseList) -> caseList.sumOf { it.amountNumericBillions } }
    }

    fun searchCases(
        query: String,
        sectorFilter: String? = null,
        behaviorFilter: String? = null,
        minAmountBillions: Double? = null
    ): List<ForensicCase> {
        return allCases.filter { case ->
            val matchesQuery = query.isBlank() ||
                    case.title.contains(query, ignoreCase = true) ||
                    case.entity.contains(query, ignoreCase = true) ||
                    case.sector.contains(query, ignoreCase = true) ||
                    case.facts.contains(query, ignoreCase = true) ||
                    case.details.any { it.contains(query, ignoreCase = true) }

            val matchesSector = sectorFilter.isNullOrBlank() || sectorFilter == "Todos" || case.sector.equals(sectorFilter, ignoreCase = true)
            val matchesBehavior = behaviorFilter.isNullOrBlank() || behaviorFilter == "Todos" || case.behaviorCode.equals(behaviorFilter, ignoreCase = true)
            val matchesAmount = minAmountBillions == null || case.amountNumericBillions >= minAmountBillions

            matchesQuery && matchesSector && matchesBehavior && matchesAmount
        }
    }

    fun searchEliteCases(
        query: String,
        jurisdictionFilter: JurisdictionType? = null
    ): List<EliteCase> {
        return eliteCases.filter { case ->
            val matchesQuery = query.isBlank() ||
                    case.title.contains(query, ignoreCase = true) ||
                    case.entity.contains(query, ignoreCase = true) ||
                    case.precautionaryMeasure.contains(query, ignoreCase = true) ||
                    case.summary.contains(query, ignoreCase = true)

            val matchesJurisdiction = jurisdictionFilter == null || case.jurisdiction == jurisdictionFilter

            matchesQuery && matchesJurisdiction
        }
    }
}
