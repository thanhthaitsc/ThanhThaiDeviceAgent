package com.thanhthai.deviceagent.repository

import com.thanhthai.deviceagent.api.ApiClient
import com.thanhthai.deviceagent.model.request.RegisterRequest
import com.thanhthai.deviceagent.model.response.Device
import com.thanhthai.deviceagent.model.response.HeartbeatResponse
import com.thanhthai.deviceagent.model.response.RegisterResponse

class DeviceRepository {
    suspend fun register(
        request: RegisterRequest
    ): Result<RegisterResponse> {

        return try {

            val response = ApiClient.service.register(request)

            if (!response.success) {
                return Result.failure(
                    Exception(response.message)
                )
            }

            Result.success(response)

        } catch (e: Exception) {

            Result.failure(e)

        }
    }

    suspend fun heartbeat(): Result<HeartbeatResponse> {

        return try {

            Result.success(
                ApiClient.service.heartbeat()
            )

        } catch (e: Exception) {

            Result.failure(e)

        }
    }

    suspend fun getDevices(): Result<List<Device>> {

        return try {

            val response =
                ApiClient.service.getDevices()

            Result.success(response.data)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }
}