package com.thanhthai.deviceagent.api

import com.thanhthai.deviceagent.model.request.RegisterRequest
import com.thanhthai.deviceagent.model.request.CommandResultRequest
import com.thanhthai.deviceagent.model.response.ApiResponse
import com.thanhthai.deviceagent.model.response.CommandResponse
import com.thanhthai.deviceagent.model.response.DeviceResponse
import com.thanhthai.deviceagent.model.response.HeartbeatResponse
import com.thanhthai.deviceagent.model.response.RegisterResponse

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("api/devices/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): RegisterResponse

    @POST("api/devices/heartbeat")
    suspend fun heartbeat(): HeartbeatResponse

    @GET("api/devices")
    suspend fun getDevices(): DeviceResponse

    @GET("api/devices/commands")
    suspend fun getNextCommand(): CommandResponse

    @POST("api/devices/commands/result")
    suspend fun reportCommand(
        @Body request: CommandResultRequest
    ): ApiResponse
}