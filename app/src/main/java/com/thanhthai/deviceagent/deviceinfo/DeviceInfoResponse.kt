package com.thanhthai.deviceagent.deviceinfo

data class DeviceInfoResponse(
    val manufacturer: String,
    val model: String,
    val androidVersion: String,
    val sdk: Int,
    val serial: String?,
    val ip: String?,
    val mac: String?,
    val ramTotal: Long,
    val ramAvailable: Long,
    val storageTotal: Long,
    val storageAvailable: Long,
    val uptime: Long,
    val agentVersion: String
)