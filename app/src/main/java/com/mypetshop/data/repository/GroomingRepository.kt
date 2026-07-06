package com.mypetshop.data.repository

import com.mypetshop.data.model.ApiResponse
import com.mypetshop.data.model.SimpanGroomingData
import com.mypetshop.data.network.RetrofitClient
import com.mypetshop.model.GroomingModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object GroomingRepository {

    private val api = RetrofitClient.apiService
    private var cacheGrooming: List<GroomingModel> = emptyList()

    fun getAll(): List<GroomingModel> = cacheGrooming

    fun muatData(onSuccess: (List<GroomingModel>) -> Unit, onError: (String) -> Unit) {
        api.getGrooming().enqueue(object : Callback<ApiResponse<List<GroomingModel>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<GroomingModel>>>,
                response: Response<ApiResponse<List<GroomingModel>>>
            ) {
                val body = response.body()
                if (response.isSuccessful && body != null && body.status) {
                    cacheGrooming = body.data ?: emptyList()
                    onSuccess(cacheGrooming)
                } else {
                    onError(body?.message ?: "Gagal mengambil data grooming")
                }
            }

            override fun onFailure(call: Call<ApiResponse<List<GroomingModel>>>, t: Throwable) {
                onError("Tidak bisa terhubung ke server")
            }
        })
    }

    fun simpan(
        idGrooming: Int, nama: String, hewan: String, jumlah: Int,
        layanan: String, status: String, idUser: Int,
        onSuccess: () -> Unit, onError: (String) -> Unit
    ) {
        api.simpanGrooming(idGrooming, nama, idUser, hewan, jumlah, layanan, status)
            .enqueue(object : Callback<ApiResponse<SimpanGroomingData>> {
                override fun onResponse(
                    call: Call<ApiResponse<SimpanGroomingData>>,
                    response: Response<ApiResponse<SimpanGroomingData>>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        onSuccess()
                    } else {
                        onError(body?.message ?: "Gagal menyimpan antrean grooming")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<SimpanGroomingData>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }

    fun hapus(grooming: GroomingModel, onSuccess: () -> Unit, onError: (String) -> Unit) {
        api.hapusGrooming(grooming.id_grooming).enqueue(object : Callback<ApiResponse<Any?>> {
            override fun onResponse(call: Call<ApiResponse<Any?>>, response: Response<ApiResponse<Any?>>) {
                val body = response.body()
                if (response.isSuccessful && body != null && body.status) {
                    onSuccess()
                } else {
                    onError(body?.message ?: "Gagal menghapus antrean")
                }
            }

            override fun onFailure(call: Call<ApiResponse<Any?>>, t: Throwable) {
                onError("Tidak bisa terhubung ke server")
            }
        })
    }

    fun ubahStatus(grooming: GroomingModel, statusBaru: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        api.ubahStatusGrooming(grooming.id_grooming, statusBaru).enqueue(object : Callback<ApiResponse<Any?>> {
            override fun onResponse(call: Call<ApiResponse<Any?>>, response: Response<ApiResponse<Any?>>) {
                val body = response.body()
                if (response.isSuccessful && body != null && body.status) {
                    onSuccess()
                } else {
                    onError(body?.message ?: "Gagal mengubah status")
                }
            }

            override fun onFailure(call: Call<ApiResponse<Any?>>, t: Throwable) {
                onError("Tidak bisa terhubung ke server")
            }
        })
    }
}
