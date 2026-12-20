package com.example.data

import android.content.Context
import com.example.model.AppLanguage
import com.example.model.ProgressState
import com.example.model.QuizResultRecord
import com.example.model.RecentStudyItem
import org.json.JSONArray
import org.json.JSONObject

data class UserSettings(
    val language: AppLanguage = AppLanguage.EN,
    val circularOcularDefault: Boolean = true,
    val showScaleBarDefault: Boolean = true,
    val showSimulationNotice: Boolean = true
)

class ProgressRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): ProgressState {
        return try {
            val completedTopics = jsonArrayToSet(prefs.getString(KEY_COMPLETED_TOPICS, null))
            val completedIdentify = jsonArrayToSet(prefs.getString(KEY_COMPLETED_IDENTIFY, null))
            val completedLabel = jsonArrayToSet(prefs.getString(KEY_COMPLETED_LABEL, null))
            val completedGames = jsonArrayToSet(prefs.getString(KEY_COMPLETED_GAMES, null))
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
                            timestampMs = obj.getLong("timestampMs"),
                            examMode = obj.optString("examMode", "quiz")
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
                completedGameIds = completedGames,
                quizHistory = history,
                totalQuestionsAnswered = prefs.getInt(KEY_TOTAL_ANSWERED, 0),
                totalCorrectAnswers = prefs.getInt(KEY_TOTAL_CORRECT, 0),
                totalXp = prefs.getInt(KEY_TOTAL_XP, 0),
                bestTimedExamScore = prefs.getInt(KEY_BEST_TIMED, 0),
                recentItems = recent
            )
        } catch (_: Exception) {
            ProgressState()
        }
    }

    fun save(state: ProgressState) {
        val historyArr = JSONArray()
        state.quizHistory.take(40).forEach { rec ->
            historyArr.put(
                JSONObject().apply {
                    put("categoryId", rec.categoryId)
                    put("correct", rec.correct)
                    put("total", rec.total)
                    put("timestampMs", rec.timestampMs)
                    put("examMode", rec.examMode)
                }
            )
        }
        val recentArr = JSONArray()
        state.recentItems.take(16).forEach { item ->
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
            .putString(KEY_COMPLETED_GAMES, JSONArray(state.completedGameIds.toList()).toString())
            .putString(KEY_QUIZ_HISTORY, historyArr.toString())
            .putInt(KEY_TOTAL_ANSWERED, state.totalQuestionsAnswered)
            .putInt(KEY_TOTAL_CORRECT, state.totalCorrectAnswers)
            .putInt(KEY_TOTAL_XP, state.totalXp)
            .putInt(KEY_BEST_TIMED, state.bestTimedExamScore)
            .putString(KEY_RECENT, recentArr.toString())
            .apply()
    }

    fun loadSettings(): UserSettings {
        val langCode = prefs.getString(KEY_LANGUAGE, AppLanguage.EN.code)
        val language = AppLanguage.entries.find { it.code == langCode } ?: AppLanguage.EN
        return UserSettings(
            language = language,
            circularOcularDefault = prefs.getBoolean(KEY_CIRCULAR_OCULAR, true),
            showScaleBarDefault = prefs.getBoolean(KEY_SHOW_SCALE_BAR, true),
            showSimulationNotice = prefs.getBoolean(KEY_SHOW_SIM_NOTICE, true)
        )
    }

    fun saveSettings(settings: UserSettings) {
        prefs.edit()
            .putString(KEY_LANGUAGE, settings.language.code)
            .putBoolean(KEY_CIRCULAR_OCULAR, settings.circularOcularDefault)
            .putBoolean(KEY_SHOW_SCALE_BAR, settings.showScaleBarDefault)
            .putBoolean(KEY_SHOW_SIM_NOTICE, settings.showSimulationNotice)
            .apply()
    }

    fun clear() {
        val currentSettings = loadSettings()
        prefs.edit().clear().apply()
        saveSettings(currentSettings)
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
        private const val KEY_COMPLETED_GAMES = "completed_games"
        private const val KEY_QUIZ_HISTORY = "quiz_history"
        private const val KEY_TOTAL_ANSWERED = "total_answered"
        private const val KEY_TOTAL_CORRECT = "total_correct"
        private const val KEY_TOTAL_XP = "total_xp"
        private const val KEY_BEST_TIMED = "best_timed"
        private const val KEY_RECENT = "recent_items"
        private const val KEY_LANGUAGE = "user_language"
        private const val KEY_CIRCULAR_OCULAR = "circular_ocular_default"
        private const val KEY_SHOW_SCALE_BAR = "show_scale_bar_default"
        private const val KEY_SHOW_SIM_NOTICE = "show_sim_notice"
    }
}
