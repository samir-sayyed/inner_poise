package com.sam.innerpoise.presentation.quotes.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sam.innerpoise.R
import com.sam.innerpoise.domain.model.Quote
import com.sam.innerpoise.ui.theme.InnerPoiseTheme

/**
 * Quote card component that displays a quote with decorative elements and animations.
 *
 * @param quote The quote to display
 * @param onFavoriteClick Callback when the favorite button is clicked
 * @param modifier Optional modifier for the card
 */
@Composable
fun QuoteCard(
    quote: Quote,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        // Wallpaper background image
        if (quote.wallpaperResId != 0) {
            Image(
                painter = painterResource(id = quote.wallpaperResId),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Dark overlay for better text readability
            Box(
                modifier = Modifier
                    .fillMaxSize()
            )
        } else {
            // Fallback gradient background if no wallpaper
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.surface,
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f),
                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.1f),
                                MaterialTheme.colorScheme.surface
                            )
                        )
                    )
            )
        }
    }
}

// Preview functions
@Preview(name = "Quote Card - Light", showBackground = true)
@Composable
fun QuoteCardPreviewLight() {
    InnerPoiseTheme(darkTheme = false) {
        QuoteCard(
            quote = Quote(
                id = 1,
                text = "Stay in control, not in emotion.",
                isFavorite = false,
                order = 0,
                wallpaperResId = R.drawable.wallpaper_1761987943181
            ),
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Quote Card - Dark", showBackground = true)
@Composable
fun QuoteCardPreviewDark() {
    InnerPoiseTheme(darkTheme = true) {
        QuoteCard(
            quote = Quote(
                id = 2,
                text = "Breathe. Detach. Refocus.",
                isFavorite = false,
                order = 0,
                wallpaperResId = R.drawable.wallpaper_1761988077048
            ),
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Quote Card - Favorited", showBackground = true)
@Composable
fun QuoteCardPreviewFavorited() {
    InnerPoiseTheme(darkTheme = false) {
        QuoteCard(
            quote = Quote(
                id = 3,
                text = "Nothing is worth your peace.",
                isFavorite = true,
                order = 0,
                wallpaperResId = R.drawable.wallpaper_1761988186749
            ),
            onFavoriteClick = {}
        )
    }
}

@Preview(name = "Quote Card - Long Text", showBackground = true)
@Composable
fun QuoteCardPreviewLongText() {
    InnerPoiseTheme(darkTheme = false) {
        QuoteCard(
            quote = Quote(
                id = 4,
                text = "Temporary feelings don't deserve permanent damage.",
                isFavorite = false,
                order = 0,
                wallpaperResId = R.drawable.wallpaper_1761988215499
            ),
            onFavoriteClick = {}
        )
    }
}

