package com.thanhthai.deviceagent.model.command

import android.content.Context
import timber.log.Timber
import com.google.gson.Gson
import com.thanhthai.deviceagent.command.Command
import com.thanhthai.deviceagent.util.DeviceInfoProvider
class CommandExecutor(
    private val context: Context
) {
    suspend fun execute(command: Command): Pair<String, String> {
        return try {
            when (command.command) {
                CommandType.PING -> {
                    Timber.i("Executing PING")
                    Pair(
                        CommandStatus.SUCCESS,
                        "PONG"
                    )
                }
                CommandType.GET_DEVICE_INFO -> {

                    val info =
                        DeviceInfoProvider(context)
                            .getInfo()

                    Pair(
                        CommandStatus.SUCCESS,
                        Gson().toJson(info)
                    )
                }
                else -> {
                    Pair(
                        CommandStatus.FAILED,
                        "Unsupported command: ${command.command}"
                    )
                }
            }
        } catch (e: Exception) {
            Pair(
                CommandStatus.FAILED,
                e.message ?: "Unknown error"
            )
        }
    }
}