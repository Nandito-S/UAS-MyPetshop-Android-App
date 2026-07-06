package com.mypetshop.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mypetshop.R
import com.mypetshop.model.GroomingModel
import com.mypetshop.databinding.ItemGroomingBinding
import com.mypetshop.util.Konstanta

class GroomingAdapter(
    private val listGrooming: ArrayList<GroomingModel>,
    private val listener: OnAdapterListener
) : RecyclerView.Adapter<GroomingAdapter.GroomingViewHolder>() {

    interface OnAdapterListener {
        fun onEdit(grooming: GroomingModel)
        fun onDelete(grooming: GroomingModel, position: Int)
        fun onUbahStatus(grooming: GroomingModel, position: Int)
        fun onBatal(grooming: GroomingModel, position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroomingViewHolder {
        val binding = ItemGroomingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GroomingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GroomingViewHolder, position: Int) {
        holder.bind(listGrooming[position], position)
    }

    override fun getItemCount(): Int = listGrooming.size

    inner class GroomingViewHolder(private val binding: ItemGroomingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(grooming: GroomingModel, position: Int) {
            binding.tvNomorAntrean.text = (position + 1).toString()
            binding.tvNamaPelangganGrooming.text = grooming.nama_pelanggan

            val hargaSatuan = Konstanta.hargaLayananGrooming[grooming.jenis_layanan] ?: 0
            val totalHarga = hargaSatuan * grooming.jumlah_hewan

            binding.tvDetailGrooming.text = "${grooming.jenis_hewan} • ${grooming.jenis_layanan} (${grooming.jumlah_hewan} Ekor) • Rp $totalHarga"
            binding.tvStatusGrooming.text = grooming.status_antrian

            val context = binding.root.context
            when (grooming.status_antrian) {
                Konstanta.STATUS_GROOMING_MENUNGGU -> {
                    binding.cardStatusGrooming.setCardBackgroundColor(context.getColor(R.color.danger_surface))
                    binding.tvStatusGrooming.setTextColor(context.getColor(R.color.danger_dark))
                    binding.btnUbahStatusGrooming.visibility = View.VISIBLE
                    binding.btnUbahStatusGrooming.text = "Proses"
                    binding.btnUbahStatusGrooming.backgroundTintList =
                        android.content.res.ColorStateList.valueOf(context.getColor(R.color.blue_accent))
                    binding.btnBatalGrooming.visibility = View.VISIBLE
                }
                Konstanta.STATUS_GROOMING_PROSES -> {
                    binding.cardStatusGrooming.setCardBackgroundColor(context.getColor(R.color.blue_surface))
                    binding.tvStatusGrooming.setTextColor(context.getColor(R.color.blue_accent))
                    binding.btnUbahStatusGrooming.visibility = View.VISIBLE
                    binding.btnUbahStatusGrooming.text = "Selesai"
                    binding.btnUbahStatusGrooming.backgroundTintList =
                        android.content.res.ColorStateList.valueOf(context.getColor(R.color.brand_green))
                    binding.btnBatalGrooming.visibility = View.VISIBLE
                }
                Konstanta.STATUS_GROOMING_SELESAI -> {
                    binding.cardStatusGrooming.setCardBackgroundColor(context.getColor(R.color.green_surface))
                    binding.tvStatusGrooming.setTextColor(context.getColor(R.color.green_accent))
                    binding.btnUbahStatusGrooming.visibility = View.GONE
                    binding.btnBatalGrooming.visibility = View.GONE
                }
                else -> {
                    binding.cardStatusGrooming.setCardBackgroundColor(context.getColor(R.color.background_soft))
                    binding.tvStatusGrooming.setTextColor(context.getColor(R.color.text_secondary))
                    binding.btnUbahStatusGrooming.visibility = View.GONE
                    binding.btnBatalGrooming.visibility = View.GONE
                }
            }

            binding.btnItemEdit.setOnClickListener { listener.onEdit(grooming) }
            binding.btnItemHapus.setOnClickListener { listener.onDelete(grooming, position) }
            binding.btnUbahStatusGrooming.setOnClickListener { listener.onUbahStatus(grooming, position) }
            binding.btnBatalGrooming.setOnClickListener { listener.onBatal(grooming, position) }
        }
    }
}
