package com.thanhthai.deviceagent.manager

import android.content.Context
import com.thanhthai.deviceagent.repository.DeviceRepository
import com.thanhthai.deviceagent.util.RegisterRequestFactory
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
        Timber.Forest.i("No token. Register device...")
        val request =
            RegisterRequestFactory(context)
                .create()
        return repository
            .register(request)
            .fold(
                onSuccess = { response ->
                    TokenManager.saveToken(
                        context,
                        response.data.token
                    )
                    Timber.Forest.i("Register success")
                    true
                },
                onFailure = {
                    Timber.Forest.e(it, "Register failed")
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