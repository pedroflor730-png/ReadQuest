package com.example.readquest.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore by preferencesDataStore(
    name = "user_preferences"
)

class UserPreferences(context: Context) {

    private val dataStore = context.dataStore

    companion object {
        val XP_KEY = intPreferencesKey("xp")
        val DAILY_GOAL_KEY = intPreferencesKey("daily_goal")
    }

    val xp: Flow<Int> = dataStore.data
        .map { preferences ->
            preferences[XP_KEY] ?: 35
        }

    val dailyGoal: Flow<Int> = dataStore.data
        .map { preferences ->
            preferences[DAILY_GOAL_KEY] ?: 60
        }

    suspend fun saveXp(xp: Int) {
        dataStore.edit { preferences ->
            preferences[XP_KEY] = xp
        }
    }

    suspend fun saveDailyGoal(goal: Int) {
        dataStore.edit { preferences ->
            preferences[DAILY_GOAL_KEY] = goal
        }
    }
}