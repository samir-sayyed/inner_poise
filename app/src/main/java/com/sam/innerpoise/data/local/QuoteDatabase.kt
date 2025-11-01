package com.sam.innerpoise.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sam.innerpoise.domain.model.Quote

/**
 * Room database for InnerPoise app.
 * Stores quotes and their favorite status.
 */
@Database(
    entities = [Quote::class],
    version = 2,
    exportSchema = false
)
abstract class QuoteDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao

    companion object {
        const val DATABASE_NAME = "innerpoise_db"
    }
}

