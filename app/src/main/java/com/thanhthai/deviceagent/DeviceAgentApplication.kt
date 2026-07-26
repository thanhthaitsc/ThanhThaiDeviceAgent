package com.thanhthai.deviceagent

import android.app.Application
import com.thanhthai.deviceagent.api.ApiClient
import timber.log.Timber

class DeviceAgentApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        Timber.plant(Timber.DebugTree())

        ApiClient.init(
            applicationContext,
            "http://10.10.97.28:3000/"
        )
    }
}