package com.example.ternakku.apiservice

import com.example.ternakku.repositori.PenyimpananSesi
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val sesi: PenyimpananSesi) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = sesi.token()
        val permintaan = if (token.isNullOrBlank()) {
            chain.request()
        } else {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        }
        return chain.proceed(permintaan)
    }
}
