package com.sam.innerpoise

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for InnerPoise mindfulness app.
 * Annotated with @HiltAndroidApp to enable Hilt dependency injection.
 */
@HiltAndroidApp
class InnerPoiseApplication : Application()

