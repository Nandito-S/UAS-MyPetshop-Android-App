package com.mypetshop.ui.laporan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mypetshop.R
import com.mypetshop.databinding.FragmentLaporanBinding
import java.text.SimpleDateFormat
import java.util.Locale

class LaporanFragment : Fragment() {

    private var _binding: FragmentLaporanBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LaporanViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLaporanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val namaBulan = SimpleDateFormat("MMMM yyyy", Locale("id", "ID")).format(java.util.Calendar.getInstance().time)
        binding.tvPeriodeLaporan.text = "Periode: $namaBulan"

        viewModel.laporan.observe(viewLifecycleOwner) { laporan ->
            binding.tvJumlahTransaksiBarang.text = "${laporan.jumlahBarang} transaksi"
            binding.tvTotalBarang.text = "Rp ${laporan.totalBarang}"
            binding.tvJumlahTransaksiGrooming.text = "${laporan.jumlahGrooming} transaksi"
            binding.tvTotalGrooming.text = "Rp ${laporan.totalGrooming}"
            binding.tvJumlahTransaksiHotel.text = "${laporan.jumlahHotel} transaksi"
            binding.tvTotalHotel.text = "Rp ${laporan.totalHotel}"
            binding.tvTotalKeseluruhan.text = "Rp ${laporan.totalKeseluruhan}"
        }

        viewModel.pesan.observe(viewLifecycleOwner) { pesan ->
            if (!pesan.isNullOrEmpty()) {
                Toast.makeText(requireContext(), pesan, Toast.LENGTH_SHORT).show()
                viewModel.pesanSudahDitampilkan()
            }
        }

        binding.btnLihatRincian.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment, DetailLaporanFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.muatLaporanBulanIni()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
