package com.mypetshop.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mypetshop.R
import com.mypetshop.model.PethotelModel
import com.mypetshop.databinding.ItemPethotelBinding
import com.mypetshop.util.Konstanta

class PethotelAdapter(
    private val listHotel: ArrayList<PethotelModel>,
    private val listener: OnAdapterListener
) : RecyclerView.Adapter<PethotelAdapter.HotelViewHolder>() {

    interface OnAdapterListener {
        fun onEdit(hotel: PethotelModel)
        fun onDelete(hotel: PethotelModel, position: Int)
        fun onUbahStatus(hotel: PethotelModel, position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val binding = ItemPethotelBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HotelViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        holder.bind(listHotel[position], position)
    }

    override fun getItemCount(): Int = listHotel.size

    inner class HotelViewHolder(private val binding: ItemPethotelBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(hotel: PethotelModel, position: Int) {
            binding.tvNomorUrutHotel.text = (position + 1).toString()
            binding.tvNamaHewanHotel.text = hotel.jenis_hewan

            val totalHari = Konstanta.selisihHari(hotel.tgl_check_in, hotel.tgl_check_out) ?: 1L
            binding.tvDetailKamarHotel.text = "${hotel.jenis_kamar} • Kandang ${hotel.nomor_kandang} (${hotel.jumlah_hewan} Ekor) • ${totalHari} Hari • Rp ${hotel.total_harga}"
            binding.tvStatusHotel.text = hotel.status_reservasi

            val context = binding.root.context
            when (hotel.status_reservasi) {
                Konstanta.STATUS_MENUNGGU -> {
                    binding.cardStatusHotel.setCardBackgroundColor(context.getColor(R.color.danger_surface))
                    binding.tvStatusHotel.setTextColor(context.getColor(R.color.danger_dark))
                    binding.btnUbahStatusHotel.visibility = android.view.View.VISIBLE
                    binding.btnUbahStatusHotel.text = "Check-in"
                    binding.btnUbahStatusHotel.setBackgroundColor(context.getColor(R.color.brand_green))
                }
                Konstanta.STATUS_CHECKIN -> {
                    binding.cardStatusHotel.setCardBackgroundColor(context.getColor(R.color.teal_surface))
                    binding.tvStatusHotel.setTextColor(context.getColor(R.color.teal_accent))
                    binding.btnUbahStatusHotel.visibility = android.view.View.VISIBLE
                    binding.btnUbahStatusHotel.text = "Check-out"
                    binding.btnUbahStatusHotel.setBackgroundColor(context.getColor(R.color.blue_accent))
                }
                else -> {
                    binding.cardStatusHotel.setCardBackgroundColor(context.getColor(R.color.background_soft))
                    binding.tvStatusHotel.setTextColor(context.getColor(R.color.text_secondary))
                    binding.btnUbahStatusHotel.visibility = android.view.View.GONE
                }
            }

            binding.btnHotelEdit.setOnClickListener { listener.onEdit(hotel) }
            binding.btnHotelHapus.setOnClickListener { listener.onDelete(hotel, position) }
            binding.btnUbahStatusHotel.setOnClickListener { listener.onUbahStatus(hotel, position) }
        }
    }
}
