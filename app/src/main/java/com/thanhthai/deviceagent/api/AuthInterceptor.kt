package com.thanhthai.deviceagent.api

import android.content.Context
import com.thanhthai.deviceagent.util.TokenManager
import okhttp3.Interceptor
import okhttp3.Response
import timber.log.Timber
class AuthInterceptor(
    private val context: Context
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val builder = chain.request().newBuilder()

//        TokenManager.getToken(context)?.let {
//
//            builder.addHeader(
//                "Authorization",
//                "Bearer $it"
//            )
//
//        }
//
//        return chain.proceed(builder.build())

        // Thêm JWT nếu có
        TokenManager.getToken(context)?.let { token ->

            builder.addHeader(
                "Authorization",
                "Bearer $token"
            )

        }

        val request = builder.build()

        val response = chain.proceed(request)

        // Token hết hạn hoặc không hợp lệ
        if (response.code == 401) {

            Timber.w("Unauthorized (401). Clear token.")

            TokenManager.clearToken(context)

        }

        return response

    }

}