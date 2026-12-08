package com.example.ternakku.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.apiservice.pesanBaca
import com.example.ternakku.repositori.RepositoryAuth
import kotlinx.coroutines.launch

enum class ModeLogin { MASUK, DAFTAR }

data class StatusUiLogin(
    val mode: ModeLogin = ModeLogin.MASUK,
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val sedangProses: Boolean = false,
    val pesanError: String? = null,
    val pesanInfo: String? = null
)

class LoginViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {

    var status: StatusUiLogin by mutableStateOf(StatusUiLogin())
        private set

    fun ubahUsername(nilai: String) {
        status = status.copy(username = nilai, pesanError = null)
    }

    fun ubahEmail(nilai: String) {
        status = status.copy(email = nilai, pesanError = null)
    }

    fun ubahPassword(nilai: String) {
        status = status.copy(password = nilai, pesanError = null)
    }

    fun gantiMode() {
        status = status.copy(
            mode = if (status.mode == ModeLogin.MASUK) ModeLogin.DAFTAR else ModeLogin.MASUK,
            pesanError = null,
            pesanInfo = null
        )
    }

    fun kirim(onBerhasil: () -> Unit) {
        val isi = status
        val validasi = when {
            isi.mode == ModeLogin.DAFTAR && isi.username.isBlank() -> "Username wajib diisi"
            isi.email.isBlank() -> "Email wajib diisi"
            !isi.email.contains("@") -> "Format email tidak valid"
            isi.password.length < 6 -> "Password minimal 6 karakter"
            else -> null
        }

        if (validasi != null) {
            status = status.copy(pesanError = validasi)
            return
        }

        status = status.copy(sedangProses = true, pesanError = null, pesanInfo = null)

        viewModelScope.launch {
            try {
                if (isi.mode == ModeLogin.DAFTAR) {
                    repositoryAuth.daftar(isi.username, isi.email, isi.password)
                    status = status.copy(
                        sedangProses = false,
                        mode = ModeLogin.MASUK,
                        password = "",
                        pesanInfo = "Akun berhasil dibuat. Silakan masuk."
                    )
                } else {
                    repositoryAuth.login(isi.email, isi.password)
                    status = status.copy(sedangProses = false)
                    onBerhasil()
                }
            } catch (error: Exception) {
                status = status.copy(sedangProses = false, pesanError = error.pesanBaca())
            }
        }
    }
}
