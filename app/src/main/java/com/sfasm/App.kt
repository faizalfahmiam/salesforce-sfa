package com.sfasm

import android.app.Application
import android.content.Context
import android.content.Intent
import com.sfasm.service.LocationService

class App : Application() {
    companion object {
        private var App: App? = null
        val instance: App
            get() {
                if (App == null) {
                    App = App()
                }
                return App!!
            }
    }

    override fun onCreate() {
        super.onCreate()
        App = this
    }

    override fun onTerminate() {
        super.onTerminate()
        stopLocationService(this)
    }
    fun stopLocationService(context: Context) {
        val stopIntent = Intent(this, LocationService::class.java)
        stopIntent.setAction("ACTION_STOP_FOREGROUND_SERVICE")
        startService(stopIntent)
    }
}