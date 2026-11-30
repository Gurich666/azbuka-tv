package com.kids.azbuka

import android.app.Application

/**
 * Точка входа приложения. Инициализирует контейнер зависимостей.
 */
class KidsTvApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }

    override fun onTerminate() {
        container.voicePlayer.shutdown()
        super.onTerminate()
    }
}
