package com.example.ternakku.uicontroller.view

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.util.Locale

object Formats {

    private val simbol = DecimalFormatSymbols(Locale("id", "ID"))
    private val angka = DecimalFormat("#,###", simbol)

    fun rupiah(nilai: Int): String = "Rp" + angka.format(nilai.toLong())

    fun tanggal(iso: String?): String {
        if (iso.isNullOrBlank()) return "Belum dicatat"
        return runCatching {
            val masuk = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(iso) ?: return iso
            SimpleDateFormat("d MMMM yyyy", Locale("id", "ID")).format(masuk)
        }.getOrDefault(iso)
    }

    fun tanggalSingkat(iso: String?): String {
        if (iso.isNullOrBlank()) return "-"
        return runCatching {
            val masuk = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(iso) ?: return iso
            SimpleDateFormat("dd/MM/yyyy", Locale.US).format(masuk)
        }.getOrDefault(iso)
    }
}
