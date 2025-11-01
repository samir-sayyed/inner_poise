package com.sam.innerpoise.presentation.quotes

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.VibrationEffect
import android.os.VibratorManager
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sam.innerpoise.presentation.quotes.components.QuoteCard
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.sqrt

/**
 * Main quote carousel screen.
 * Displays quotes in a full-screen swipeable pager with auto-advance and shake-to-refresh.
 */
@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun QuotesScreen(
    onNavigateToFavorites: () -> Unit,
    onNavigateToSettings: () -> Unit,
    viewModel: QuoteViewModel = hiltViewModel()
) {
    val quotes by viewModel.quotes.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val autoAdvanceEnabled by viewModel.autoAdvanceEnabled.collectAsStateWithLifecycle()
    val autoAdvanceInterval by viewModel.autoAdvanceInterval.collectAsStateWithLifecycle()
    val hapticFeedbackEnabled by viewModel.hapticFeedbackEnabled.collectAsStateWithLifecycle()
    val shakeToRefreshEnabled by viewModel.shakeToRefreshEnabled.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val pagerState = rememberPagerState(pageCount = { quotes.size })
    val scope = rememberCoroutineScope()

    // Shake detection
    DisposableEffect(shakeToRefreshEnabled) {
        if (!shakeToRefreshEnabled) {
            onDispose { }
        } else {
            val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
            val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

            var lastShakeTime = 0L
            val shakeThreshold = 15f

            val listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent?) {
                    event?.let {
                        val x = it.values[0]
                        val y = it.values[1]
                        val z = it.values[2]

                        val acceleration = sqrt(x * x + y * y + z * z) - SensorManager.GRAVITY_EARTH

                        if (acceleration > shakeThreshold) {
                            val currentTime = System.currentTimeMillis()
                            if (currentTime - lastShakeTime > 1000) {
                                lastShakeTime = currentTime
                                viewModel.shuffleQuotes()
                                scope.launch {
                                    pagerState.scrollToPage(0)
                                }
                            }
                        }
                    }
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
            }

            sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_NORMAL)

            onDispose {
                sensorManager.unregisterListener(listener)
            }
        }
    }

    // Auto-advance functionality
    LaunchedEffect(autoAdvanceEnabled, autoAdvanceInterval, pagerState.currentPage, quotes.size) {
        if (autoAdvanceEnabled && quotes.isNotEmpty()) {
            while (true) {
                delay(autoAdvanceInterval * 1000L)
                val nextPage = (pagerState.currentPage + 1) % quotes.size
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Content behind top bar
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                quotes.isEmpty() -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.FormatQuote,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No quotes available",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
                else -> {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize()
                    ) { page ->
                        val quote = quotes[page]
                        QuoteCard(
                            quote = quote,
                            onFavoriteClick = {
                                viewModel.toggleFavorite(quote.id)
                                if (hapticFeedbackEnabled) {
                                    performHapticFeedback(context)
                                }
                            }
                        )
                    }

                    // Enhanced page indicator
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 24.dp)
                            .background(
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(minOf(quotes.size, 7)) { index ->
                            val actualIndex = when {
                                quotes.size <= 7 -> index
                                pagerState.currentPage < 3 -> index
                                pagerState.currentPage >= quotes.size - 3 -> quotes.size - 7 + index
                                else -> pagerState.currentPage - 3 + index
                            }

                            val isCurrentPage = actualIndex == pagerState.currentPage
                            val size by animateDpAsState(
                                targetValue = if (isCurrentPage) 10.dp else 6.dp,
                                label = "indicator_size"
                            )
                            val width by animateDpAsState(
                                targetValue = if (isCurrentPage) 24.dp else 6.dp,
                                label = "indicator_width"
                            )

                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 3.dp)
                                    .width(width)
                                    .height(size)
                                    .clip(RoundedCornerShape(size / 2))
                                    .background(
                                        if (isCurrentPage)
                                            MaterialTheme.colorScheme.primary
                                        else
                                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                                    )
                            )
                        }
                    }
                }
            }
        }

        // Transparent TopAppBar overlay
        TopAppBar(
            title = {
                Text(
                    "Inner Poise",
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    color = Color.White
                )
            },
            actions = {
                IconButton(onClick = {
                    viewModel.shuffleQuotes()
                    scope.launch { pagerState.scrollToPage(0) }
                }) {
                    Icon(
                        Icons.Default.Refresh,
                        contentDescription = "Shuffle quotes",
                        tint = Color.White
                    )
                }
                IconButton(onClick = onNavigateToFavorites) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = "Favorites",
                        tint = Color.White
                    )
                }
                IconButton(onClick = onNavigateToSettings) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black.copy(alpha = 0.3f),
                titleContentColor = Color.White
            )
        )
    }
}

private fun performHapticFeedback(context: Context) {
    val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
    val vibrator = vibratorManager.defaultVibrator
    vibrator.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
}

