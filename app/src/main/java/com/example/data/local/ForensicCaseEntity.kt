package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.ForensicCase

@Entity(tableName = "forensic_cases")
data class ForensicCaseEntity(
    @PrimaryKey val id: Int,
    val number: Int,
    val title: String,
    val entity: String,
    val sector: String,
    val behaviorCode: String,
    val amountFormatted: String,
    val amountNumericBillions: Double,
    val department: String,
    val locationName: String,
    val latitude: Double,
    val longitude: Double,
    val facts: String,
    val detailsJoined: String = "",
    val citizenImpact: String = "",
    val legalClassification: String = "",
    val controlStatus: String = "",
    val isTop10: Boolean = false,
    val top10Rank: Int? = null,
    val syncTimestamp: Long = System.currentTimeMillis(),
    val syncStatus: String = "SYNCED"
) {
    fun toForensicCase(): ForensicCase {
        return ForensicCase(
            id = id,
            number = number,
            title = title,
            entity = entity,
            sector = sector,
            behaviorCode = behaviorCode,
            amountFormatted = amountFormatted,
            amountNumericBillions = amountNumericBillions,
            facts = facts,
            details = if (detailsJoined.isNotBlank()) detailsJoined.split(";;") else emptyList(),
            citizenImpact = citizenImpact,
            legalClassification = legalClassification,
            controlStatus = controlStatus,
            isTop10 = isTop10,
            top10Rank = top10Rank,
            department = department,
            locationName = locationName,
            latitude = latitude,
            longitude = longitude
        )
    }

    companion object {
        fun fromForensicCase(case: ForensicCase): ForensicCaseEntity {
            return ForensicCaseEntity(
                id = case.id,
                number = case.number,
                title = case.title,
                entity = case.entity,
                sector = case.sector,
                behaviorCode = case.behaviorCode,
                amountFormatted = case.amountFormatted,
                amountNumericBillions = case.amountNumericBillions,
                department = case.department,
                locationName = case.locationName,
                latitude = case.latitude,
                longitude = case.longitude,
                facts = case.facts,
                detailsJoined = case.details.joinToString(";;"),
                citizenImpact = case.citizenImpact,
                legalClassification = case.legalClassification,
                controlStatus = case.controlStatus,
                isTop10 = case.isTop10,
                top10Rank = case.top10Rank
            )
        }
    }
}

