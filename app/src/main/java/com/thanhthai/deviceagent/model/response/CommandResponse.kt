package com.thanhthai.deviceagent.model.response

import com.google.gson.annotations.SerializedName
import com.thanhthai.deviceagent.command.Command

data class CommandResponse(

    @SerializedName("success")
    val success: Boolean,

    @SerializedName("command")
    val command: Command?

)