package com.thanhthai.deviceagent.model.request

data class RegisterRequest(

    val android_id: String,
    val device_uuid: String,

    val device_name: String,

    val manufacturer: String,

    val model: String,

    val android_version: String,

    val agent_version: String

)