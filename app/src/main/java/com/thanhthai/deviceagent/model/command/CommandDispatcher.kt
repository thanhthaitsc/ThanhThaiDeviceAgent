package com.thanhthai.deviceagent.model.command

import com.thanhthai.deviceagent.command.Command
import com.thanhthai.deviceagent.manager.DeviceManager
import timber.log.Timber

class CommandDispatcher(
    private val deviceManager: DeviceManager,
    private val executor: CommandExecutor
) {



    suspend fun dispatch(command: Command) {

        Timber.i("Dispatch command: ${command.command}")

        val (status, result) = executor.execute(command)

        deviceManager.reportCommand(
            command.id,
            status,
            result
        )

            .onSuccess {
                Timber.i("Command ${command.id} reported: $status")
            }
            .onFailure {
                Timber.e(it, "Report command failed")
            }
    }

}