package com.sisnom.data.api

import android.content.Context
import com.sisnom.data.local.PreferencesManager
import okhttp3.Interceptor
import okhttp3.Response

class AuthTokenInterceptor(private val context: Context) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val prefs = PreferencesManager(context)
        val token = prefs.getToken()

        val originalRequest = chain.request()

        val requestBuilder = originalRequest.newBuilder()
        if (!token.isNullOrEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }

        val request = requestBuilder.build()
        return chain.proceed(request)
    }
}

class ErrorHandlingInterceptor(private val context: Context) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())

        if (response.code == 401) {
            // Token inválido o expirado
            PreferencesManager(context).clearAllData()
            // Aquí podrías enviar al usuario al login
        }

        return response
    }
}
