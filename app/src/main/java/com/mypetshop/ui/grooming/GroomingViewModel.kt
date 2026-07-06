package com.mypetshop.ui.grooming

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mypetshop.data.repository.GroomingRepository
import com.mypetshop.model.GroomingModel

class GroomingViewModel : ViewModel() {

    private val _listGrooming = MutableLiveData<List<GroomingModel>>()
    val listGrooming: LiveData<List<GroomingModel>> = _listGrooming

    private val _pesan = MutableLiveData<String?>()
    val pesan: LiveData<String?> = _pesan

    fun muatData() {
        GroomingRepository.muatData(
            onSuccess = { list -> _listGrooming.value = list },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun simpan(
        data: GroomingModel?, nama: String, hewan: String, jumlah: Int,
        layanan: String, status: String, idUser: Int
    ) {
        GroomingRepository.simpan(
            idGrooming = data?.id_grooming ?: 0,
            nama = nama, hewan = hewan, jumlah = jumlah, layanan = layanan, status = status, idUser = idUser,
            onSuccess = {
                _pesan.value = if (data != null) "Antrean grooming berhasil diperbarui!" else "Antrean grooming berhasil ditambahkan!"
                muatData()
            },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun hapus(grooming: GroomingModel) {
        GroomingRepository.hapus(
            grooming,
            onSuccess = { _pesan.value = "Antrean dihapus"; muatData() },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun ubahStatus(grooming: GroomingModel, statusBaru: String) {
        GroomingRepository.ubahStatus(
            grooming, statusBaru,
            onSuccess = { _pesan.value = "Status diperbarui menjadi $statusBaru"; muatData() },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun pesanSudahDitampilkan() {
        _pesan.value = null
    }
}
