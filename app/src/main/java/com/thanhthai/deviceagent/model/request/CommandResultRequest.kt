package com.thanhthai.deviceagent.model.request

import com.google.gson.annotations.SerializedName

data class CommandResultRequest(

    @SerializedName("command_id")
    val commandId: Int,

    @SerializedName("status")
    val status: String,

    @SerializedName("result")
    val result: String

)