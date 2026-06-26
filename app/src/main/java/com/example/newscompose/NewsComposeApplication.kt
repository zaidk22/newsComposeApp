package com.example.newscompose

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Main Application class
 * Initializes Hilt dependency injection
 */
@HiltAndroidApp
class NewsComposeApplication : Application()
