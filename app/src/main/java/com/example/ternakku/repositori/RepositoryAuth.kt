package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.PermintaanDaftar
import com.example.ternakku.modeldata.PermintaanLogin

interface RepositoryAuth {
    suspend fun login(email: String, password: String)
    suspend fun daftar(username: String, email: String, password: String)
    fun keluar()
    fun punyaSesi(): Boolean
    fun namaPengguna(): String
}

class JaringanRepositoryAuth(
    private val serviceApiTernak: ServiceApiTernak,
    private val penyimpananSesi: PenyimpananSesi
) : RepositoryAuth {

    override suspend fun login(email: String, password: String) {
        val respons = serviceApiTernak.login(PermintaanLogin(email.trim(), password))
        val token = respons.token
            ?: throw IllegalStateException(respons.message ?: "Token tidak diterima dari server")
        penyimpananSesi.simpan(token, respons.user?.username ?: email)
    }

    override suspend fun daftar(username: String, email: String, password: String) {
        serviceApiTernak.daftar(PermintaanDaftar(username.trim(), email.trim(), password))
    }

    override fun keluar() = penyimpananSesi.hapus()

    override fun punyaSesi(): Boolean = penyimpananSesi.adaSesi()

    override fun namaPengguna(): String = penyimpananSesi.username()
}
