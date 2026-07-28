package com.thanhthai.deviceagent.util

import android.content.Context
import android.os.Build
import android.provider.Settings
import com.thanhthai.deviceagent.BuildConfig
import com.thanhthai.deviceagent.model.request.RegisterRequest
import java.util.UUID

class RegisterRequestFactory(
    private val context: Context
) {

    companion object {

        private const val PREF_NAME = "device_agent"

        private const val KEY_DEVICE_UUID = "device_uuid"
    }

    fun create(): RegisterRequest {

        return RegisterRequest(

            android_id = getAndroidId(),

            device_uuid = getDeviceUuid(),

            device_name = Build.MODEL,

            manufacturer = Build.MANUFACTURER,

            model = Build.MODEL,

            android_version = Build.VERSION.RELEASE,

            agent_version = BuildConfig.VERSION_NAME

        )
    }

    private fun getAndroidId(): String {

        return Settings.Secure.getString(

            context.contentResolver,

            Settings.Secure.ANDROID_ID

        ) ?: ""
    }

    private fun getDeviceUuid(): String {

        val prefs = context.getSharedPreferences(

            PREF_NAME,

            Context.MODE_PRIVATE

        )

        var uuid = prefs.getString(

            KEY_DEVICE_UUID,

            null

        )

        if (uuid == null) {

            uuid = UUID.randomUUID().toString()

            prefs.edit()

                .putString(KEY_DEVICE_UUID, uuid)

                .apply()
        }

        return uuid
    }
}