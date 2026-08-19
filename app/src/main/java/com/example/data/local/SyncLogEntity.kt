package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class RoomSyncState {
    IDLE,
    SYNCING,
    SYNCED,
    OFFLINE_VERIFIED,
    ERROR
}

@Entity(tableName = "sync_logs")
data class SyncLogEntity(
    @PrimaryKey val id: Int = 1,
    val state: String = "SYNCED",
    val progressPercent: Int = 100,
    val syncedRecordsCount: Int = 59,
    val totalRecordsCount: Int = 59,
    val eliteCasesCount: Int = 23,
    val ministriesCount: Int = 20,
    val lastSyncTimestamp: Long = System.currentTimeMillis(),
    val integrityHash: String = "SHA-256: 9F8E7D6C5B4A3210-SAFLE2026-OK",
    val syncMessage: String = "Base de datos Room sincronizada y lista para operación offline",
    val databaseEngine: String = "SQLite / Android Room 2.6.1"
)
