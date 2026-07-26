package com.thanhthai.deviceagent.model.response

data class DeviceResponse(

    val success: Boolean,

    val data: List<Device>

)

data class Device(

    val device_id: Int,

    val device_uuid: String,

    val device_name: String,

    val manufacturer: String,

    val model: String,

    val android_version: String,

    val agent_version: String,

    val last_ip: String?,

    val heartbeat_count: Int,

    val last_seen: String?,

    val status: String

)