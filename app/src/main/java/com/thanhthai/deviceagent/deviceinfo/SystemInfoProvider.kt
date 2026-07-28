package com.thanhthai.deviceagent.deviceinfo

import android.os.Build
import android.os.SystemClock

object SystemInfoProvider {

    /**
     * Nhà sản xuất
     */
    fun manufacturer(): String =
        Build.MANUFACTURER

    /**
     * Model thiết bị
     */
    fun model(): String =
        Build.MODEL

    /**
     * Phiên bản Android
     */
    fun androidVersion(): String =
        Build.VERSION.RELEASE

    /**
     * SDK Version
     */
    fun sdk(): Int =
        Build.VERSION.SDK_INT

    /**
     * Serial Number
     *
     * Android 10+ thường không cho phép đọc
     * nếu ứng dụng không phải System App.
     */
    fun serial(): String? {

        return try {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Build.getSerial()
            } else {
                @Suppress("DEPRECATION")
                Build.SERIAL
            }

        } catch (_: Exception) {

            null

        }

    }

    /**
     * Uptime của thiết bị
     * (milliseconds kể từ khi boot)
     */
    fun uptime(): Long =
        SystemClock.elapsedRealtime()

}