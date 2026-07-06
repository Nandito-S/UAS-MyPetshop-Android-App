package com.mypetshop.ui.pethotel

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.mypetshop.R
import com.mypetshop.adapter.PethotelAdapter
import com.mypetshop.model.PethotelModel
import com.mypetshop.databinding.FragmentPethotelBinding
import com.mypetshop.util.Konstanta

class PethotelFragment : Fragment() {

    private var _binding: FragmentPethotelBinding? = null
    private val binding get() = _binding!!
    private lateinit var pethotelAdapter: PethotelAdapter
    private val viewModel: PethotelViewModel by activityViewModels()
    private val listHotelTampil = ArrayList<PethotelModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPethotelBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObserver()

        binding.fabTambahPethotel.setOnClickListener {
            val formFragment = FormPethotelFragment()
            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment, formFragment)
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.muatData()
    }

    private fun setupObserver() {
        viewModel.listHotel.observe(viewLifecycleOwner) { list ->
            listHotelTampil.clear()
            listHotelTampil.addAll(list)
            pethotelAdapter.notifyDataSetChanged()
            hitungRingkasanPethotel()
        }

        viewModel.pesan.observe(viewLifecycleOwner) { pesan ->
            if (!pesan.isNullOrEmpty()) {
                Toast.makeText(requireContext(), pesan, Toast.LENGTH_SHORT).show()
                viewModel.pesanSudahDitampilkan()
            }
        }
    }

    private fun hitungRingkasanPethotel() {
        val terisi = listHotelTampil.count { it.status_reservasi == Konstanta.STATUS_CHECKIN }
        binding.tvHotelTerisiCard.text = "$terisi Kandang"
        val totalEstimasi = listHotelTampil.sumOf { it.total_harga }
        binding.tvHotelEstimasi.text = "Rp $totalEstimasi"
    }

    private fun setupRecyclerView() {
        pethotelAdapter = PethotelAdapter(listHotelTampil, object : PethotelAdapter.OnAdapterListener {
            override fun onEdit(hotel: PethotelModel) {
                val formFragment = FormPethotelFragment()
                val bundle = Bundle()
                bundle.putParcelable("EXTRA_DATA_HOTEL", hotel)
                formFragment.arguments = bundle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.nav_host_fragment, formFragment)
                    .addToBackStack(null)
                    .commit()
            }

            override fun onDelete(hotel: PethotelModel, position: Int) {
                konfirmasiHapus(hotel)
            }

            override fun onUbahStatus(hotel: PethotelModel, position: Int) {
                val statusBaru = when (hotel.status_reservasi) {
                    Konstanta.STATUS_MENUNGGU -> Konstanta.STATUS_CHECKIN
                    Konstanta.STATUS_CHECKIN -> Konstanta.STATUS_CHECKOUT
                    else -> hotel.status_reservasi
                }
                viewModel.ubahStatus(hotel, statusBaru)
            }
        })

        binding.rvPethotel.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPethotel.adapter = pethotelAdapter
    }

    private fun konfirmasiHapus(hotel: PethotelModel) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Reservasi")
            .setMessage("Yakin ingin menghapus reservasi \"${hotel.nama_pelanggan}\"?")
            .setPositiveButton("Hapus") { _, _ -> viewModel.hapus(hotel) }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
