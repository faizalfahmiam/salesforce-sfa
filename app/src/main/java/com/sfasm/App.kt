package com.sfasm

import android.app.Application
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

}