package com.example.data

import android.content.Context
import com.example.model.ProgressState
import com.example.model.QuizResultRecord
import com.example.model.RecentStudyItem
import org.json.JSONArray
import org.json.JSONObject

class ProgressRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): ProgressState {
        return try {
            val completedTopics = jsonArrayToSet(prefs.getString(KEY_COMPLETED_TOPICS, null))
            val completedIdentify = jsonArrayToSet(prefs.getString(KEY_COMPLETED_IDENTIFY, null))
            val completedLabel = jsonArrayToSet(prefs.getString(KEY_COMPLETED_LABEL, null))
            val historyRaw = prefs.getString(KEY_QUIZ_HISTORY, null)
            val history = mutableListOf<QuizResultRecord>()
            if (!historyRaw.isNullOrBlank()) {
                val arr = JSONArray(historyRaw)
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    history.add(
                        QuizResultRecord(
                            categoryId = obj.getString("categoryId"),
                            correct = obj.getInt("correct"),
                            total = obj.getInt("total"),
                            timestampMs = obj.getLong("timestampMs")
                        )
                    )
                }
            }
            val recentRaw = prefs.getString(KEY_RECENT, null)
            val recent = mutableListOf<RecentStudyItem>()
            if (!recentRaw.isNullOrBlank()) {
                val arr = JSONArray(recentRaw)
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    recent.add(
                        RecentStudyItem(
                            id = obj.getString("id"),
                            type = obj.getString("type"),
                            timestampMs = obj.getLong("timestampMs")
                        )
                    )
                }
            }
            ProgressState(
                completedTopicIds = completedTopics,
                completedIdentifyIds = completedIdentify,
                completedLabelIds = completedLabel,
                quizHistory = history,
                totalQuestionsAnswered = prefs.getInt(KEY_TOTAL_ANSWERED, 0),
                totalCorrectAnswers = prefs.getInt(KEY_TOTAL_CORRECT, 0),
                recentItems = recent
            )
        } catch (_: Exception) {
            ProgressState()
        }
    }

    fun save(state: ProgressState) {
        val historyArr = JSONArray()
        state.quizHistory.take(25).forEach { rec ->
            historyArr.put(
                JSONObject().apply {
                    put("categoryId", rec.categoryId)
                    put("correct", rec.correct)
                    put("total", rec.total)
                    put("timestampMs", rec.timestampMs)
                }
            )
        }
        val recentArr = JSONArray()
        state.recentItems.take(12).forEach { item ->
            recentArr.put(
                JSONObject().apply {
                    put("id", item.id)
                    put("type", item.type)
                    put("timestampMs", item.timestampMs)
                }
            )
        }
        prefs.edit()
            .putString(KEY_COMPLETED_TOPICS, JSONArray(state.completedTopicIds.toList()).toString())
            .putString(KEY_COMPLETED_IDENTIFY, JSONArray(state.completedIdentifyIds.toList()).toString())
            .putString(KEY_COMPLETED_LABEL, JSONArray(state.completedLabelIds.toList()).toString())
            .putString(KEY_QUIZ_HISTORY, historyArr.toString())
            .putInt(KEY_TOTAL_ANSWERED, state.totalQuestionsAnswered)
            .putInt(KEY_TOTAL_CORRECT, state.totalCorrectAnswers)
            .putString(KEY_RECENT, recentArr.toString())
            .apply()
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    private fun jsonArrayToSet(raw: String?): Set<String> {
        if (raw.isNullOrBlank()) return emptySet()
        val arr = JSONArray(raw)
        val set = mutableSetOf<String>()
        for (i in 0 until arr.length()) {
            set.add(arr.getString(i))
        }
        return set
    }

    companion object {
        private const val PREFS_NAME = "histolab_local_progress"
        private const val KEY_COMPLETED_TOPICS = "completed_topics"
        private const val KEY_COMPLETED_IDENTIFY = "completed_identify"
        private const val KEY_COMPLETED_LABEL = "completed_label"
        private const val KEY_QUIZ_HISTORY = "quiz_history"
        private const val KEY_TOTAL_ANSWERED = "total_answered"
        private const val KEY_TOTAL_CORRECT = "total_correct"
        private const val KEY_RECENT = "recent_items"
    }
}
