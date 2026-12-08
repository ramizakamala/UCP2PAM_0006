package com.example.ternakku.uicontroller.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.ui.theme.Latar
import com.example.ternakku.ui.theme.TealUtama
import com.example.ternakku.uicontroller.viewmodel.DetailViewModel
import com.example.ternakku.uicontroller.viewmodel.PenyediaViewModel
import com.example.ternakku.uicontroller.viewmodel.StatusUiDetail

@Composable
fun HalamanDetail(
    navigateToEdit: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muat() }

    DetailBody(
        status = viewModel.status,
        onKembali = navigateBack,
        onEdit = {
            val ternak = viewModel.status.ternak
            if (ternak != null) navigateToEdit(ternak.id)
        },
        onHapus = { viewModel.hapus(navigateBack) },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailBody(
    status: StatusUiDetail,
    onKembali: () -> Unit,
    onEdit: () -> Unit,
    onHapus: () -> Unit,
    modifier: Modifier = Modifier
) {
    var tampilkanKonfirmasi by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        containerColor = Latar,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.detail_judul),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.aksi_kembali),
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    if (status.ternak != null) {
                        IconButton(onClick = onEdit) {
                            Icon(
                                Icons.Outlined.Edit,
                                contentDescription = stringResource(R.string.aksi_ubah),
                                tint = Color.White
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = TealUtama,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                status.memuat -> CircularProgressIndicator(
                    color = TealUtama,
                    modifier = Modifier.align(Alignment.Center)
                )

                status.ternak == null -> Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = status.pesanError ?: stringResource(R.string.detail_gagal),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = onKembali) { Text(stringResource(R.string.aksi_kembali)) }
                }

                else -> {
                    val ternak = status.ternak!!
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(dimensionResource(R.dimen.padding_medium))
                    ) {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(18.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IkonTernak(ukuran = 54)
                                    Spacer(Modifier.width(14.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = ternak.nama,
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        StatusBadge(status = ternak.status)
                                    }
                                }

                                Spacer(Modifier.height(16.dp))
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Spacer(Modifier.height(14.dp))

                                BarisInfo(stringResource(R.string.detail_jenis), ternak.jenis)
                                BarisInfo(stringResource(R.string.detail_tanggal), Formats.tanggal(ternak.tanggalLahir))
                                BarisInfo(stringResource(R.string.detail_harga), Formats.rupiah(ternak.harga))
                                BarisInfo(stringResource(R.string.detail_id), "#${ternak.id}", garisBawah = false)
                            }
                        }

                        if (status.pesanError != null) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = status.pesanError,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        Spacer(Modifier.height(20.dp))

                        Button(
                            onClick = onEdit,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = TealUtama),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Icon(Icons.Outlined.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(stringResource(R.string.detail_ubah))
                        }

                        Spacer(Modifier.height(10.dp))

                        OutlinedButton(
                            onClick = { tampilkanKonfirmasi = true },
                            enabled = !status.sedangHapus,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            if (status.sedangHapus) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.error
                                )
                                Spacer(Modifier.width(8.dp))
                            } else {
                                Icon(
                                    Icons.Outlined.DeleteOutline,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                            }
                            Text(stringResource(R.string.detail_hapus))
                        }
                    }
                }
            }
        }
    }

    if (tampilkanKonfirmasi) {
        AlertDialog(
            onDismissRequest = { tampilkanKonfirmasi = false },
            title = { Text(stringResource(R.string.hapus_judul)) },
            text = { Text(stringResource(R.string.hapus_isi)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        tampilkanKonfirmasi = false
                        onHapus()
                    }
                ) {
                    Text(stringResource(R.string.aksi_hapus), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { tampilkanKonfirmasi = false }) { Text(stringResource(R.string.aksi_batal)) }
            }
        )
    }
}

@Composable
private fun BarisInfo(label: String, nilai: String, garisBawah: Boolean = true) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = nilai,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }
        if (garisBawah) {
            HorizontalDivider(
                thickness = dimensionResource(R.dimen.thickness_divider),
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
            )
        }
    }
}
