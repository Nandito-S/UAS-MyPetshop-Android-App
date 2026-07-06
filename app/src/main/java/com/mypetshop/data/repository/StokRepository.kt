package com.mypetshop.data.repository

import com.mypetshop.data.model.ApiResponse
import com.mypetshop.data.model.MutasiStokData
import com.mypetshop.data.model.TambahBarangData
import com.mypetshop.data.network.RetrofitClient
import com.mypetshop.model.BarangModel
import com.mypetshop.model.RiwayatStokModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object StokRepository {

    private val api = RetrofitClient.apiService

    private var cacheBarang: List<BarangModel> = emptyList()
    private var cacheRiwayat: List<RiwayatStokModel> = emptyList()

    fun getBarang(): List<BarangModel> = cacheBarang
    fun getRiwayat(): List<RiwayatStokModel> = cacheRiwayat

    fun muatBarang(cari: String, onSuccess: (List<BarangModel>) -> Unit, onError: (String) -> Unit) {
        api.getBarang(if (cari.isBlank()) null else cari)
            .enqueue(object : Callback<ApiResponse<List<BarangModel>>> {
                override fun onResponse(
                    call: Call<ApiResponse<List<BarangModel>>>,
                    response: Response<ApiResponse<List<BarangModel>>>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        cacheBarang = body.data ?: emptyList()
                        onSuccess(cacheBarang)
                    } else {
                        onError(body?.message ?: "Gagal mengambil data barang")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<List<BarangModel>>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }

    fun muatRiwayat(idBarang: Int? = null, onSuccess: (List<RiwayatStokModel>) -> Unit, onError: (String) -> Unit) {
        api.getRiwayatStok(idBarang)
            .enqueue(object : Callback<ApiResponse<List<RiwayatStokModel>>> {
                override fun onResponse(
                    call: Call<ApiResponse<List<RiwayatStokModel>>>,
                    response: Response<ApiResponse<List<RiwayatStokModel>>>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        cacheRiwayat = body.data ?: emptyList()
                        onSuccess(cacheRiwayat)
                    } else {
                        onError(body?.message ?: "Gagal mengambil riwayat stok")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<List<RiwayatStokModel>>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }

    fun tambahBarangBaru(
        nama: String, jumlah: Int, harga: Int, idUser: Int,
        onSuccess: () -> Unit, onError: (String) -> Unit
    ) {
        api.tambahBarang(nama, jumlah, harga, idUser)
            .enqueue(object : Callback<ApiResponse<TambahBarangData>> {
                override fun onResponse(
                    call: Call<ApiResponse<TambahBarangData>>,
                    response: Response<ApiResponse<TambahBarangData>>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        onSuccess()
                    } else {
                        onError(body?.message ?: "Gagal menambah barang")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<TambahBarangData>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }

    fun catatMutasi(
        barang: BarangModel, jumlah: Int, harga: Int, isKeluar: Boolean, kategoriKeluar: String, idUser: Int,
        onSuccess: () -> Unit, onError: (String) -> Unit
    ) {
        val jenis = if (isKeluar) "Keluar" else "Masuk"
        api.mutasiStok(barang.idBarang, jenis, kategoriKeluar, jumlah, harga, idUser)
            .enqueue(object : Callback<ApiResponse<MutasiStokData>> {
                override fun onResponse(
                    call: Call<ApiResponse<MutasiStokData>>,
                    response: Response<ApiResponse<MutasiStokData>>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        onSuccess()
                    } else {
                        onError(body?.message ?: "Gagal menyimpan mutasi")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<MutasiStokData>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }

    fun hapusBarang(barang: BarangModel, onSuccess: () -> Unit, onError: (String) -> Unit) {
        api.hapusBarang(barang.idBarang)
            .enqueue(object : Callback<ApiResponse<Any?>> {
                override fun onResponse(call: Call<ApiResponse<Any?>>, response: Response<ApiResponse<Any?>>) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        onSuccess()
                    } else {
                        onError(body?.message ?: "Gagal menghapus barang")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<Any?>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }
}
