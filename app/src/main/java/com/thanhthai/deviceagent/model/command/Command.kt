package com.thanhthai.deviceagent.command

import com.google.gson.annotations.SerializedName

data class Command(

    @SerializedName("id")
    val id: Int,

    @SerializedName("command")
    val command: String,

    @SerializedName("payload")
    val payload: Map<String, Any>?

)