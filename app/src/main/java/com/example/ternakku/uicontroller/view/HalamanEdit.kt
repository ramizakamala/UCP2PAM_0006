package com.example.ternakku.uicontroller.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.uicontroller.viewmodel.EditViewModel
import com.example.ternakku.uicontroller.viewmodel.PenyediaViewModel

@Composable
fun HalamanEdit(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muat() }

    FormTernakBody(
        status = viewModel.status,
        modeUbah = true,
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
