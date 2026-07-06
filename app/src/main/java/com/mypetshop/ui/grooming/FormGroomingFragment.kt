package com.mypetshop.ui.grooming

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mypetshop.model.GroomingModel
import com.mypetshop.databinding.FragmentFormGroomingBinding
import com.mypetshop.util.Konstanta
import com.mypetshop.util.SessionManager

class FormGroomingFragment : Fragment() {

    private var _binding: FragmentFormGroomingBinding? = null
    private val binding get() = _binding!!
    private var groomingData: GroomingModel? = null
    private val viewModel: GroomingViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormGroomingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            groomingData = it.getParcelable("EXTRA_DATA_GROOMING")
        }

        val listHewan = arrayOf("Kucing", "Anjing", "Kelinci")
        val adapterHewan = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listHewan)
        binding.actvJenisHewanGrooming.setAdapter(adapterHewan)

        val listLayanan = Konstanta.hargaLayananGrooming.keys.toTypedArray()
        val adapterLayanan = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listLayanan)
        binding.actvJenisLayananGrooming.setAdapter(adapterLayanan)

        val listStatus = Konstanta.statusGrooming
        val adapterStatus = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listStatus)
        binding.actvStatusAntrianGrooming.setAdapter(adapterStatus)

        val data = groomingData
        if (data != null) {
            binding.tvTitleFormGrooming.text = "Edit Antrean Grooming"
            binding.etFormGroomingPelanggan.setText(data.nama_pelanggan)
            binding.actvJenisHewanGrooming.setText(data.jenis_hewan, false)
            binding.etFormGroomingJumlahHewan.setText(data.jumlah_hewan.toString())
            binding.actvJenisLayananGrooming.setText(data.jenis_layanan, false)
            binding.actvStatusAntrianGrooming.setText(data.status_antrian, false)
            hitungTotalBiayaGrooming()
        } else {
            binding.actvStatusAntrianGrooming.setText(Konstanta.STATUS_GROOMING_MENUNGGU, false)
        }

        binding.actvJenisLayananGrooming.setOnItemClickListener { _, _, _, _ -> hitungTotalBiayaGrooming() }

        binding.btnBatalGrooming.setOnClickListener { parentFragmentManager.popBackStack() }
        binding.btnSimpanGrooming.setOnClickListener { prosesSimpanGrooming() }
    }

    private fun hitungTotalBiayaGrooming() {
        val layanan = binding.actvJenisLayananGrooming.text.toString()
        val jumlahHewan = binding.etFormGroomingJumlahHewan.text.toString().toIntOrNull() ?: 1
        val harga = Konstanta.hargaLayananGrooming[layanan] ?: 0
        binding.tvFormTotalHargaGrooming.text = "Rp ${harga * jumlahHewan}"
    }

    private fun prosesSimpanGrooming() {
        val nama = binding.etFormGroomingPelanggan.text.toString().trim()
        val hewan = binding.actvJenisHewanGrooming.text.toString()
        val jumlahStr = binding.etFormGroomingJumlahHewan.text.toString().trim()
        val layanan = binding.actvJenisLayananGrooming.text.toString()
        val status = binding.actvStatusAntrianGrooming.text.toString()

        if (nama.isEmpty() || hewan.isEmpty() || jumlahStr.isEmpty() || layanan.isEmpty() || status.isEmpty()) {
            Toast.makeText(requireContext(), "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val jumlah = jumlahStr.toIntOrNull() ?: 0

        val idUser = SessionManager.getIdUser()
        if (idUser <= 0) {
            Toast.makeText(requireContext(), "Sesi login tidak valid, silakan login ulang", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.simpan(groomingData, nama, hewan, jumlah, layanan, status, idUser)
        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
