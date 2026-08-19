package com.example.model

/**
 * Domain models for SAFLE-2026 (Sistema de Análisis Forense y Litigio Estratégico)
 * Based on "El Libro de la Verdad - Empalme Anticorrupción 2026"
 */

enum class JurisdictionType(val displayName: String, val institution: String, val legalCode: String) {
    PENAL("Penal", "Fiscalía General de la Nación (FGN)", "Ley 599 de 2000 (Código Penal)"),
    FISCAL("Fiscal", "Contraloría General de la República (CGR)", "Ley 610 de 2000 / D.L. 403 de 2020"),
    DISCIPLINARIA("Disciplinaria", "Procuraduría General de la Nación (PGN)", "Ley 1952 de 2019 (CGD)"),
    CONTENCIOSO("Contencioso Administrativa", "Consejo de Estado / Tribunales", "Ley 1437 de 2011 (CPACA)"),
    CONSTITUCIONAL("Constitucional", "Corte Constitucional / Jueces Tutela", "Art. 86 C.P. / D. 2591 de 1991")
}

data class Behavior(
    val id: String, // "C1" ... "C9"
    val number: Int,
    val title: String,
    val isTransversal: Boolean = false,
    val definition: String,
    val negativeSpirit: String,
    val citizenImpact: String,
    val restorativePrinciple: String,
    val caseCount: Int,
    val totalAmountFormatted: String
)

data class ForensicCase(
    val id: Int, // 1 .. 59
    val number: Int,
    val title: String,
    val sector: String,
    val entity: String,
    val behaviorCode: String, // "C1".."C9"
    val amountFormatted: String,
    val amountNumericBillions: Double, // in COP Billions (e.g., 2.2 for $2,2 Billones, 0.31 for $310kM)
    val facts: String,
    val details: List<String>,
    val citizenImpact: String,
    val legalClassification: String,
    val controlStatus: String, // e.g. "Abierto en CGR", "Suspendido por Consejo de Estado", "Investigación PGN", "Denuncia Penal FGN"
    val isTop10: Boolean = false,
    val top10Rank: Int? = null,
    val department: String = "Nacional",
    val locationName: String = "Nivel Nacional",
    val latitude: Double = 4.7110,
    val longitude: Double = -74.0721
)

data class EliteCase(
    val id: Int, // 1 .. 23
    val number: Int,
    val title: String,
    val entity: String,
    val amountFormatted: String,
    val actionDate: String,
    val jurisdiction: JurisdictionType,
    val precautionaryMeasure: String, // e.g., "Suspensión provisional decretada", "Apertura indagación", "Medida cautelar de tutela"
    val applicableNorms: List<String>,
    val summary: String,
    val proceduralStatus: String,
    val fullEvidence: String
)

data class MinisterialReport(
    val id: Int, // 1 .. 20
    val ministry: String,
    val ministerName: String,
    val diagnosisHeadline: String,
    val keyBudgetFigure: String,
    val criticalBottlenecks: List<String>,
    val priorityShockPlans: List<String>,
    val fullDiagnosis: String
)

data class LegalNorm(
    val articleOrLaw: String,
    val jurisdiction: JurisdictionType,
    val description: String,
    val applicableCases: List<Int>
)

data class LitigationDossierItem(
    val forensicCase: ForensicCase,
    val selectedForLitigation: Boolean = true,
    val customNotes: String = ""
)

data class GeneratedMinuta(
    val id: String,
    val title: String,
    val date: String,
    val destinationEntity: String,
    val complainant: String,
    val actionType: JurisdictionType,
    val caseIds: List<Int>,
    val legalArticles: List<String>,
    val factsDraft: String,
    val legalFoundation: String,
    val claimsAndPetitions: String,
    val probationaryInventory: String
)
