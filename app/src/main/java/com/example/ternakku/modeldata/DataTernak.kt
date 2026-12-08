package com.example.ternakku.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataTernak(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Int = 0,
    val status: String = "tersedia"
)

@Serializable
data class PermintaanTernak(
    val nama: String,
    val jenis: String,
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)

@Serializable
data class ResponsDaftarTernak(
    val success: Boolean? = null,
    val message: String? = null,
    val data: List<DataTernak> = emptyList()
)

@Serializable
data class ResponsTernak(
    val success: Boolean? = null,
    val message: String? = null,
    val data: DataTernak? = null
)

@Serializable
data class ResponsPesan(
    val success: Boolean? = null,
    val message: String? = null
)
