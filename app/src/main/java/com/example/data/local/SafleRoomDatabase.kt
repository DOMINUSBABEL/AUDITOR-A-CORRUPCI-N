package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ForensicCaseEntity::class, SyncLogEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SafleRoomDatabase : RoomDatabase() {
    abstract fun forensicDao(): ForensicDao

    companion object {
        @Volatile
        private var INSTANCE: SafleRoomDatabase? = null

        fun getDatabase(context: Context): SafleRoomDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SafleRoomDatabase::class.java,
                    "safle_2026_forensic.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
