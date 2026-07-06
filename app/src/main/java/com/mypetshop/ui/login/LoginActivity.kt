package com.mypetshop.ui.login

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mypetshop.MainActivity
import com.mypetshop.data.model.LoginResponse
import com.mypetshop.data.network.RetrofitClient
import com.mypetshop.databinding.ActivityLoginBinding
import com.mypetshop.util.SessionManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        binding.spinnerRole.visibility = View.GONE
//        binding.labelRole.visibility = View.GONE

        binding.btnTogglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                binding.etPassword.transformationMethod = HideReturnsTransformationMethod.getInstance()
                binding.btnTogglePassword.setImageResource(android.R.drawable.ic_secure)
            } else {
                binding.etPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.btnTogglePassword.setImageResource(android.R.drawable.ic_menu_view)
            }
            binding.etPassword.setSelection(binding.etPassword.text.length)
        }

        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username dan password wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            prosesLogin(username, password)
        }
    }

    private fun prosesLogin(username: String, password: String) {

        binding.btnLogin.isEnabled = false
        binding.btnLogin.text = "Memproses..."

        RetrofitClient.apiService.login(username, password)
            .enqueue(object : Callback<LoginResponse> {

                override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                    binding.btnLogin.isEnabled = true
                    binding.btnLogin.text = "Masuk"

                    val body = response.body()
                    if (response.isSuccessful && body != null && body.status && body.data != null) {
                        val idUser = body.data.id_user.toIntOrNull() ?: 0
                        SessionManager.simpanUser(idUser, body.data.username, body.data.role)

                        val intent = Intent(this@LoginActivity, MainActivity::class.java)
                        intent.putExtra("EXTRA_ROLE", body.data.role)
                        intent.putExtra("EXTRA_USERNAME", body.data.username)
                        startActivity(intent)
                        finish()
                    } else {
                        val pesan = body?.message ?: "Login gagal, coba lagi"
                        Toast.makeText(this@LoginActivity, pesan, Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    binding.btnLogin.isEnabled = true
                    binding.btnLogin.text = "Masuk"
                    Toast.makeText(
                        this@LoginActivity,
                        "Tidak bisa terhubung ke server.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}