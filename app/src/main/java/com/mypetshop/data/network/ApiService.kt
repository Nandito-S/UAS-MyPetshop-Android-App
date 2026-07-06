package com.mypetshop.data.network

import com.mypetshop.data.model.ApiResponse
import com.mypetshop.data.model.LoginResponse
import com.mypetshop.data.model.MutasiStokData
import com.mypetshop.data.model.SimpanGroomingData
import com.mypetshop.data.model.SimpanPethotelData
import com.mypetshop.data.model.TambahBarangData
import com.mypetshop.model.BarangModel
import com.mypetshop.model.GroomingModel
import com.mypetshop.model.PethotelModel
import com.mypetshop.model.RiwayatStokModel
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query


interface ApiService {

    @FormUrlEncoded
    @POST("login.php")
    fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): Call<LoginResponse>

    @GET("get_barang.php")
    fun getBarang(
        @Query("cari") cari: String? = null
    ): Call<ApiResponse<List<BarangModel>>>

    @FormUrlEncoded
    @POST("tambah_barang.php")
    fun tambahBarang(
        @Field("nama_barang") namaBarang: String,
        @Field("stok_awal") stokAwal: Int,
        @Field("harga_satuan") hargaSatuan: Int,
        @Field("id_user") idUser: Int
    ): Call<ApiResponse<TambahBarangData>>

    @FormUrlEncoded
    @POST("mutasi_stok.php")
    fun mutasiStok(
        @Field("id_barang") idBarang: Int,
        @Field("jenis_mutasi") jenisMutasi: String,
        @Field("kategori_keluar") kategoriKeluar: String,
        @Field("jumlah") jumlah: Int,
        @Field("harga_satuan") hargaSatuan: Int,
        @Field("id_user") idUser: Int
    ): Call<ApiResponse<MutasiStokData>>

    @FormUrlEncoded
    @POST("hapus_barang.php")
    fun hapusBarang(
        @Field("id_barang") idBarang: Int
    ): Call<ApiResponse<Any?>>

    @GET("get_riwayat_stok.php")
    fun getRiwayatStok(
        @Query("id_barang") idBarang: Int? = null
    ): Call<ApiResponse<List<RiwayatStokModel>>>

    @GET("get_grooming.php")
    fun getGrooming(): Call<ApiResponse<List<GroomingModel>>>

    @FormUrlEncoded
    @POST("simpan_grooming.php")
    fun simpanGrooming(
        @Field("id_grooming") idGrooming: Int,
        @Field("nama_pelanggan") namaPelanggan: String,
        @Field("id_user") idUser: Int,
        @Field("jenis_hewan") jenisHewan: String,
        @Field("jumlah_hewan") jumlahHewan: Int,
        @Field("jenis_layanan") jenisLayanan: String,
        @Field("status_antrian") statusAntrian: String
    ): Call<ApiResponse<SimpanGroomingData>>

    @FormUrlEncoded
    @POST("ubah_status_grooming.php")
    fun ubahStatusGrooming(
        @Field("id_grooming") idGrooming: Int,
        @Field("status_baru") statusBaru: String
    ): Call<ApiResponse<Any?>>

    @FormUrlEncoded
    @POST("hapus_grooming.php")
    fun hapusGrooming(
        @Field("id_grooming") idGrooming: Int
    ): Call<ApiResponse<Any?>>

    @GET("get_pethotel.php")
    fun getPethotel(): Call<ApiResponse<List<PethotelModel>>>

    @FormUrlEncoded
    @POST("simpan_pethotel.php")
    fun simpanPethotel(
        @Field("id_pethotel") idPethotel: Int,
        @Field("nama_pelanggan") namaPelanggan: String,
        @Field("id_user") idUser: Int,
        @Field("jenis_hewan") jenisHewan: String,
        @Field("jumlah_hewan") jumlahHewan: Int,
        @Field("nomor_kandang") nomorKandang: String,
        @Field("jenis_kamar") jenisKamar: String,
        @Field("tgl_check_in") tglCheckIn: String,
        @Field("tgl_check_out") tglCheckOut: String,
        @Field("total_harga") totalHarga: Int
    ): Call<ApiResponse<SimpanPethotelData>>

    @FormUrlEncoded
    @POST("ubah_status_pethotel.php")
    fun ubahStatusPethotel(
        @Field("id_pethotel") idPethotel: Int,
        @Field("status_baru") statusBaru: String
    ): Call<ApiResponse<Any?>>

    @FormUrlEncoded
    @POST("hapus_pethotel.php")
    fun hapusPethotel(
        @Field("id_pethotel") idPethotel: Int
    ): Call<ApiResponse<Any?>>
}
