package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PersonalNoteEntity::class,
        BookmarkEntity::class,
        DownloadedModuleEntity::class,
        MistakeRecordEntity::class,
        AchievementEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class HistoLabDatabase : RoomDatabase() {
    abstract fun histoLabDao(): HistoLabDao

    companion object {
        @Volatile
        private var INSTANCE: HistoLabDatabase? = null

        fun getInstance(context: Context): HistoLabDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HistoLabDatabase::class.java,
                    "histolab_local.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
