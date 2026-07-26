package com.thanhthai.deviceagent.util

import android.content.Context

object TokenManager {
    private const val PREF_NAME = "device_agent"
    private const val KEY_TOKEN = "jwt_token"
    private fun prefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveToken(context: Context, token: String) {
        prefs(context)
            .edit()
            .putString(KEY_TOKEN, token)
            .apply()
    }

    fun getToken(context: Context): String? {
        return prefs(context).getString(KEY_TOKEN, null)
    }

    fun hasToken(context: Context): Boolean {
        return !getToken(context).isNullOrBlank()
    }

    fun clearToken(context: Context) {
        prefs(context)
            .edit()
            .remove(KEY_TOKEN)
            .apply()
    }
}