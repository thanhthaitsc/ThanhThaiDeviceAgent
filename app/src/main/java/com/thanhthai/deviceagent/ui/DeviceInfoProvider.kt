package com.thanhthai.deviceagent.util

import android.content.Context
import android.os.Build
import android.provider.Settings
import com.thanhthai.deviceagent.model.request.RegisterRequest
import java.util.UUID

class DeviceInfoProvider(
    private val context: Context
) {

    companion object {
        private const val PREF_NAME = "device_agent"
        private const val KEY_DEVICE_UUID = "device_uuid"
    }

    /**
     * Android ID
     */
    fun getAndroidId(): String {
        return Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ANDROID_ID
        ) ?: ""
    }

    /**
     * UUID cố định của Device Agent
     */
    fun getDeviceUuid(): String {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        var uuid = prefs.getString(KEY_DEVICE_UUID, null)

        if (uuid == null) {

            uuid = UUID.randomUUID().toString()

            prefs.edit()
                .putString(KEY_DEVICE_UUID, uuid)
                .apply()
        }

        return uuid
    }

    /**
     * Device Name
     */
    fun getDeviceName(): String {
        return Build.MODEL
    }

    /**
     * Manufacturer
     */
    fun getManufacturer(): String {
        return Build.MANUFACTURER
    }

    /**
     * Model
     */
    fun getModel(): String {
        return Build.MODEL
    }

    /**
     * Android Version
     */
    fun getAndroidVersion(): String {
        return Build.VERSION.RELEASE
    }

    /**
     * Agent Version
     */
    fun getAgentVersion(): String {
        return context.packageManager
            .getPackageInfo(context.packageName, 0)
            .versionName ?: "1.0.0"
    }

    /**
     * Register Request
     */
    fun getRegisterRequest(): RegisterRequest {

        return RegisterRequest(

            android_id = getAndroidId(),

            device_uuid = getDeviceUuid(),

            device_name = getDeviceName(),

            manufacturer = getManufacturer(),

            model = getModel(),

            android_version = getAndroidVersion(),

            agent_version = getAgentVersion()

        )

    }

}