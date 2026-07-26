package com.thanhthai.deviceagent.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.thanhthai.deviceagent.service.HeartbeatService
import timber.log.Timber

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        when (intent.action) {

            Intent.ACTION_BOOT_COMPLETED,

            Intent.ACTION_LOCKED_BOOT_COMPLETED,

            Intent.ACTION_MY_PACKAGE_REPLACED -> {

                Timber.i("Boot completed")

                if (!HeartbeatService.isRunning) {

                    val serviceIntent =
                        Intent(
                            context,
                            HeartbeatService::class.java
                        )

                    ContextCompat.startForegroundService(
                        context,
                        serviceIntent
                    )

                    Timber.i("HeartbeatService started by BootReceiver")
                }
            }
        }
    }
}