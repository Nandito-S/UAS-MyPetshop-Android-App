package com.mypetshop.ui.stok

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mypetshop.databinding.FragmentFormStokBinding
import com.mypetshop.model.BarangModel
import com.mypetshop.util.Konstanta
import com.mypetshop.util.SessionManager

class FormStokFragment : Fragment() {

    private var _binding: FragmentFormStokBinding? = null
    private val binding get() = _binding!!
    private var barangData: BarangModel? = null
    private val viewModel: StokViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormStokBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            barangData = it.getParcelable("EXTRA_DATA_BARANG")
        }

        val adapterKategori = ArrayAdapter(
            requireContext(), android.R.layout.simple_dropdown_item_1line, Konstanta.kategoriBarangKeluar
        )
        binding.actvAlasanKeluar.setAdapter(adapterKategori)

        val data = barangData
        if (data != null) {
            siapkanModeMutasi(data)
        } else {
            siapkanModeTambahBaru()
        }

        binding.rgJenisMutasi.setOnCheckedChangeListener { _, checkedId ->
            val isKeluar = checkedId == binding.rbBarangKeluar.id
            binding.tilAlasanKeluar.visibility = if (isKeluar) View.VISIBLE else View.GONE
            hitungTotalMutasi()
        }

        binding.etFormJumlahMutasi.addTextChangedListener(afterChanged = { hitungTotalMutasi() })
        binding.etFormHargaSatuan.addTextChangedListener(afterChanged = { hitungTotalMutasi() })

        binding.btnBatalStok.setOnClickListener { parentFragmentManager.popBackStack() }
        binding.btnSimpanStok.setOnClickListener { prosesSimpan() }
    }

    private fun siapkanModeTambahBaru() {
        binding.tvTitleFormStok.text = "Tambah Barang Baru"
        binding.tvStokSaatIni.visibility = View.GONE
        binding.llJenisMutasiContainer.visibility = View.GONE
        binding.tilAlasanKeluar.visibility = View.GONE
        binding.tilJumlahMutasi.hint = "Stok Awal"
        binding.btnSimpanStok.text = "Simpan Barang"
    }

    private fun siapkanModeMutasi(data: BarangModel) {
        binding.tvTitleFormStok.text = "Catat Mutasi Stok"
        binding.tvStokSaatIni.visibility = View.VISIBLE
        binding.tvStokSaatIni.text = "Stok saat ini: ${data.stokTersedia} pcs"
        binding.tilJumlahMutasi.hint = "Jumlah Mutasi"
        binding.btnSimpanStok.text = "Simpan Mutasi"

        binding.etFormNamaBarang.setText(data.namaBarang)
        binding.etFormNamaBarang.isEnabled = false
        binding.etFormHargaSatuan.setText(data.hargaSatuan.toString())
        hitungTotalMutasi()
    }

    private fun hitungTotalMutasi() {
        val jumlah = binding.etFormJumlahMutasi.text.toString().toIntOrNull() ?: 0
        val harga = binding.etFormHargaSatuan.text.toString().toIntOrNull() ?: 0
        binding.tvFormTotalHargaMutasi.text = "Rp ${jumlah * harga}"
    }

    private fun prosesSimpan() {
        val nama = binding.etFormNamaBarang.text.toString().trim()
        val hargaStr = binding.etFormHargaSatuan.text.toString().trim()
        val jumlahStr = binding.etFormJumlahMutasi.text.toString().trim()

        if (nama.isEmpty() || hargaStr.isEmpty() || jumlahStr.isEmpty()) {
            Toast.makeText(requireContext(), "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val harga = hargaStr.toIntOrNull() ?: 0
        val jumlah = jumlahStr.toIntOrNull() ?: 0
        if (jumlah <= 0) {
            Toast.makeText(requireContext(), "Jumlah harus lebih dari 0", Toast.LENGTH_SHORT).show()
            return
        }

        val idUser = SessionManager.getIdUser()
        if (idUser <= 0) {
            Toast.makeText(requireContext(), "Sesi login tidak valid, silakan login ulang", Toast.LENGTH_SHORT).show()
            return
        }

        val data = barangData
        if (data == null) {
            viewModel.tambahBarangBaru(nama, jumlah, harga, idUser)
            parentFragmentManager.popBackStack()
            return
        }

        val isKeluar = binding.rgJenisMutasi.checkedRadioButtonId == binding.rbBarangKeluar.id
        val kategoriKeluar = binding.actvAlasanKeluar.text.toString()

        if (isKeluar && kategoriKeluar.isEmpty()) {
            Toast.makeText(requireContext(), "Pilih kategori barang keluar!", Toast.LENGTH_SHORT).show()
            return
        }
        viewModel.catatMutasi(data, jumlah, harga, isKeluar, kategoriKeluar, idUser)
        parentFragmentManager.popBackStack()
    }

    private fun android.widget.EditText.addTextChangedListener(afterChanged: () -> Unit) {
        this.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) = afterChanged()
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
