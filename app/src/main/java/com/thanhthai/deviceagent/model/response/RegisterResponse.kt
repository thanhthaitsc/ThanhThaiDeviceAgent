package com.thanhthai.deviceagent.model.response

data class RegisterResponse(

    val success: Boolean,
    val message: String,
    val data: RegisterData

)

data class RegisterData(

    val device_id: Int,

    val token: String

)