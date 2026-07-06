package com.mypetshop.ui.pethotel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mypetshop.data.repository.PethotelRepository
import com.mypetshop.model.PethotelModel

class PethotelViewModel : ViewModel() {

    private val _listHotel = MutableLiveData<List<PethotelModel>>()
    val listHotel: LiveData<List<PethotelModel>> = _listHotel

    private val _pesan = MutableLiveData<String?>()
    val pesan: LiveData<String?> = _pesan

    fun muatData() {
        PethotelRepository.muatData(
            onSuccess = { list -> _listHotel.value = list },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun simpan(
        data: PethotelModel?, nama: String, hewan: String, jumlah: Int, kandang: String,
        kamar: String, checkIn: String, checkOut: String, totalHarga: Int, idUser: Int
    ) {
        PethotelRepository.simpan(
            idPethotel = data?.id_pethotel ?: 0,
            nama = nama, hewan = hewan, jumlah = jumlah, kandang = kandang, kamar = kamar,
            checkIn = checkIn, checkOut = checkOut, totalHarga = totalHarga, idUser = idUser,
            onSuccess = {
                _pesan.value = if (data != null) "Booking pet hotel berhasil diperbarui!" else "Booking pet hotel berhasil ditambahkan!"
                muatData()
            },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun hapus(hotel: PethotelModel) {
        PethotelRepository.hapus(
            hotel,
            onSuccess = { _pesan.value = "Reservasi dihapus"; muatData() },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun ubahStatus(hotel: PethotelModel, statusBaru: String) {
        PethotelRepository.ubahStatus(
            hotel, statusBaru,
            onSuccess = { _pesan.value = "Status diperbarui menjadi $statusBaru"; muatData() },
            onError = { pesanError -> _pesan.value = pesanError }
        )
    }

    fun pesanSudahDitampilkan() {
        _pesan.value = null
    }
}
