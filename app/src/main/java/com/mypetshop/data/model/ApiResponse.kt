package com.mypetshop.data.model

import com.google.gson.annotations.SerializedName


data class ApiResponse<T>(
    val status: Boolean,
    val message: String,
    val data: T?
)

data class TambahBarangData(
    @SerializedName("id_barang") val idBarang: Int
)

data class MutasiStokData(
    @SerializedName("stok_baru") val stokBaru: Int
)

data class SimpanGroomingData(
    @SerializedName("id_grooming") val idGrooming: Int
)

data class SimpanPethotelData(
    @SerializedName("id_pethotel") val idPethotel: Int
)
