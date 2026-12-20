package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoLabDao {
    // Personal Notes
    @Query("SELECT * FROM personal_notes ORDER BY updatedAtMs DESC")
    fun observeNotes(): Flow<List<PersonalNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNote(note: PersonalNoteEntity)

    @Query("DELETE FROM personal_notes WHERE id = :id")
    suspend fun deleteNoteById(id: String)

    // Bookmarks & Saved Slides
    @Query("SELECT * FROM bookmarks ORDER BY createdAtMs DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE key = :key")
    suspend fun deleteBookmarkByKey(key: String)

    // Offline Downloaded Modules
    @Query("SELECT * FROM downloaded_modules ORDER BY downloadedAtMs DESC")
    fun observeDownloads(): Flow<List<DownloadedModuleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownload(module: DownloadedModuleEntity)

    @Query("DELETE FROM downloaded_modules WHERE categoryId = :categoryId")
    suspend fun deleteDownload(categoryId: String)

    @Query("DELETE FROM downloaded_modules")
    suspend fun clearDownloads()

    // Mistake Records
    @Query("SELECT * FROM mistake_records ORDER BY timestampMs DESC LIMIT 50")
    fun observeMistakes(): Flow<List<MistakeRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMistake(mistake: MistakeRecordEntity)

    @Query("DELETE FROM mistake_records WHERE id = :id")
    suspend fun deleteMistakeById(id: String)

    @Query("DELETE FROM mistake_records")
    suspend fun clearMistakes()

    // Achievements
    @Query("SELECT * FROM achievements ORDER BY unlockedAtMs DESC")
    fun observeAchievements(): Flow<List<AchievementEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAchievement(achievement: AchievementEntity)

    @Query("DELETE FROM achievements")
    suspend fun clearAchievements()
}
