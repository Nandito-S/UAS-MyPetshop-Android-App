package com.mypetshop.ui.dashboard

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mypetshop.R
import com.mypetshop.databinding.FragmentDashboardBinding
import com.mypetshop.model.BarangModel

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val username = arguments?.getString("USERNAME_USER") ?: "Pengguna"
        binding.tvGreeting.text = "Halo, $username "

        viewModel.ringkasan.observe(viewLifecycleOwner) { ringkasan ->
            binding.tvTotalProduk.text = ringkasan.totalProduk.toString()
            binding.tvStokMenipisCount.text = ringkasan.barangMenipis.size.toString()
            binding.tvAntreanGrooming.text = "${ringkasan.antreanGrooming} Antrean"
            binding.tvPethotelTerisi.text = "${ringkasan.kandangTerisi} Kandang"

            if (ringkasan.barangMenipis.isNotEmpty()) {
                binding.cardPeringatanStok.visibility = View.VISIBLE
                val nama = ringkasan.barangMenipis.take(2).joinToString(", ") { it.namaBarang }
                val sisa = if (ringkasan.barangMenipis.size > 2) " dan ${ringkasan.barangMenipis.size - 2} lainnya" else ""
                binding.tvPeringatanStokDetail.text = "$nama$sisa hampir habis, segera lakukan mutasi masuk."
            } else {
                binding.cardPeringatanStok.visibility = View.GONE
            }

            tampilkanDaftarStokMenipis(ringkasan.barangMenipis)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.muatData()
    }

    private fun tampilkanDaftarStokMenipis(barangMenipis: List<BarangModel>) {
        binding.llStokMenipisList.removeAllViews()
        if (barangMenipis.isEmpty()) {
            binding.llStokMenipisList.addView(buatTextViewKosong())
            return
        }
        barangMenipis.forEachIndexed { index, barang ->
            binding.llStokMenipisList.addView(buatBarisStokMenipis(barang.namaBarang, barang.stokTersedia))
            if (index != barangMenipis.lastIndex) binding.llStokMenipisList.addView(buatDivider())
        }
    }

    private fun buatTextViewKosong(): View = TextView(requireContext()).apply {
        text = "Semua stok aman, tidak ada yang menipis."
        setTextColor(resources.getColor(R.color.text_secondary, null))
        textSize = 13f
        setPadding(24, 24, 24, 24)
    }

    private fun buatDivider(): View = View(requireContext()).apply {
        layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 2)
        setBackgroundColor(resources.getColor(R.color.background_soft, null))
    }

    private fun buatBarisStokMenipis(nama: String, sisa: Int): View {
        val context = requireContext()
        val row = RelativeLayout(context).apply {
            layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            setPadding(24, 24, 24, 24)
        }
        val tvNama = TextView(context).apply {
            id = View.generateViewId()
            text = nama
            setTextColor(resources.getColor(R.color.text_primary, null))
            textSize = 14f
            setTypeface(typeface, Typeface.BOLD)
        }
        val tvSisa = TextView(context).apply {
            text = "Sisa $sisa pcs"
            setTextColor(resources.getColor(R.color.danger_dark, null))
            textSize = 13f
            setTypeface(typeface, Typeface.BOLD)
            layoutParams = RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { addRule(RelativeLayout.ALIGN_PARENT_END) }
        }
        row.addView(tvNama)
        row.addView(tvSisa)
        return row
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
