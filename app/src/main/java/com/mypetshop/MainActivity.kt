package com.mypetshop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.mypetshop.databinding.ActivityMainBinding
import com.mypetshop.ui.dashboard.DashboardFragment
import com.mypetshop.ui.grooming.GroomingFragment
import com.mypetshop.ui.laporan.LaporanFragment
import com.mypetshop.ui.pethotel.PethotelFragment
import com.mypetshop.ui.stok.StokFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var roleUser = "Pegawai"
    private var usernameUser = "Pengguna"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        roleUser = intent.getStringExtra("EXTRA_ROLE") ?: "Pegawai"
        usernameUser = intent.getStringExtra("EXTRA_USERNAME") ?: "Pengguna"

        if (roleUser == "Pegawai") {
            binding.bottomNavigationView.menu.findItem(R.id.menu_laporan)?.isEnabled = false
        }

        if (savedInstanceState == null) {
            goToDashboard()
        }

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            if (item.itemId == R.id.menu_placeholder) return@setOnItemSelectedListener false

            val selectedFragment: Fragment = when (item.itemId) {
                R.id.menu_stok -> StokFragment()
                R.id.menu_grooming -> GroomingFragment()
                R.id.menu_pethotel -> PethotelFragment()
                R.id.menu_laporan -> LaporanFragment()
                else -> DashboardFragment()
            }
            loadFragment(selectedFragment)
            true
        }

        binding.fabDashboardHome.setOnClickListener {
            for (i in 0 until binding.bottomNavigationView.menu.size()) {
                binding.bottomNavigationView.menu.getItem(i).isChecked = false
            }
            goToDashboard()
        }
    }

    private fun goToDashboard() {
        val dashboardFragment = DashboardFragment().apply {
            arguments = Bundle().apply {
                putString("ROLE_USER", roleUser)
                putString("USERNAME_USER", usernameUser)
            }
        }
        loadFragment(dashboardFragment)
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment)
            .commit()
    }
}
