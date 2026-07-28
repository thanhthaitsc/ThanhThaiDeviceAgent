package com.thanhthai.deviceagent.deviceinfo

import android.os.Environment
import android.os.StatFs

object StorageInfoProvider {

    /**
     * Tổng dung lượng bộ nhớ trong
     */
    fun total(): Long {

        val stat = StatFs(
            Environment
                .getDataDirectory()
                .absolutePath
        )

        return stat.totalBytes
    }

    /**
     * Dung lượng còn trống
     */
    fun available(): Long {

        val stat = StatFs(
            Environment
                .getDataDirectory()
                .absolutePath
        )

        return stat.availableBytes
    }

    /**
     * Dung lượng đã sử dụng
     */
    fun used(): Long {

        return total() - available()

    }

    /**
     * Phần trăm sử dụng
     */
    fun usagePercent(): Int {

        val total = total()

        if (total == 0L)
            return 0

        return ((used() * 100) / total).toInt()

    }

}