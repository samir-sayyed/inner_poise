package com.sam.innerpoise.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sam.innerpoise.domain.model.Quote
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Quote operations.
 * Provides methods to interact with the quotes table.
 */
@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes ORDER BY `order` ASC")
    fun getAllQuotes(): Flow<List<Quote>>

    @Query("SELECT * FROM quotes WHERE isFavorite = 1 ORDER BY `order` ASC")
    fun getFavoriteQuotes(): Flow<List<Quote>>

    @Query("SELECT * FROM quotes WHERE id = :id")
    suspend fun getQuoteById(id: Long): Quote?

    @Query("UPDATE quotes SET isFavorite = NOT isFavorite WHERE id = :quoteId")
    suspend fun toggleFavorite(quoteId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuotes(quotes: List<Quote>)

    @Query("SELECT COUNT(*) FROM quotes")
    suspend fun getQuoteCount(): Int

    @Query("SELECT * FROM quotes")
    suspend fun getAllQuotesSync(): List<Quote>

    @Query("UPDATE quotes SET `order` = :order WHERE id = :id")
    suspend fun updateQuoteOrder(id: Long, order: Int)
}

