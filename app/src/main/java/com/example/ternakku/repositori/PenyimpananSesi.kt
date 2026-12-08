package com.example.ternakku.repositori

import android.content.Context

class PenyimpananSesi(context: Context) {

    private val preferensi = context.getSharedPreferences("sesi_ternakku", Context.MODE_PRIVATE)

    fun token(): String? = preferensi.getString("token", null)

    fun username(): String = preferensi.getString("username", "").orEmpty()

    fun adaSesi(): Boolean = !token().isNullOrBlank()

    fun simpan(token: String, username: String) {
        preferensi.edit().putString("token", token).putString("username", username).apply()
    }

    fun hapus() {
        preferensi.edit().clear().apply()
    }
}
