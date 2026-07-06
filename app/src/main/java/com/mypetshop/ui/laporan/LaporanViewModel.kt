package com.mypetshop.ui.laporan

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mypetshop.R
import com.mypetshop.data.repository.GroomingRepository
import com.mypetshop.data.repository.PethotelRepository
import com.mypetshop.data.repository.StokRepository
import com.mypetshop.util.Konstanta

data class RingkasanLaporan(
    val jumlahBarang: Int, val totalBarang: Int,
    val jumlahGrooming: Int, val totalGrooming: Int,
    val jumlahHotel: Int, val totalHotel: Int
) {
    val totalKeseluruhan get() = totalBarang + totalGrooming + totalHotel
}

data class BarisTransaksi(
    val jenis: String, val judul: String, val sub: String, val harga: Int, val tanggal: String, val warnaRes: Int
)

class LaporanViewModel : ViewModel() {

    private val _laporan = MutableLiveData<RingkasanLaporan>()
    val laporan: LiveData<RingkasanLaporan> = _laporan

    private val _riwayatTransaksi = MutableLiveData<List<BarisTransaksi>>()
    val riwayatTransaksi: LiveData<List<BarisTransaksi>> = _riwayatTransaksi

    private val _pesan = MutableLiveData<String?>()
    val pesan: LiveData<String?> = _pesan

    private fun bulanIniBerjalan(tanggal: String): Boolean {
        val bulanSekarang = Konstanta.tanggalHariIni().substring(0, 7)
        return tanggal.length >= 7 && tanggal.substring(0, 7) == bulanSekarang
    }

    private fun muatSemuaDataLalu(onSelesai: () -> Unit) {
        var sisaPermintaan = 3
        var adaError = false

        fun selesaiSatu() {
            sisaPermintaan--
            if (sisaPermintaan == 0) {
                if (adaError) _pesan.value = "Sebagian data gagal dimuat, laporan mungkin belum lengkap"
                onSelesai()
            }
        }

        StokRepository.muatRiwayat(
            idBarang = null,
            onSuccess = { selesaiSatu() },
            onError = { adaError = true; selesaiSatu() }
        )
        GroomingRepository.muatData(
            onSuccess = { selesaiSatu() },
            onError = { adaError = true; selesaiSatu() }
        )
        PethotelRepository.muatData(
            onSuccess = { selesaiSatu() },
            onError = { adaError = true; selesaiSatu() }
        )
    }

    fun muatLaporanBulanIni() {
        muatSemuaDataLalu {
            val transaksiBarang = StokRepository.getRiwayat().filter {
                it.jenisMutasi == Konstanta.JENIS_MUTASI_KELUAR &&
                    it.kategoriKeluar == "Terjual" &&
                    bulanIniBerjalan(it.tanggalMutasi)
            }
            val totalBarang = transaksiBarang.sumOf { it.totalHarga }

            val transaksiGrooming = GroomingRepository.getAll().filter {
                it.status_antrian != Konstanta.STATUS_GROOMING_BATAL && bulanIniBerjalan(it.tanggal_pesan)
            }
            val totalGrooming = transaksiGrooming.sumOf { (Konstanta.hargaLayananGrooming[it.jenis_layanan] ?: 0) * it.jumlah_hewan }

            val transaksiHotel = PethotelRepository.getAll().filter { bulanIniBerjalan(it.tgl_check_in) }
            val totalHotel = transaksiHotel.sumOf { it.total_harga }

            _laporan.value = RingkasanLaporan(
                transaksiBarang.size, totalBarang,
                transaksiGrooming.size, totalGrooming,
                transaksiHotel.size, totalHotel
            )
        }
    }

    fun muatRiwayatTransaksi() {
        muatSemuaDataLalu {
            val semua = ArrayList<BarisTransaksi>()

            StokRepository.getRiwayat()
                .filter { it.jenisMutasi == Konstanta.JENIS_MUTASI_KELUAR && it.kategoriKeluar == "Terjual" }
                .forEach {
                    semua.add(BarisTransaksi("Barang", it.namaBarang, "Terjual ${it.jumlah} pcs", it.totalHarga, it.tanggalMutasi, R.color.blue_accent))
                }

            GroomingRepository.getAll()
                .filter { it.status_antrian != Konstanta.STATUS_GROOMING_BATAL }
                .forEach {
                    val harga = (Konstanta.hargaLayananGrooming[it.jenis_layanan] ?: 0) * it.jumlah_hewan
                    semua.add(BarisTransaksi("Grooming", it.nama_pelanggan, it.jenis_layanan, harga, it.tanggal_pesan, R.color.teal_dark))
                }

            PethotelRepository.getAll().forEach {
                semua.add(BarisTransaksi("Pet Hotel", it.nama_pelanggan, "${it.jenis_kamar} • Kandang ${it.nomor_kandang}", it.total_harga, it.tgl_check_in, R.color.purple_dark))
            }

            semua.sortByDescending { it.tanggal }
            _riwayatTransaksi.value = semua
        }
    }

    fun pesanSudahDitampilkan() {
        _pesan.value = null
    }
}
