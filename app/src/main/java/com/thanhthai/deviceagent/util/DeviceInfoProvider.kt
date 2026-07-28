package com.thanhthai.deviceagent.util

import android.content.Context
import com.thanhthai.deviceagent.BuildConfig
import com.thanhthai.deviceagent.deviceinfo.SystemInfoProvider
import com.thanhthai.deviceagent.deviceinfo.NetworkInfoProvider
import com.thanhthai.deviceagent.deviceinfo.DeviceInfoResponse
import com.thanhthai.deviceagent.deviceinfo.RamInfoProvider
import com.thanhthai.deviceagent.deviceinfo.StorageInfoProvider
class DeviceInfoProvider(
    private val context: Context
) {

    fun getInfo(): DeviceInfoResponse {

        return DeviceInfoResponse(

            manufacturer = SystemInfoProvider.manufacturer(),

            model = SystemInfoProvider.model(),

            androidVersion = SystemInfoProvider.androidVersion(),

            sdk = SystemInfoProvider.sdk(),

            serial = SystemInfoProvider.serial(),

            ip = NetworkInfoProvider.ip(context),

            mac = NetworkInfoProvider.mac(),

            ramTotal = RamInfoProvider.total(context),

            ramAvailable = RamInfoProvider.available(context),

            storageTotal = StorageInfoProvider.total(),

            storageAvailable = StorageInfoProvider.available(),

            uptime = SystemInfoProvider.uptime(),

            agentVersion = BuildConfig.VERSION_NAME

        )

    }

}