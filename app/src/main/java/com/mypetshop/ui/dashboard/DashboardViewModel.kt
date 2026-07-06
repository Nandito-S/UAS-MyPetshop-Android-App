package com.mypetshop.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mypetshop.data.repository.GroomingRepository
import com.mypetshop.data.repository.PethotelRepository
import com.mypetshop.data.repository.StokRepository
import com.mypetshop.model.BarangModel
import com.mypetshop.util.Konstanta

data class RingkasanDashboard(
    val totalProduk: Int,
    val barangMenipis: List<BarangModel>,
    val antreanGrooming: Int,
    val kandangTerisi: Int
)

class DashboardViewModel : ViewModel() {

    private val _ringkasan = MutableLiveData<RingkasanDashboard>()
    val ringkasan: LiveData<RingkasanDashboard> = _ringkasan

    fun muatData() {
        val listBarang = StokRepository.getBarang()
        val barangMenipis = listBarang.filter { it.stokTersedia <= Konstanta.BATAS_STOK_MENIPIS }
            .sortedBy { it.stokTersedia }
        val kandangTerisi = PethotelRepository.getAll().count { it.status_reservasi == Konstanta.STATUS_CHECKIN }

        _ringkasan.value = RingkasanDashboard(
            totalProduk = listBarang.size,
            barangMenipis = barangMenipis,
            antreanGrooming = GroomingRepository.getAll().size,
            kandangTerisi = kandangTerisi
        )
    }
}
