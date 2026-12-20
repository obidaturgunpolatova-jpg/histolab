package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "personal_notes")
data class PersonalNoteEntity(
    @PrimaryKey val id: String,
    val title: String,
    val body: String,
    val linkedType: String, // "topic", "specimen", "general"
    val linkedId: String,
    val updatedAtMs: Long
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val key: String, // "$itemType:$itemId"
    val itemType: String, // "topic", "specimen"
    val itemId: String,
    val createdAtMs: Long
)

@Entity(tableName = "downloaded_modules")
data class DownloadedModuleEntity(
    @PrimaryKey val categoryId: String,
    val contentVersion: String,
    val sizeKb: Int,
    val downloadedAtMs: Long
)

@Entity(tableName = "mistake_records")
data class MistakeRecordEntity(
    @PrimaryKey val id: String,
    val sourceType: String, // "quiz", "identify", "timed_exam", "compare"
    val questionKey: String,
    val promptEn: String,
    val promptUz: String,
    val promptRu: String,
    val chosenEn: String,
    val chosenUz: String,
    val chosenRu: String,
    val correctEn: String,
    val correctUz: String,
    val correctRu: String,
    val explanationEn: String,
    val explanationUz: String,
    val explanationRu: String,
    val timestampMs: Long
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val unlockedAtMs: Long
)
