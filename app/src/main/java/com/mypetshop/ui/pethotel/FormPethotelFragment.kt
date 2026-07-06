package com.mypetshop.ui.pethotel

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mypetshop.model.PethotelModel
import com.mypetshop.databinding.FragmentFormPethotelBinding
import com.mypetshop.util.Konstanta
import com.mypetshop.util.SessionManager
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class FormPethotelFragment : Fragment() {

    private var _binding: FragmentFormPethotelBinding? = null
    private val binding get() = _binding!!
    private var hotelData: PethotelModel? = null
    private val calendar = Calendar.getInstance()
    private val viewModel: PethotelViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormPethotelBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            hotelData = it.getParcelable("EXTRA_DATA_HOTEL")
        }

        val listHewan = arrayOf("Kucing", "Anjing", "Kelinci")
        val adapterHewan = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listHewan)
        binding.actvJenisHewanHotel.setAdapter(adapterHewan)

        val listKamar = Konstanta.hargaKamarPethotel.keys.toTypedArray()
        val adapterKamar = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listKamar)
        binding.actvJenisKamarHotel.setAdapter(adapterKamar)

        val data = hotelData
        if (data != null) {
            binding.tvTitleFormPethotel.text = "Edit Booking Pet Hotel"
            binding.etFormHotelPelanggan.setText(data.nama_pelanggan)
            binding.actvJenisHewanHotel.setText(data.jenis_hewan, false)
            binding.etFormHotelJumlahHewan.setText(data.jumlah_hewan.toString())
            binding.etFormHotelNomorKandang.setText(data.nomor_kandang)
            binding.actvJenisKamarHotel.setText(data.jenis_kamar, false)
            binding.etFormHotelTglCheckIn.setText(data.tgl_check_in)
            binding.etFormHotelTglCheckOut.setText(data.tgl_check_out)
            hitungTotalBiayaHotel()
        }

        binding.etFormHotelTglCheckIn.setOnClickListener { showDatePicker { tgl -> binding.etFormHotelTglCheckIn.setText(tgl) } }
        binding.etFormHotelTglCheckOut.setOnClickListener { showDatePicker { tgl -> binding.etFormHotelTglCheckOut.setText(tgl) } }

        binding.actvJenisKamarHotel.setOnItemClickListener { _, _, _, _ -> hitungTotalBiayaHotel() }

        val hitungWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { hitungTotalBiayaHotel() }
            override fun afterTextChanged(s: Editable?) {}
        }
        binding.etFormHotelJumlahHewan.addTextChangedListener(hitungWatcher)
        binding.etFormHotelTglCheckIn.addTextChangedListener(hitungWatcher)
        binding.etFormHotelTglCheckOut.addTextChangedListener(hitungWatcher)

        binding.btnBatalPethotel.setOnClickListener { parentFragmentManager.popBackStack() }
        binding.btnSimpanPethotel.setOnClickListener { prosesSimpanHotel() }
    }

    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance().apply { set(year, month, dayOfMonth) }
                val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                onDateSelected(format.format(selectedDate.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun hitungTotalBiayaHotel() {
        val kamar = binding.actvJenisKamarHotel.text.toString()
        val jumlahStr = binding.etFormHotelJumlahHewan.text.toString()
        val checkInStr = binding.etFormHotelTglCheckIn.text.toString()
        val checkOutStr = binding.etFormHotelTglCheckOut.text.toString()

        val hargaPerHari = Konstanta.hargaKamarPethotel[kamar] ?: 0
        val jumlahHewan = jumlahStr.toIntOrNull() ?: 0
        val hari = Konstanta.selisihHari(checkInStr, checkOutStr)

        val totalBiaya = if (hari != null) hargaPerHari * jumlahHewan * hari.toInt() else 0
        binding.tvFormTotalHargaPethotel.text = "Rp $totalBiaya"
    }

    private fun prosesSimpanHotel() {
        val nama = binding.etFormHotelPelanggan.text.toString().trim()
        val hewan = binding.actvJenisHewanHotel.text.toString()
        val jumlahStr = binding.etFormHotelJumlahHewan.text.toString().trim()
        val kandang = binding.etFormHotelNomorKandang.text.toString().trim()
        val kamar = binding.actvJenisKamarHotel.text.toString()
        val checkIn = binding.etFormHotelTglCheckIn.text.toString()
        val checkOut = binding.etFormHotelTglCheckOut.text.toString()
        val totalHarga = binding.tvFormTotalHargaPethotel.text.toString().replace("Rp ", "").toIntOrNull() ?: 0

        if (nama.isEmpty() || hewan.isEmpty() || jumlahStr.isEmpty() || kandang.isEmpty() || kamar.isEmpty() || checkIn.isEmpty() || checkOut.isEmpty()) {
            Toast.makeText(requireContext(), "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val jumlah = jumlahStr.toIntOrNull() ?: 0

        val idUser = SessionManager.getIdUser()
        if (idUser <= 0) {
            Toast.makeText(requireContext(), "Sesi login tidak valid, silakan login ulang", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.simpan(hotelData, nama, hewan, jumlah, kandang, kamar, checkIn, checkOut, totalHarga, idUser)
        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
