package com.mypetshop.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PethotelModel(
    val id_pethotel: Int,
    val id_pelanggan: Int,
    val id_user: Int,
    val nama_pelanggan: String,
    val jenis_hewan: String,
    val jumlah_hewan: Int,
    val nomor_kandang: String,
    val jenis_kamar: String,
    val tgl_check_in: String,
    val tgl_check_out: String,
    val total_harga: Int,
    val status_reservasi: String
) : Parcelable