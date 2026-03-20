package com.dynamic.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class DynamicApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize logging, etc.
    }
}
