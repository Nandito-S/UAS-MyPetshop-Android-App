package com.mypetshop.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class GroomingModel(
    val id_grooming: Int,
    val id_pelanggan: Int,
    val id_user: Int,
    val nama_pelanggan: String,
    val jenis_hewan: String,
    val jumlah_hewan: Int,
    val jenis_layanan: String,
    val status_antrian: String,
    val tanggal_pesan: String
) : Parcelable