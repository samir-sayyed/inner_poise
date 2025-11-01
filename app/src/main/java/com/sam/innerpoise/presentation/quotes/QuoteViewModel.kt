package com.sam.innerpoise.presentation.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sam.innerpoise.R
import com.sam.innerpoise.data.preferences.PreferencesManager
import com.sam.innerpoise.domain.model.Quote
import com.sam.innerpoise.domain.repository.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the quotes carousel screen.
 * Manages quote data, favorites, and auto-advance functionality.
 */
@HiltViewModel
class QuoteViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    val quotes: StateFlow<List<Quote>> = quoteRepository.getAllQuotes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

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

    init {
        initializeQuotes()
    }

    private fun initializeQuotes() {
        viewModelScope.launch {
            try {
                if (quoteRepository.isDatabaseEmpty()) {
                    val initialQuotes = listOf(
                        Quote(text = "Stay in control, not in emotion.", order = 0, wallpaperResId = R.drawable.wallpaper_1761987943181),
                        Quote(text = "Discipline over desire.", order = 1, wallpaperResId = R.drawable.wallpaper_1761988032532),
                        Quote(text = "Eyes on goals, not distractions.", order = 2, wallpaperResId = R.drawable.wallpaper_1761988077048),
                        Quote(text = "Peace is priority.", order = 3, wallpaperResId = R.drawable.wallpaper_1761988186749),
                        Quote(text = "You owe calmness to your family.", order = 4, wallpaperResId = R.drawable.wallpaper_1761988215499),
                        Quote(text = "Let go. What's meant for you will stay.", order = 5, wallpaperResId = R.drawable.wallpaper_1761988239498),
                        Quote(text = "Not every spark deserves a flame.", order = 6, wallpaperResId = R.drawable.wallpaper_1761988308699),
                        Quote(text = "Not my energy today.", order = 7, wallpaperResId = R.drawable.wallpaper_1761988338967),
                        Quote(text = "Silence is power.", order = 8, wallpaperResId = R.drawable.wallpaper_1761988403777),
                        Quote(text = "Don't feed the thought.", order = 9, wallpaperResId = R.drawable.wallpaper_1761988425832),
                        Quote(text = "Breathe. Detach. Refocus.", order = 10, wallpaperResId = R.drawable.wallpaper_1761988502315),
                        Quote(text = "Temporary feelings don't deserve permanent damage.", order = 11, wallpaperResId = R.drawable.wallpaper_1761988533333),
                        Quote(text = "Nothing is worth your peace.", order = 12, wallpaperResId = R.drawable.wallpaper_1761988571135),
                        Quote(text = "Calm > Chaos.", order = 13, wallpaperResId = R.drawable.wallpaper_1761988590799),
                        Quote(text = "Protect your mind — quietly.", order = 14, wallpaperResId = R.drawable.wallpaper_1761988619667)
                    )
                    quoteRepository.insertQuotes(initialQuotes)
                }
                // Always shuffle quotes on app launch to show random quote first
                quoteRepository.shuffleQuotes()
                _isLoading.value = false
            } catch (e: Exception) {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite(quoteId: Long) {
        viewModelScope.launch {
            quoteRepository.toggleFavorite(quoteId)
        }
    }

    fun shuffleQuotes() {
        viewModelScope.launch {
            quoteRepository.shuffleQuotes()
        }
    }
}

