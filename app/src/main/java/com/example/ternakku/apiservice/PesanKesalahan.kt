package com.example.ternakku.apiservice

import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

fun Throwable.pesanBaca(): String = when (this) {
    is HttpException -> pesanDariServer(this)
    is IOException -> "Tidak dapat terhubung ke server. Pastikan backend berjalan."
    else -> message ?: "Terjadi kesalahan yang tidak diketahui"
}

private fun pesanDariServer(error: HttpException): String {
    val isi = runCatching { error.response()?.errorBody()?.string() }.getOrNull()
    val pesan = runCatching { JSONObject(isi.orEmpty()).optString("message") }.getOrNull()
    return if (pesan.isNullOrBlank()) "Permintaan ditolak server (${error.code()})" else pesan
}
