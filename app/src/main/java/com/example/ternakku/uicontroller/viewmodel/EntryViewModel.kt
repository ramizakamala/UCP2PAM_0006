package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.apiservice.pesanBaca
import com.example.ternakku.modeldata.PermintaanTernak
import com.example.ternakku.repositori.RepositoryTernak
import kotlinx.coroutines.launch

data class StatusUiForm(
    val memuat: Boolean = false,
    val menyimpan: Boolean = false,
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia",
    val pesanError: String? = null
)

fun StatusUiForm.kePermintaan(): PermintaanTernak = PermintaanTernak(
    nama = nama.trim(),
    jenis = jenis,
    tanggalLahir = tanggalLahir.ifBlank { null },
    harga = harga.toInt(),
    status = status
)

fun StatusUiForm.validasi(): String? = when {
    nama.isBlank() -> "Nama ternak wajib diisi"
    jenis.isBlank() -> "Jenis ternak wajib dipilih"
    harga.toIntOrNull() == null || harga.toInt() <= 0 -> "Harga harus lebih dari 0"
    tanggalLahir.isNotBlank() && !Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(tanggalLahir) ->
        "Tanggal lahir harus berformat YYYY-MM-DD"
    else -> null
}

class EntryViewModel(private val repositoryTernak: RepositoryTernak) : ViewModel() {

    var status: StatusUiForm by mutableStateOf(StatusUiForm())
        private set

    fun ubahNama(nilai: String) {
        status = status.copy(nama = nilai, pesanError = null)
    }

    fun ubahJenis(nilai: String) {
        status = status.copy(jenis = nilai, pesanError = null)
    }

    fun ubahTanggal(nilai: String) {
        status = status.copy(tanggalLahir = nilai.filter { it.isDigit() || it == '-' }.take(10), pesanError = null)
    }

    fun ubahHarga(nilai: String) {
        status = status.copy(harga = nilai.filter { it.isDigit() }, pesanError = null)
    }

    fun ubahStatus(nilai: String) {
        status = status.copy(status = nilai)
    }

    fun simpan(onBerhasil: () -> Unit) {
        val validasi = status.validasi()
        if (validasi != null) {
            status = status.copy(pesanError = validasi)
            return
        }

        val isi = status
        status = status.copy(menyimpan = true, pesanError = null)
        viewModelScope.launch {
            try {
                repositoryTernak.postTernak(isi.kePermintaan())
                status = status.copy(menyimpan = false)
                onBerhasil()
            } catch (error: Exception) {
                status = status.copy(menyimpan = false, pesanError = error.pesanBaca())
            }
        }
    }
}
