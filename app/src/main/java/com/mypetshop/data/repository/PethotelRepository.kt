package com.mypetshop.data.repository

import com.mypetshop.data.model.ApiResponse
import com.mypetshop.data.model.SimpanPethotelData
import com.mypetshop.data.network.RetrofitClient
import com.mypetshop.model.PethotelModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object PethotelRepository {

    private val api = RetrofitClient.apiService
    private var cacheHotel: List<PethotelModel> = emptyList()

    fun getAll(): List<PethotelModel> = cacheHotel

    fun muatData(onSuccess: (List<PethotelModel>) -> Unit, onError: (String) -> Unit) {
        api.getPethotel().enqueue(object : Callback<ApiResponse<List<PethotelModel>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<PethotelModel>>>,
                response: Response<ApiResponse<List<PethotelModel>>>
            ) {
                val body = response.body()
                if (response.isSuccessful && body != null && body.status) {
                    cacheHotel = body.data ?: emptyList()
                    onSuccess(cacheHotel)
                } else {
                    onError(body?.message ?: "Gagal mengambil data pethotel")
                }
            }

            override fun onFailure(call: Call<ApiResponse<List<PethotelModel>>>, t: Throwable) {
                onError("Tidak bisa terhubung ke server")
            }
        })
    }

    fun simpan(
        idPethotel: Int, nama: String, hewan: String, jumlah: Int, kandang: String,
        kamar: String, checkIn: String, checkOut: String, totalHarga: Int, idUser: Int,
        onSuccess: () -> Unit, onError: (String) -> Unit
    ) {
        api.simpanPethotel(idPethotel, nama, idUser, hewan, jumlah, kandang, kamar, checkIn, checkOut, totalHarga)
            .enqueue(object : Callback<ApiResponse<SimpanPethotelData>> {
                override fun onResponse(
                    call: Call<ApiResponse<SimpanPethotelData>>,
                    response: Response<ApiResponse<SimpanPethotelData>>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status) {
                        onSuccess()
                    } else {
                        onError(body?.message ?: "Gagal menyimpan booking pet hotel")
                    }
                }

                override fun onFailure(call: Call<ApiResponse<SimpanPethotelData>>, t: Throwable) {
                    onError("Tidak bisa terhubung ke server")
                }
            })
    }

    fun hapus(hotel: PethotelModel, onSuccess: () -> Unit, onError: (String) -> Unit) {
        api.hapusPethotel(hotel.id_pethotel).enqueue(object : Callback<ApiResponse<Any?>> {
            override fun onResponse(call: Call<ApiResponse<Any?>>, response: Response<ApiResponse<Any?>>) {
                val body = response.body()
                if (response.isSuccessful && body != null && body.status) {
                    onSuccess()
                } else {
                    onError(body?.message ?: "Gagal menghapus reservasi")
                }
            }

            override fun onFailure(call: Call<ApiResponse<Any?>>, t: Throwable) {
                onError("Tidak bisa terhubung ke server")
            }
        })
    }

    fun ubahStatus(hotel: PethotelModel, statusBaru: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        api.ubahStatusPethotel(hotel.id_pethotel, statusBaru).enqueue(object : Callback<ApiResponse<Any?>> {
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
