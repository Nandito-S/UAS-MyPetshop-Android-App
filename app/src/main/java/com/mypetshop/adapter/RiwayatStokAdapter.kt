package com.mypetshop.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mypetshop.R
import com.mypetshop.databinding.ItemRiwayatStokBinding
import com.mypetshop.model.RiwayatStokModel

class RiwayatStokAdapter(
    private val listRiwayat: List<RiwayatStokModel>
) : RecyclerView.Adapter<RiwayatStokAdapter.RiwayatViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RiwayatViewHolder {
        val binding = ItemRiwayatStokBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RiwayatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RiwayatViewHolder, position: Int) {
        holder.bind(listRiwayat[position])
    }

    override fun getItemCount(): Int = listRiwayat.size

    inner class RiwayatViewHolder(private val binding: ItemRiwayatStokBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RiwayatStokModel) {
            val context = binding.root.context
            val isMasuk = item.jenisMutasi == "Masuk"

            binding.tvNamaBarangRiwayat.text = item.namaBarang
            binding.tvTotalHargaRiwayat.text = "Rp ${item.totalHarga}"

            val keterangan = if (isMasuk) {
                "${item.jumlah} pcs masuk • ${item.tanggalMutasi}"
            } else {
                "${item.jumlah} pcs keluar (${item.kategoriKeluar}) • ${item.tanggalMutasi}"
            }
            binding.tvKeteranganRiwayat.text = keterangan

            binding.tvBadgeJenisMutasi.text = item.jenisMutasi
            if (isMasuk) {
                binding.tvBadgeJenisMutasi.setBackgroundColor(context.getColor(R.color.green_surface))
                binding.tvBadgeJenisMutasi.setTextColor(context.getColor(R.color.green_dark))
            } else {
                binding.tvBadgeJenisMutasi.setBackgroundColor(context.getColor(R.color.danger_surface))
                binding.tvBadgeJenisMutasi.setTextColor(context.getColor(R.color.danger_dark))
            }
        }
    }
}
