package com.thanhthai.deviceagent.manager

import android.content.Context
import com.thanhthai.deviceagent.repository.DeviceRepository
import com.thanhthai.deviceagent.util.DeviceInfoProvider
import com.thanhthai.deviceagent.util.TokenManager
import timber.log.Timber

class DeviceManager(
    private val context: Context
) {

    private val repository = DeviceRepository()

    suspend fun registerIfNeeded(): Boolean {
        if (TokenManager.hasToken(context)) {
            return true
        }
        Timber.i("No token. Register device...")
        val request =
            DeviceInfoProvider(context)
                .getRegisterRequest()
        return repository
            .register(request)
            .fold(
                onSuccess = { response ->
                    TokenManager.saveToken(
                        context,
                        response.data.token
                    )
                    Timber.i("Register success")
                    true
                },
                onFailure = {
                    Timber.e(it, "Register failed")
                    false
                }
            )
    }

    suspend fun heartbeat() =
        repository.heartbeat()

    suspend fun getNextCommand() =
        repository.getNextCommand()

    suspend fun reportCommand(
        commandId: Int,
        status: String,
        result: String
    ) = repository.reportCommand(
        commandId,
        status,
        result
    )
}