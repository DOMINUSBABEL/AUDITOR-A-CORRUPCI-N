package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ForensicDao {
    @Query("SELECT * FROM forensic_cases ORDER BY number ASC")
    fun getAllCasesFlow(): Flow<List<ForensicCaseEntity>>

    @Query("SELECT COUNT(*) FROM forensic_cases")
    fun getCasesCountFlow(): Flow<Int>

    @Query("SELECT COUNT(*) FROM forensic_cases")
    suspend fun getCasesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCases(cases: List<ForensicCaseEntity>)

    @Query("SELECT * FROM sync_logs WHERE id = 1")
    fun getSyncLogFlow(): Flow<SyncLogEntity?>

    @Query("SELECT * FROM sync_logs WHERE id = 1")
    suspend fun getSyncLog(): SyncLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSyncLog(syncLog: SyncLogEntity)

    @Query("DELETE FROM forensic_cases")
    suspend fun clearCases()
}
