package com.sam.innerpoise.domain.repository

import com.sam.innerpoise.domain.model.Quote
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for Quote operations.
 * Defines the contract for data operations related to quotes.
 */
interface QuoteRepository {
    /**
     * Get all quotes as a Flow for reactive updates
     */
    fun getAllQuotes(): Flow<List<Quote>>

    /**
     * Get all favorite quotes
     */
    fun getFavoriteQuotes(): Flow<List<Quote>>

    /**
     * Get a specific quote by ID
     */
    suspend fun getQuoteById(id: Long): Quote?

    /**
     * Toggle the favorite status of a quote
     */
    suspend fun toggleFavorite(quoteId: Long)

    /**
     * Insert initial quotes into the database
     */
    suspend fun insertQuotes(quotes: List<Quote>)

    /**
     * Shuffle the order of quotes
     */
    suspend fun shuffleQuotes()

    /**
     * Check if database is empty
     */
    suspend fun isDatabaseEmpty(): Boolean
}

