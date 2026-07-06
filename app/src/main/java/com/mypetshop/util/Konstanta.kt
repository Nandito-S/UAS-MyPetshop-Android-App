package com.mypetshop.util

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit

object Konstanta {

    val hargaLayananGrooming = mapOf(
        "Mandi Reguler" to 40000,
        "Perawatan Anti Jamur" to 60000,
        "Perawatan Anti Parasit" to 65000,
        "Perawatan Menyeluruh" to 100000
    )

    val hargaKamarPethotel = mapOf(
        "Small" to 40000,
        "Medium" to 60000,
        "Large" to 80000,
        "Extra Large" to 110000
    )

    val kategoriBarangKeluar = arrayOf("Terjual", "Rusak / Cacat", "Retur / Susut")

    const val JENIS_MUTASI_MASUK = "Masuk"
    const val JENIS_MUTASI_KELUAR = "Keluar"
    const val BATAS_STOK_MENIPIS = 5

    const val STATUS_MENUNGGU = "Menunggu"
    const val STATUS_CHECKIN = "Check-in"
    const val STATUS_CHECKOUT = "Check-out"

    // Status layanan Grooming
    const val STATUS_GROOMING_MENUNGGU = "Menunggu"
    const val STATUS_GROOMING_PROSES = "Sedang Proses"
    const val STATUS_GROOMING_SELESAI = "Selesai"
    const val STATUS_GROOMING_BATAL = "Batal"

    val statusGrooming = arrayOf(
        STATUS_GROOMING_MENUNGGU,
        STATUS_GROOMING_PROSES,
        STATUS_GROOMING_SELESAI,
        STATUS_GROOMING_BATAL
    )

    private val formatTanggal = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun selisihHari(tglMulai: String, tglSelesai: String): Long? {
        return try {
            val mulai = formatTanggal.parse(tglMulai)
            val selesai = formatTanggal.parse(tglSelesai)
            if (mulai != null && selesai != null && selesai.after(mulai)) {
                TimeUnit.MILLISECONDS.toDays(selesai.time - mulai.time)
            } else null
        } catch (e: Exception) {
            null
        }
    }

    fun tanggalHariIni(): String =
        formatTanggal.format(java.util.Calendar.getInstance().time)
}
