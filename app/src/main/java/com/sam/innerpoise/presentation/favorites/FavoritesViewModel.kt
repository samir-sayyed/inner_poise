package com.sam.innerpoise.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sam.innerpoise.domain.model.Quote
import com.sam.innerpoise.domain.repository.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the favorites screen.
 * Manages favorite quotes display and interactions.
 */
@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository
) : ViewModel() {

    val favoriteQuotes: StateFlow<List<Quote>> = quoteRepository.getFavoriteQuotes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleFavorite(quoteId: Long) {
        viewModelScope.launch {
            quoteRepository.toggleFavorite(quoteId)
        }
    }
}

