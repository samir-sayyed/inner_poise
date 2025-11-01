package com.sam.innerpoise.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * Manager for user preferences using DataStore.
 * Handles settings like theme, auto-advance, and font size.
 */
@Singleton
class PreferencesManager @Inject constructor(
    private val context: Context
) {
    private val dataStore = context.dataStore

    companion object {
        private val AUTO_ADVANCE_KEY = booleanPreferencesKey("auto_advance")
        private val AUTO_ADVANCE_INTERVAL_KEY = intPreferencesKey("auto_advance_interval")
        private val THEME_MODE_KEY = stringPreferencesKey("theme_mode")
        private val FONT_SIZE_KEY = stringPreferencesKey("font_size")
        private val HAPTIC_FEEDBACK_KEY = booleanPreferencesKey("haptic_feedback")
        private val SHAKE_TO_REFRESH_KEY = booleanPreferencesKey("shake_to_refresh")
    }

    val autoAdvanceEnabled: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[AUTO_ADVANCE_KEY] ?: false
    }

    val autoAdvanceInterval: Flow<Int> = dataStore.data.map { preferences ->
        preferences[AUTO_ADVANCE_INTERVAL_KEY] ?: 30 // Default 30 seconds
    }

    val themeMode: Flow<String> = dataStore.data.map { preferences ->
        preferences[THEME_MODE_KEY] ?: "SYSTEM"
    }

    val fontSize: Flow<String> = dataStore.data.map { preferences ->
        preferences[FONT_SIZE_KEY] ?: "MEDIUM"
    }

    val hapticFeedbackEnabled: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[HAPTIC_FEEDBACK_KEY] ?: true
    }

    val shakeToRefreshEnabled: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[SHAKE_TO_REFRESH_KEY] ?: true
    }

    suspend fun setAutoAdvanceEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[AUTO_ADVANCE_KEY] = enabled
        }
    }

    suspend fun setAutoAdvanceInterval(interval: Int) {
        dataStore.edit { preferences ->
            preferences[AUTO_ADVANCE_INTERVAL_KEY] = interval
        }
    }

    suspend fun setThemeMode(mode: String) {
        dataStore.edit { preferences ->
            preferences[THEME_MODE_KEY] = mode
        }
    }

    suspend fun setFontSize(size: String) {
        dataStore.edit { preferences ->
            preferences[FONT_SIZE_KEY] = size
        }
    }

    suspend fun setHapticFeedbackEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[HAPTIC_FEEDBACK_KEY] = enabled
        }
    }

    suspend fun setShakeToRefreshEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[SHAKE_TO_REFRESH_KEY] = enabled
        }
    }
}

