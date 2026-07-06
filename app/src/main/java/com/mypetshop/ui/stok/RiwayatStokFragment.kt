package com.mypetshop.ui.stok

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.mypetshop.adapter.RiwayatStokAdapter
import com.mypetshop.databinding.FragmentRiwayatStokBinding
import com.mypetshop.model.RiwayatStokModel

class RiwayatStokFragment : Fragment() {

    companion object {
        private const val EXTRA_ID_BARANG = "EXTRA_ID_BARANG"
        private const val EXTRA_NAMA_BARANG = "EXTRA_NAMA_BARANG"

        fun newInstance(idBarang: Int? = null, namaBarang: String? = null): RiwayatStokFragment {
            return RiwayatStokFragment().apply {
                arguments = Bundle().apply {
                    if (idBarang != null) putInt(EXTRA_ID_BARANG, idBarang)
                    if (namaBarang != null) putString(EXTRA_NAMA_BARANG, namaBarang)
                }
            }
        }
    }

    private var _binding: FragmentRiwayatStokBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StokViewModel by activityViewModels()
    private val listRiwayatTampil = ArrayList<RiwayatStokModel>()
    private var idBarangFilter: Int? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRiwayatStokBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val id = arguments?.getInt(EXTRA_ID_BARANG, -1) ?: -1
        idBarangFilter = if (id > 0) id else null
        val nama = arguments?.getString(EXTRA_NAMA_BARANG)
        binding.tvTitleRiwayatStok.text = if (nama != null) "Riwayat: $nama" else "Riwayat Mutasi Stok"

        binding.rvRiwayatStok.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRiwayatStok.adapter = RiwayatStokAdapter(listRiwayatTampil)

        binding.btnKembaliRiwayat.setOnClickListener { parentFragmentManager.popBackStack() }

        viewModel.riwayatStok.observe(viewLifecycleOwner) { list ->
            listRiwayatTampil.clear()
            listRiwayatTampil.addAll(list)
            binding.rvRiwayatStok.adapter?.notifyDataSetChanged()
            binding.tvEmptyRiwayatStok.visibility = if (listRiwayatTampil.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.muatRiwayat(idBarangFilter)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
