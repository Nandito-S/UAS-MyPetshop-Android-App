package com.mypetshop.ui.laporan

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mypetshop.R
import com.mypetshop.databinding.FragmentDetailLaporanBinding

class DetailLaporanFragment : Fragment() {

    private var _binding: FragmentDetailLaporanBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LaporanViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailLaporanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnKembaliDetail.setOnClickListener { parentFragmentManager.popBackStack() }

        viewModel.riwayatTransaksi.observe(viewLifecycleOwner) { semua ->
            tampilkanRiwayat(semua)
        }
        viewModel.muatRiwayatTransaksi()

        viewModel.pesan.observe(viewLifecycleOwner) { pesan ->
            if (!pesan.isNullOrEmpty()) {
                Toast.makeText(requireContext(), pesan, Toast.LENGTH_SHORT).show()
                viewModel.pesanSudahDitampilkan()
            }
        }
    }

    private fun tampilkanRiwayat(semua: List<BarisTransaksi>) {
        binding.llDaftarTransaksi.removeAllViews()
        if (semua.isEmpty()) {
            binding.tvEmptyDetailLaporan.visibility = View.VISIBLE
            return
        }
        binding.tvEmptyDetailLaporan.visibility = View.GONE
        semua.forEach { binding.llDaftarTransaksi.addView(buatBarisTransaksi(it)) }
    }

    private fun buatBarisTransaksi(data: BarisTransaksi): View {
        val context = requireContext()
        val card = com.google.android.material.card.MaterialCardView(context).apply {
            radius = 32f
            cardElevation = 6f
            useCompatPadding = true
            strokeWidth = 0
            setCardBackgroundColor(resources.getColor(R.color.background_soft, null))
        }
        val lp = android.widget.LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        )
        lp.bottomMargin = 20
        card.layoutParams = lp

        val row = RelativeLayout(context).apply { setPadding(28, 24, 28, 24) }

        val tvJenis = TextView(context).apply {
            id = View.generateViewId()
            text = data.jenis
            setTextColor(resources.getColor(data.warnaRes, null))
            textSize = 11f
            setTypeface(typeface, Typeface.BOLD)
        }
        val tvJudul = TextView(context).apply {
            id = View.generateViewId()
            text = data.judul
            setTextColor(resources.getColor(R.color.text_primary, null))
            textSize = 15f
            setTypeface(typeface, Typeface.BOLD)
            layoutParams = RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { addRule(RelativeLayout.BELOW, tvJenis.id) }
        }
        val tvSub = TextView(context).apply {
            text = "${data.sub} • ${data.tanggal}"
            setTextColor(resources.getColor(R.color.text_secondary, null))
            textSize = 12f
            layoutParams = RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { addRule(RelativeLayout.BELOW, tvJudul.id) }
        }
        val tvHarga = TextView(context).apply {
            text = "Rp ${data.harga}"
            setTextColor(resources.getColor(R.color.green_dark, null))
            textSize = 15f
            setTypeface(typeface, Typeface.BOLD)
            layoutParams = RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                addRule(RelativeLayout.ALIGN_PARENT_END)
                addRule(RelativeLayout.CENTER_VERTICAL)
            }
        }

        row.addView(tvJenis)
        row.addView(tvJudul)
        row.addView(tvSub)
        row.addView(tvHarga)
        card.addView(row)
        return card
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
