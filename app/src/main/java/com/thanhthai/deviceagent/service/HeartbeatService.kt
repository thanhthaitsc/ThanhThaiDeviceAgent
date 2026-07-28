package com.thanhthai.deviceagent.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.thanhthai.deviceagent.R
import com.thanhthai.deviceagent.model.command.CommandDispatcher
import com.thanhthai.deviceagent.model.command.CommandExecutor
import com.thanhthai.deviceagent.manager.DeviceManager
import com.thanhthai.deviceagent.util.NetworkUtil
import kotlinx.coroutines.*
import timber.log.Timber


class HeartbeatService : Service() {
    companion object {

        @Volatile
        var isRunning = false
        private const val CHANNEL_ID = "heartbeat_channel"
        private const val CHANNEL_NAME = "Heartbeat Service"
        private const val NOTIFICATION_ID = 1001

        private const val DEFAULT_INTERVAL = 60_000L
        private const val RETRY_INTERVAL = 10_000L
        private const val NO_TOKEN_INTERVAL = 30_000L
    }
    private val serviceScope = CoroutineScope(
        SupervisorJob() + Dispatchers.IO
    )

    private var heartbeatInterval = DEFAULT_INTERVAL
    private lateinit var deviceManager: DeviceManager
    private lateinit var dispatcher: CommandDispatcher

    override fun onCreate() {
        super.onCreate()
        isRunning = true
        deviceManager = DeviceManager(this)
        dispatcher = CommandDispatcher(
            deviceManager,
            CommandExecutor(this)
        )
        createNotificationChannel()

        startForeground(
            NOTIFICATION_ID,
            createNotification()
        )
        startHeartbeatLoop()
        Timber.i("HeartbeatService started")
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        Timber.i("HeartbeatService onStartCommand")

        return START_STICKY
    }
    private fun startHeartbeatLoop() {
        serviceScope.launch {
            while (isActive) {
            //kiem tra token

                if (!deviceManager.registerIfNeeded()) {
                    delay(NO_TOKEN_INTERVAL)
                    continue
                }
            //kiem tra ket noi mang
                if (!NetworkUtil.isConnected(this@HeartbeatService)) {
                    Timber.w("No Internet connection")
                    delay(RETRY_INTERVAL)
                    continue
                }
                sendHeartbeat()
                delay(heartbeatInterval)
            }
        }
    }
    //gui heartbeat
//    private suspend fun sendHeartbeat() {
//        deviceManager
//            .heartbeat()
//            .onSuccess { response ->
//                heartbeatInterval = maxOf(
//                    response.data.next_heartbeat * 1000L, RETRY_INTERVAL
//                )
//                Timber.i(
//                    "Heartbeat success, next = ${response.data.next_heartbeat}s"
//                )
//            }
//            .onFailure { e ->
//                if (e is CancellationException) {
//                    return@onFailure
//                }
//                Timber.e(e, "Heartbeat failed")
//                heartbeatInterval = RETRY_INTERVAL
//            }
//    }
    private suspend fun sendHeartbeat() {
        deviceManager
            .heartbeat()
            .onSuccess { response ->
                heartbeatInterval = maxOf(
                    response.data.next_heartbeat * 1000L,
                    RETRY_INTERVAL
                )
                Timber.i(
                    "Heartbeat success, next = ${response.data.next_heartbeat}s"
                )
                // Sau heartbeat thành công
                checkCommand()
            }
            .onFailure { e ->
                if (e is CancellationException)
                    return@onFailure
                Timber.e(e)
                heartbeatInterval = RETRY_INTERVAL
            }
    }

    private suspend fun checkCommand() {
        deviceManager
            .getNextCommand()
            .onSuccess { response ->
                val command = response.command
                if (command == null) {
                    Timber.d("No pending command")
                    return@onSuccess
                }
                Timber.i(
                    "Receive command : ${command.command} (id=${command.id})"
                )
                dispatcher.dispatch(command)
                // Sprint 5.2.2:
                // Chỉ log, chưa thực thi.
            }
            .onFailure {
                Timber.e(it, "Get command failed")
            }
    }

    override fun onDestroy() {
        isRunning = false

        serviceScope.cancel()
        stopForeground(STOP_FOREGROUND_REMOVE)
        Timber.i("HeartbeatService stopped")
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(
            this,
            CHANNEL_ID
        )
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("ThanhThai Device Agent")
            .setContentText("Device monitoring is running")
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setOngoing(true)
            .build()

    }
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_LOW
            )
            channel.description =
                "Foreground heartbeat service"
            val manager =
                getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}