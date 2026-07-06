package com.mypetshop.ui.stok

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
import com.mypetshop.adapter.StokAdapter
import com.mypetshop.databinding.FragmentStokBinding
import com.mypetshop.model.BarangModel

class StokFragment : Fragment() {

    private var _binding: FragmentStokBinding? = null
    private val binding get() = _binding!!
    private lateinit var stokAdapter: StokAdapter
    private val viewModel: StokViewModel by activityViewModels()
    private val listBarangTampil = ArrayList<BarangModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStokBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupPencarian()
        setupObserver()

        binding.fabTambahStok.setOnClickListener {
            bukaFormStok(null)
        }

        binding.btnLihatRiwayat.setOnClickListener {
            bukaRiwayatStok(null)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.muatData()
    }

    private fun setupObserver() {
        viewModel.listBarang.observe(viewLifecycleOwner) { list ->
            listBarangTampil.clear()
            listBarangTampil.addAll(list)
            stokAdapter.notifyDataSetChanged()
            binding.tvEmptyStok.visibility = if (listBarangTampil.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.pesan.observe(viewLifecycleOwner) { pesan ->
            if (!pesan.isNullOrEmpty()) {
                Toast.makeText(requireContext(), pesan, Toast.LENGTH_SHORT).show()
                viewModel.pesanSudahDitampilkan()
            }
        }
    }

    private fun setupRecyclerView() {
        stokAdapter = StokAdapter(listBarangTampil, object : StokAdapter.OnAdapterListener {
            override fun onMutasi(barang: BarangModel) {
                bukaFormStok(barang)
            }

            override fun onHapus(barang: BarangModel, position: Int) {
                konfirmasiHapus(barang)
            }

            override fun onRiwayat(barang: BarangModel) {
                bukaRiwayatStok(barang)
            }
        })

        binding.rvStokBarang.layoutManager = LinearLayoutManager(requireContext())
        binding.rvStokBarang.adapter = stokAdapter
    }

    private fun setupPencarian() {
        binding.etSearchProduk.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.muatData(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    private fun bukaFormStok(barang: BarangModel?) {
        val formFragment = FormStokFragment()
        if (barang != null) {
            formFragment.arguments = Bundle().apply {
                putParcelable("EXTRA_DATA_BARANG", barang)
            }
        }
        parentFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, formFragment)
            .addToBackStack(null)
            .commit()
    }

    private fun bukaRiwayatStok(barang: BarangModel?) {
        val riwayatFragment = RiwayatStokFragment.newInstance(barang?.idBarang, barang?.namaBarang)
        parentFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, riwayatFragment)
            .addToBackStack(null)
            .commit()
    }

    private fun konfirmasiHapus(barang: BarangModel) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Barang")
            .setMessage("Yakin ingin menghapus \"${barang.namaBarang}\" dari daftar stok?")
            .setPositiveButton("Hapus") { _, _ ->
                viewModel.hapusBarang(barang)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
