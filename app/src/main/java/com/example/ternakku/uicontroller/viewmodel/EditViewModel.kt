package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.apiservice.pesanBaca
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryTernak: RepositoryTernak
) : ViewModel() {

    private val idTernak: Int = checkNotNull(savedStateHandle[DestinasiEdit.idTernakArg])

    var status: StatusUiForm by mutableStateOf(StatusUiForm(memuat = true))
        private set

    fun muat() {
        status = status.copy(memuat = true, pesanError = null)
        viewModelScope.launch {
            try {
                val ternak = repositoryTernak.getSatuTernak(idTernak)
                status = status.copy(
                    memuat = false,
                    nama = ternak.nama,
                    jenis = ternak.jenis,
                    tanggalLahir = ternak.tanggalLahir.orEmpty(),
                    harga = ternak.harga.toString(),
                    status = ternak.status
                )
            } catch (error: Exception) {
                status = status.copy(memuat = false, pesanError = error.pesanBaca())
            }
        }
    }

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
                repositoryTernak.editTernak(idTernak, isi.kePermintaan())
                status = status.copy(menyimpan = false)
                onBerhasil()
            } catch (error: Exception) {
                status = status.copy(menyimpan = false, pesanError = error.pesanBaca())
            }
        }
    }
}
