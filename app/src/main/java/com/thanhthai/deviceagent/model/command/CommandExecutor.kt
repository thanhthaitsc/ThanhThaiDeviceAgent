package com.thanhthai.deviceagent.command

import android.content.Context
import timber.log.Timber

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