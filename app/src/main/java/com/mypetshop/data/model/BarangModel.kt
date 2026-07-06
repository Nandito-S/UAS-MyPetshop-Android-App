package com.mypetshop.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class BarangModel(
    @SerializedName("id_barang") val idBarang: Int,
    @SerializedName("nama_barang") val namaBarang: String,
    @SerializedName("stok_tersedia") val stokTersedia: Int,
    @SerializedName("harga_satuan") val hargaSatuan: Int
) : Parcelable
