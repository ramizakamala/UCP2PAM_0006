package com.example.ternakku.uicontroller.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ternakku.R
import com.example.ternakku.ui.theme.Latar
import com.example.ternakku.ui.theme.TealMuda
import com.example.ternakku.ui.theme.TealUtama
import com.example.ternakku.uicontroller.viewmodel.StatusUiForm

private val pilihanJenis = listOf("Sapi", "Kambing", "Domba", "Ayam", "Bebek", "Kerbau")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormTernakBody(
    status: StatusUiForm,
    modeUbah: Boolean,
    onKembali: () -> Unit,
    onUbahNama: (String) -> Unit,
    onUbahJenis: (String) -> Unit,
    onUbahTanggal: (String) -> Unit,
    onUbahHarga: (String) -> Unit,
    onUbahStatus: (String) -> Unit,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier
) {
    val daftarJenis = if (status.jenis.isNotBlank() && !pilihanJenis.contains(status.jenis)) {
        pilihanJenis + status.jenis
    } else {
        pilihanJenis
    }

    Scaffold(
        modifier = modifier,
        containerColor = Latar,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(if (modeUbah) R.string.edit_judul else R.string.entry_judul),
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
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = TealUtama,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(dimensionResource(R.dimen.padding_medium))) {
                    Text(
                        text = stringResource(R.string.form_identitas),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = status.nama,
                        onValueChange = onUbahNama,
                        label = { Text(stringResource(R.string.form_nama)) },
                        placeholder = { Text(stringResource(R.string.form_nama_contoh)) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(14.dp))

                    Text(
                        text = stringResource(R.string.form_jenis),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        daftarJenis.take(4).forEach { jenis ->
                            FilterChip(
                                selected = status.jenis == jenis,
                                onClick = { onUbahJenis(jenis) },
                                label = { Text(jenis) },
                                shape = RoundedCornerShape(50),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TealMuda,
                                    selectedLabelColor = TealUtama,
                                    containerColor = Color.White
                                )
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        daftarJenis.drop(4).forEach { jenis ->
                            FilterChip(
                                selected = status.jenis == jenis,
                                onClick = { onUbahJenis(jenis) },
                                label = { Text(jenis) },
                                shape = RoundedCornerShape(50),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TealMuda,
                                    selectedLabelColor = TealUtama,
                                    containerColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(dimensionResource(R.dimen.padding_medium))) {
                    Text(
                        text = stringResource(R.string.form_penjualan),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = status.tanggalLahir,
                        onValueChange = onUbahTanggal,
                        label = { Text(stringResource(R.string.form_tanggal)) },
                        placeholder = { Text(stringResource(R.string.form_tanggal_contoh)) },
                        supportingText = { Text(stringResource(R.string.form_tanggal_bantuan)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = status.harga,
                        onValueChange = onUbahHarga,
                        label = { Text(stringResource(R.string.form_harga)) },
                        placeholder = { Text(stringResource(R.string.form_harga_contoh)) },
                        supportingText = {
                            Text(
                                if (status.harga.isBlank()) stringResource(R.string.form_harga_bantuan)
                                else Formats.rupiah(status.harga.toIntOrNull() ?: 0)
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(14.dp))

                    Text(
                        text = stringResource(R.string.form_status),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("tersedia" to R.string.status_tersedia, "terjual" to R.string.status_terjual).forEach { (nilai, labelRes) ->
                            FilterChip(
                                selected = status.status == nilai,
                                onClick = { onUbahStatus(nilai) },
                                label = { Text(stringResource(labelRes)) },
                                shape = RoundedCornerShape(50),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TealMuda,
                                    selectedLabelColor = TealUtama,
                                    containerColor = Color.White
                                )
                            )
                        }
                    }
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
                onClick = onSimpan,
                enabled = !status.menyimpan && !status.memuat,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealUtama),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                if (status.menyimpan) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                    Spacer(Modifier.width(10.dp))
                }
                Text(
                    text = stringResource(if (modeUbah) R.string.form_simpan_ubah else R.string.form_simpan),
                    style = MaterialTheme.typography.titleSmall
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
