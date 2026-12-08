package com.example.ternakku.uicontroller.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.uicontroller.viewmodel.EntryViewModel
import com.example.ternakku.uicontroller.viewmodel.PenyediaViewModel

@Composable
fun HalamanEntry(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    FormTernakBody(
        status = viewModel.status,
        modeUbah = false,
        onKembali = navigateBack,
        onUbahNama = viewModel::ubahNama,
        onUbahJenis = viewModel::ubahJenis,
        onUbahTanggal = viewModel::ubahTanggal,
        onUbahHarga = viewModel::ubahHarga,
        onUbahStatus = viewModel::ubahStatus,
        onSimpan = { viewModel.simpan(navigateBack) },
        modifier = modifier
    )
}
