package com.sam.innerpoise.di

import android.content.Context
import androidx.room.Room
import com.sam.innerpoise.data.local.QuoteDao
import com.sam.innerpoise.data.local.QuoteDatabase
import com.sam.innerpoise.data.preferences.PreferencesManager
import com.sam.innerpoise.data.repository.QuoteRepositoryImpl
import com.sam.innerpoise.domain.repository.QuoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing application-level dependencies.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideQuoteDatabase(@ApplicationContext context: Context): QuoteDatabase {
        return Room.databaseBuilder(
            context,
            QuoteDatabase::class.java,
            QuoteDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideQuoteDao(database: QuoteDatabase): QuoteDao {
        return database.quoteDao()
    }

    @Provides
    @Singleton
    fun provideQuoteRepository(quoteDao: QuoteDao): QuoteRepository {
        return QuoteRepositoryImpl(quoteDao)
    }

    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager {
        return PreferencesManager(context)
    }
}

