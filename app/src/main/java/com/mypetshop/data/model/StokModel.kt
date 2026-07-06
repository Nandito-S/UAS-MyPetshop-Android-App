package com.mypetshop.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class StokModel(
    val idBarang: String,
    val namaBarang: String,
    val tipeMutasi: String,
    val kategoriKeluar: String,
    val jumlah: Int,
    val hargaSatuan: Int,
    val totalHarga: Int
) : Parcelable