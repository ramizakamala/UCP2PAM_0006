package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.DataTernak
import com.example.ternakku.modeldata.PermintaanTernak

interface RepositoryTernak {
    suspend fun getDaftarTernak(): List<DataTernak>
    suspend fun getSatuTernak(id: Int): DataTernak
    suspend fun postTernak(data: PermintaanTernak)
    suspend fun editTernak(id: Int, data: PermintaanTernak)
    suspend fun hapusTernak(id: Int)
}

class JaringanRepositoryTernak(
    private val serviceApiTernak: ServiceApiTernak
) : RepositoryTernak {

    override suspend fun getDaftarTernak(): List<DataTernak> =
        serviceApiTernak.getDaftarTernak().data

    override suspend fun getSatuTernak(id: Int): DataTernak =
        serviceApiTernak.getSatuTernak(id).data
            ?: throw IllegalStateException("Data ternak tidak ditemukan")

    override suspend fun postTernak(data: PermintaanTernak) {
        val respons = serviceApiTernak.postTernak(data)
        if (respons.data == null) {
            throw IllegalStateException(respons.message ?: "Data ternak gagal disimpan")
        }
    }

    override suspend fun editTernak(id: Int, data: PermintaanTernak) {
        val respons = serviceApiTernak.editTernak(id, data)
        if (respons.data == null) {
            throw IllegalStateException(respons.message ?: "Data ternak gagal diperbarui")
        }
    }

    override suspend fun hapusTernak(id: Int) {
        serviceApiTernak.hapusTernak(id)
    }
}
