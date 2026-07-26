package com.thanhthai.deviceagent.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

object NetworkUtil {

    fun isConnected(
        context: Context
    ): Boolean {

        val cm =
            context.getSystemService(
                ConnectivityManager::class.java
            )

        val network =
            cm.activeNetwork ?: return false

        val capability =
            cm.getNetworkCapabilities(network)
                ?: return false

        return capability.hasCapability(
            NetworkCapabilities.NET_CAPABILITY_INTERNET
        )
    }

}