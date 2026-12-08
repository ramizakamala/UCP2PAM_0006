package com.example.ternakku.uicontroller.viewmodel

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.R
import com.example.ternakku.apiservice.pesanBaca
import com.example.ternakku.modeldata.DataTernak
import com.example.ternakku.repositori.RepositoryAuth
import com.example.ternakku.repositori.RepositoryTernak
import kotlinx.coroutines.launch

enum class FilterStatus(@StringRes val labelRes: Int) {
    SEMUA(R.string.filter_semua),
    TERSEDIA(R.string.filter_tersedia),
    TERJUAL(R.string.filter_terjual)
}

data class StatusUiHome(
    val memuat: Boolean = true,
    val daftar: List<DataTernak> = emptyList(),
    val kataKunci: String = "",
    val filter: FilterStatus = FilterStatus.SEMUA,
    val pesanError: String? = null,
    val namaPengguna: String = ""
) {
    val tampil: List<DataTernak>
        get() = daftar.filter { ternak ->
            val cocokKata = kataKunci.isBlank() ||
                ternak.nama.contains(kataKunci, ignoreCase = true) ||
                ternak.jenis.contains(kataKunci, ignoreCase = true)
            val cocokFilter = when (filter) {
                FilterStatus.SEMUA -> true
                FilterStatus.TERSEDIA -> ternak.status == "tersedia"
                FilterStatus.TERJUAL -> ternak.status == "terjual"
            }
            cocokKata && cocokFilter
        }

    val jumlahTersedia: Int get() = daftar.count { it.status == "tersedia" }
}

class HomeViewModel(
    private val repositoryTernak: RepositoryTernak,
    private val repositoryAuth: RepositoryAuth
) : ViewModel() {

    var status: StatusUiHome by mutableStateOf(StatusUiHome())
        private set

    fun muat() {
        status = status.copy(memuat = true, pesanError = null, namaPengguna = repositoryAuth.namaPengguna())
        viewModelScope.launch {
            status = try {
                status.copy(memuat = false, daftar = repositoryTernak.getDaftarTernak())
            } catch (error: Exception) {
                status.copy(memuat = false, pesanError = error.pesanBaca())
            }
        }
    }

    fun ubahKataKunci(nilai: String) {
        status = status.copy(kataKunci = nilai)
    }

    fun ubahFilter(nilai: FilterStatus) {
        status = status.copy(filter = nilai)
    }

    fun keluar() = repositoryAuth.keluar()
}
