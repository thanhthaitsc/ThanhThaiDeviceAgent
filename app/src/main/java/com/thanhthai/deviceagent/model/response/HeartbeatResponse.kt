package com.thanhthai.deviceagent.model.response

data class HeartbeatResponse(

    val success: Boolean,

    val data: HeartbeatData

)

data class HeartbeatData(

    val device_uuid: String,

    val server_time: String,

    val next_heartbeat: Int

)