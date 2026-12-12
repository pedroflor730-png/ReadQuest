package com.example.readquest.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

private val Context.dataStore by preferencesDataStore(
    name = "user_preferences"
)

class UserPreferences(context: Context) {

    private val dataStore = context.dataStore

    companion object {
        val XP_KEY = intPreferencesKey("xp")
        val DAILY_GOAL_KEY = intPreferencesKey("daily_goal")
        val DAILY_MINUTES_KEY = intPreferencesKey("daily_minutes")
        val DAILY_DATE_KEY = stringPreferencesKey("daily_date")
    }

    // Recupera o XP
    val xp: Flow<Int> = dataStore.data.map { preferences ->
        preferences[XP_KEY] ?: 35
    }

    // Recupera a meta diária
    val dailyGoal: Flow<Int> = dataStore.data.map { preferences ->
        preferences[DAILY_GOAL_KEY] ?: 60
    }

    // Recupera os minutos do dia atual
    val dailyMinutes: Flow<Int> = dataStore.data.map { preferences ->

        val hoje = LocalDate.now().toString()
        val dataSalva = preferences[DAILY_DATE_KEY]

        if (dataSalva == hoje) {
            preferences[DAILY_MINUTES_KEY] ?: 0
        } else {
            0
        }
    }

    // Salva XP
    suspend fun saveXp(xp: Int) {
        dataStore.edit { preferences ->
            preferences[XP_KEY] = xp
        }
    }

    // Salva a meta diária
    suspend fun saveDailyGoal(goal: Int) {
        dataStore.edit { preferences ->
            preferences[DAILY_GOAL_KEY] = goal
        }
    }

    // Adiciona minutos à missão diária
    suspend fun addDailyMinutes(minutes: Int) {

        if (minutes <= 0) return

        val hoje = LocalDate.now().toString()

        dataStore.edit { preferences ->

            val dataSalva = preferences[DAILY_DATE_KEY]

            val minutosAnteriores = if (dataSalva == hoje) {
                preferences[DAILY_MINUTES_KEY] ?: 0
            } else {
                0
            }

            preferences[DAILY_MINUTES_KEY] =
                minutosAnteriores + minutes

            preferences[DAILY_DATE_KEY] = hoje
        }
    }
}