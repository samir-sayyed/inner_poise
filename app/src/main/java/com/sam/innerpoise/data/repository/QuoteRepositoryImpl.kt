package com.sam.innerpoise.data.repository

import com.sam.innerpoise.data.local.QuoteDao
import com.sam.innerpoise.domain.model.Quote
import com.sam.innerpoise.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Implementation of QuoteRepository.
 * Handles data operations for quotes using Room database.
 */
class QuoteRepositoryImpl @Inject constructor(
    private val quoteDao: QuoteDao
) : QuoteRepository {

    override fun getAllQuotes(): Flow<List<Quote>> {
        return quoteDao.getAllQuotes()
    }

    override fun getFavoriteQuotes(): Flow<List<Quote>> {
        return quoteDao.getFavoriteQuotes()
    }

    override suspend fun getQuoteById(id: Long): Quote? {
        return quoteDao.getQuoteById(id)
    }

    override suspend fun toggleFavorite(quoteId: Long) {
        quoteDao.toggleFavorite(quoteId)
    }

    override suspend fun insertQuotes(quotes: List<Quote>) {
        quoteDao.insertQuotes(quotes)
    }

    override suspend fun shuffleQuotes() {
        val quotes = quoteDao.getAllQuotesSync()
        val shuffledQuotes = quotes.shuffled()
        shuffledQuotes.forEachIndexed { index, quote ->
            quoteDao.updateQuoteOrder(quote.id, index)
        }
    }

    override suspend fun isDatabaseEmpty(): Boolean {
        return quoteDao.getQuoteCount() == 0
    }
}

