package com.mypetshop.ui.grooming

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
import com.mypetshop.adapter.GroomingAdapter
import com.mypetshop.model.GroomingModel
import com.mypetshop.databinding.FragmentGroomingBinding
import com.mypetshop.util.Konstanta

class GroomingFragment : Fragment() {

    private var _binding: FragmentGroomingBinding? = null
    private val binding get() = _binding!!
    private lateinit var groomingAdapter: GroomingAdapter
    private val viewModel: GroomingViewModel by activityViewModels()
    private val listGroomingTampil = ArrayList<GroomingModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGroomingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObserver()

        binding.fabTambahGrooming.setOnClickListener {
            val formFragment = FormGroomingFragment()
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
        viewModel.listGrooming.observe(viewLifecycleOwner) { list ->
            listGroomingTampil.clear()
            listGroomingTampil.addAll(list)
            groomingAdapter.notifyDataSetChanged()
            hitungRingkasanGrooming()
        }

        viewModel.pesan.observe(viewLifecycleOwner) { pesan ->
            if (!pesan.isNullOrEmpty()) {
                Toast.makeText(requireContext(), pesan, Toast.LENGTH_SHORT).show()
                viewModel.pesanSudahDitampilkan()
            }
        }
    }

    private fun hitungRingkasanGrooming() {
        val antreanAktif = listGroomingTampil.count {
            it.status_antrian == Konstanta.STATUS_GROOMING_MENUNGGU ||
                it.status_antrian == Konstanta.STATUS_GROOMING_PROSES
        }
        binding.tvGroomingAntreanAktif.text = "$antreanAktif Pelanggan"

        val totalEstimasi = listGroomingTampil
            .filter { it.status_antrian != Konstanta.STATUS_GROOMING_BATAL }
            .sumOf { grooming -> (Konstanta.hargaLayananGrooming[grooming.jenis_layanan] ?: 0) * grooming.jumlah_hewan }
        binding.tvGroomingEstimasi.text = "Rp $totalEstimasi"
    }

    private fun setupRecyclerView() {
        groomingAdapter = GroomingAdapter(listGroomingTampil, object : GroomingAdapter.OnAdapterListener {
            override fun onEdit(grooming: GroomingModel) {
                val formFragment = FormGroomingFragment()
                val bundle = Bundle()
                bundle.putParcelable("EXTRA_DATA_GROOMING", grooming)
                formFragment.arguments = bundle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.nav_host_fragment, formFragment)
                    .addToBackStack(null)
                    .commit()
            }

            override fun onDelete(grooming: GroomingModel, position: Int) {
                konfirmasiHapus(grooming)
            }

            override fun onUbahStatus(grooming: GroomingModel, position: Int) {
                val statusBaru = when (grooming.status_antrian) {
                    Konstanta.STATUS_GROOMING_MENUNGGU -> Konstanta.STATUS_GROOMING_PROSES
                    Konstanta.STATUS_GROOMING_PROSES -> Konstanta.STATUS_GROOMING_SELESAI
                    else -> grooming.status_antrian
                }
                viewModel.ubahStatus(grooming, statusBaru)
            }

            override fun onBatal(grooming: GroomingModel, position: Int) {
                viewModel.ubahStatus(grooming, Konstanta.STATUS_GROOMING_BATAL)
            }
        })

        binding.rvGrooming.layoutManager = LinearLayoutManager(requireContext())
        binding.rvGrooming.adapter = groomingAdapter
    }

    private fun konfirmasiHapus(grooming: GroomingModel) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Antrean")
            .setMessage("Yakin ingin menghapus antrean \"${grooming.nama_pelanggan}\"?")
            .setPositiveButton("Hapus") { _, _ -> viewModel.hapus(grooming) }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
