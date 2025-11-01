package com.sam.innerpoise.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sam.innerpoise.data.preferences.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the settings screen.
 * Manages user preferences and settings.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    val autoAdvanceEnabled: StateFlow<Boolean> = preferencesManager.autoAdvanceEnabled
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    val autoAdvanceInterval: StateFlow<Int> = preferencesManager.autoAdvanceInterval
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 30
        )

    val themeMode: StateFlow<String> = preferencesManager.themeMode
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "SYSTEM"
        )

    val fontSize: StateFlow<String> = preferencesManager.fontSize
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "MEDIUM"
        )

    val hapticFeedbackEnabled: StateFlow<Boolean> = preferencesManager.hapticFeedbackEnabled
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )

    val shakeToRefreshEnabled: StateFlow<Boolean> = preferencesManager.shakeToRefreshEnabled
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )

    fun setAutoAdvanceEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setAutoAdvanceEnabled(enabled)
        }
    }

    fun setAutoAdvanceInterval(interval: Int) {
        viewModelScope.launch {
            preferencesManager.setAutoAdvanceInterval(interval)
        }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            preferencesManager.setThemeMode(mode)
        }
    }

    fun setFontSize(size: String) {
        viewModelScope.launch {
            preferencesManager.setFontSize(size)
        }
    }

    fun setHapticFeedbackEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setHapticFeedbackEnabled(enabled)
        }
    }

    fun setShakeToRefreshEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setShakeToRefreshEnabled(enabled)
        }
    }
}

