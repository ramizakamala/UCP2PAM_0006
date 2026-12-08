package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.apiservice.pesanBaca
import com.example.ternakku.modeldata.DataTernak
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch

data class StatusUiDetail(
    val memuat: Boolean = true,
    val ternak: DataTernak? = null,
    val pesanError: String? = null,
    val sedangHapus: Boolean = false
)

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryTernak: RepositoryTernak
) : ViewModel() {

    private val idTernak: Int = checkNotNull(savedStateHandle[DestinasiDetail.idTernakArg])

    var status: StatusUiDetail by mutableStateOf(StatusUiDetail())
        private set

    fun muat() {
        status = status.copy(memuat = true, pesanError = null)
        viewModelScope.launch {
            status = try {
                status.copy(memuat = false, ternak = repositoryTernak.getSatuTernak(idTernak))
            } catch (error: Exception) {
                status.copy(memuat = false, pesanError = error.pesanBaca())
            }
        }
    }

    fun hapus(onBerhasil: () -> Unit) {
        status = status.copy(sedangHapus = true, pesanError = null)
        viewModelScope.launch {
            try {
                repositoryTernak.hapusTernak(idTernak)
                status = status.copy(sedangHapus = false)
                onBerhasil()
            } catch (error: Exception) {
                status = status.copy(sedangHapus = false, pesanError = error.pesanBaca())
            }
        }
    }
}
