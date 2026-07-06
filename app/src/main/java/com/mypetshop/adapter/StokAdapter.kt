package com.mypetshop.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mypetshop.databinding.ItemStokBarangBinding
import com.mypetshop.model.BarangModel
import com.mypetshop.util.Konstanta

class StokAdapter(
    private val listBarang: ArrayList<BarangModel>,
    private val listener: OnAdapterListener
) : RecyclerView.Adapter<StokAdapter.StokViewHolder>() {

    interface OnAdapterListener {
        fun onMutasi(barang: BarangModel)
        fun onHapus(barang: BarangModel, position: Int)
        fun onRiwayat(barang: BarangModel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StokViewHolder {
        val binding = ItemStokBarangBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StokViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StokViewHolder, position: Int) {
        holder.bind(listBarang[position], position)
    }

    override fun getItemCount(): Int = listBarang.size

    inner class StokViewHolder(private val binding: ItemStokBarangBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(barang: BarangModel, position: Int) {
            binding.tvNamaBarang.text = barang.namaBarang
            binding.tvSisaStok.text = "Stok tersedia: ${barang.stokTersedia} pcs • Rp ${barang.hargaSatuan}/pcs"

            when {
                barang.stokTersedia <= 0 -> {
                    binding.tvBadgeHarga.text = "Habis"
                    binding.cardStatusStok.setCardBackgroundColor(
                        binding.root.context.getColor(com.mypetshop.R.color.danger_surface)
                    )
                    binding.tvBadgeHarga.setTextColor(
                        binding.root.context.getColor(com.mypetshop.R.color.danger_dark)
                    )
                }
                barang.stokTersedia <= Konstanta.BATAS_STOK_MENIPIS -> {
                    binding.tvBadgeHarga.text = "Menipis"
                    binding.cardStatusStok.setCardBackgroundColor(
                        binding.root.context.getColor(com.mypetshop.R.color.danger_surface)
                    )
                    binding.tvBadgeHarga.setTextColor(
                        binding.root.context.getColor(com.mypetshop.R.color.danger_text)
                    )
                }
                else -> {
                    binding.tvBadgeHarga.text = "Ready"
                    binding.cardStatusStok.setCardBackgroundColor(
                        binding.root.context.getColor(com.mypetshop.R.color.teal_surface)
                    )
                    binding.tvBadgeHarga.setTextColor(
                        binding.root.context.getColor(com.mypetshop.R.color.teal_accent)
                    )
                }
            }

            binding.btnItemMutasi.setOnClickListener { listener.onMutasi(barang) }
            binding.btnItemHapus.setOnClickListener { listener.onHapus(barang, position) }
            binding.btnItemRiwayat.setOnClickListener { listener.onRiwayat(barang) }
        }
    }
}
