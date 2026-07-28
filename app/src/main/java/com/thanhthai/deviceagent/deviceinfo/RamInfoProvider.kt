package com.thanhthai.deviceagent.deviceinfo

import android.app.ActivityManager
import android.content.Context

object RamInfoProvider {

    /**
     * Tổng dung lượng RAM (bytes)
     */
    fun total(context: Context): Long {

        val activityManager =
            context.getSystemService(
                Context.ACTIVITY_SERVICE
            ) as ActivityManager

        val memoryInfo = ActivityManager.MemoryInfo()

        activityManager.getMemoryInfo(memoryInfo)

        return memoryInfo.totalMem
    }

    /**
     * RAM còn trống (bytes)
     */
    fun available(context: Context): Long {

        val activityManager =
            context.getSystemService(
                Context.ACTIVITY_SERVICE
            ) as ActivityManager

        val memoryInfo = ActivityManager.MemoryInfo()

        activityManager.getMemoryInfo(memoryInfo)

        return memoryInfo.availMem
    }

    /**
     * RAM đang sử dụng (bytes)
     */
    fun used(context: Context): Long {

        val activityManager =
            context.getSystemService(
                Context.ACTIVITY_SERVICE
            ) as ActivityManager

        val memoryInfo = ActivityManager.MemoryInfo()

        activityManager.getMemoryInfo(memoryInfo)

        return memoryInfo.totalMem - memoryInfo.availMem
    }

    /**
     * Phần trăm RAM sử dụng
     */
    fun usagePercent(context: Context): Int {

        val total = total(context)

        if (total == 0L) return 0

        val used = used(context)

        return ((used * 100) / total).toInt()
    }

}