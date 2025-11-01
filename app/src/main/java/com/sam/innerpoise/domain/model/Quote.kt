package com.sam.innerpoise.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Quote entity representing a motivational quote in the database.
 *
 * @property id Unique identifier for the quote
 * @property text The quote text content
 * @property isFavorite Whether the quote is marked as favorite
 * @property order Display order for shuffling
 * @property wallpaperResId Resource ID of the wallpaper image
 */
@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val text: String,
    val isFavorite: Boolean = false,
    val order: Int = 0,
    val wallpaperResId: Int = 0
)

