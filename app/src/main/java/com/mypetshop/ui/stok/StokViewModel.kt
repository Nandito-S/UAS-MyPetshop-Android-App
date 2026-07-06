package com.mypetshop.ui.stok

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mypetshop.data.repository.StokRepository
import com.mypetshop.model.BarangModel
import com.mypetshop.model.RiwayatStokModel

class StokViewModel : ViewModel() {

    private val _listBarang = MutableLiveData<List<BarangModel>>()
    val listBarang: LiveData<List<BarangModel>> = _listBarang
    private val _pesan = MutableLiveData<String?>()
    val pesan: LiveData<String?> = _pesan
    val listRiwayat get() = StokRepository.getRiwayat()
    private val _riwayatStok = MutableLiveData<List<RiwayatStokModel>>()
    val riwayatStok: LiveData<List<RiwayatStokModel>> = _riwayatStok

    private var kataKunci: String = ""

    fun muatRiwayat(idBarang: Int? = null) {
        StokRepository.muatRiwayat(
            idBarang = idBarang,
            onSuccess = { list -> _riwayatStok.value = list },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun muatData(kataKunciBaru: String? = null) {
        if (kataKunciBaru != null) kataKunci = kataKunciBaru
        StokRepository.muatBarang(
            cari = kataKunci,
            onSuccess = { list -> _listBarang.value = list },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun tambahBarangBaru(nama: String, jumlah: Int, harga: Int, idUser: Int) {
        StokRepository.tambahBarangBaru(
            nama, jumlah, harga, idUser,
            onSuccess = {
                _pesan.value = "Barang baru berhasil ditambahkan!"
                muatData()
            },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun catatMutasi(barang: BarangModel, jumlah: Int, harga: Int, isKeluar: Boolean, kategoriKeluar: String, idUser: Int) {
        StokRepository.catatMutasi(
            barang, jumlah, harga, isKeluar, kategoriKeluar, idUser,
            onSuccess = {
                _pesan.value = "Mutasi stok berhasil disimpan!"
                muatData()
            },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun hapusBarang(barang: BarangModel) {
        StokRepository.hapusBarang(
            barang,
            onSuccess = {
                _pesan.value = "Barang dihapus"
                muatData()
            },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun pesanSudahDitampilkan() {
        _pesan.value = null
    }
}
