package com.mypetshop.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class RiwayatStokModel(
    @SerializedName("id_mutasi") val idMutasi: Int,
    @SerializedName("id_barang") val idBarang: Int,
    @SerializedName("nama_barang") val namaBarang: String,
    @SerializedName("jenis_mutasi") val jenisMutasi: String,
    @SerializedName("kategori_keluar") val kategoriKeluar: String,
    @SerializedName("jumlah") val jumlah: Int,
    @SerializedName("total_harga") val totalHarga: Int,
    @SerializedName("tanggal_mutasi") val tanggalMutasi: String
) : Parcelable
