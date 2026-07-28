//package com.thanhthai.deviceagent.deviceinfo
//
//import android.content.Context
//import android.net.ConnectivityManager
//import android.net.NetworkCapabilities
//import java.net.Inet4Address
//import java.net.NetworkInterface
//
//object NetworkInfoProvider {
//
//    /**
//     * IPv4 Address
//     */
//    fun ip(context: Context): String? {
//        return try {
//            val cm = context.getSystemService(
//                Context.CONNECTIVITY_SERVICE
//            ) as ConnectivityManager
//
//            val network = cm.activeNetwork ?: return null
//
//            val capability =
//                cm.getNetworkCapabilities(network)
//                    ?: return null
//
//            if (!capability.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET))
//                return null
//
//            NetworkInterface.getNetworkInterfaces()
//                .toList()
//                .flatMap { it.inetAddresses.toList() }
//                .firstOrNull {
//                    !it.isLoopbackAddress &&
//                            it is Inet4Address
//                }
//                ?.hostAddress
//
//        } catch (e: Exception) {
//
//            null
//
//        }
//
//    }
//
//    /**
//     * MAC Address
//     */
//    fun mac(context: Context): String? {
//
//        return try {
//
//            NetworkInterface
//                .getNetworkInterfaces()
//                .toList()
//                .firstOrNull {
//                    it.name.equals(
//                        "wlan0",
//                        true
//                    )
//                }
//                ?.hardwareAddress
//                ?.joinToString(":") {
//                    "%02X".format(it)
//                }
//
//        } catch (e: Exception) {
//
//            null
//
//        }
//
//    }
//
//}

package com.thanhthai.deviceagent.deviceinfo

import android.content.Context
import android.net.ConnectivityManager
import java.net.Inet4Address
import java.net.NetworkInterface

object NetworkInfoProvider {

    /**
     * Lấy IPv4 của mạng đang hoạt động.
     * Nếu thất bại sẽ duyệt tất cả NetworkInterface.
     */
    fun ip(context: Context): String? {

        // ===== Cách 1: LinkProperties (ưu tiên) =====
        try {
            val cm = context.getSystemService(
                Context.CONNECTIVITY_SERVICE
            ) as ConnectivityManager

            val network = cm.activeNetwork

            if (network != null) {

                val link = cm.getLinkProperties(network)

                val ip = link?.linkAddresses
                    ?.firstOrNull {
                        !it.address.isLoopbackAddress &&
                                it.address is Inet4Address
                    }
                    ?.address
                    ?.hostAddress

                if (!ip.isNullOrBlank()) {
                    return ip
                }
            }

        } catch (_: Exception) {
        }

        // ===== Cách 2: Fallback =====
        return try {

            NetworkInterface.getNetworkInterfaces()
                .toList()
                .flatMap { it.inetAddresses.toList() }
                .firstOrNull {
                    !it.isLoopbackAddress &&
                            it is Inet4Address
                }
                ?.hostAddress

        } catch (_: Exception) {

            null

        }
    }

    /**
     * Lấy MAC Address.
     *
     * Thứ tự ưu tiên:
     * 1. eth0
     * 2. wlan0
     * 3. interface khác
     */
    fun mac(): String? {

        return try {

            val interfaces =
                NetworkInterface.getNetworkInterfaces().toList()

            // ===== eth0 =====
            interfaces.firstOrNull {
                it.name.equals("eth0", true)
            }?.hardwareAddress?.let {

                return it.joinToString(":") { b ->
                    "%02X".format(b)
                }

            }

            // ===== wlan0 =====
            interfaces.firstOrNull {
                it.name.equals("wlan0", true)
            }?.hardwareAddress?.let {

                return it.joinToString(":") { b ->
                    "%02X".format(b)
                }

            }

            // ===== Interface khác =====
            interfaces.firstOrNull {
                !it.isLoopback &&
                        it.hardwareAddress != null &&
                        it.hardwareAddress.isNotEmpty()
            }?.hardwareAddress?.let {

                return it.joinToString(":") { b ->
                    "%02X".format(b)
                }

            }

            null

        } catch (_: Exception) {

            null

        }

    }

}