package com.mypetshop.util

import android.content.Context
import android.content.SharedPreferences

object SessionManager {

    private const val PREF_NAME = "mypetshop_session"
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun simpanUser(idUser: Int, username: String, role: String) {
        prefs.edit()
            .putInt("id_user", idUser)
            .putString("username", username)
            .putString("role", role)
            .apply()
    }

    fun getIdUser(): Int = prefs.getInt("id_user", 0)

    fun getUsername(): String = prefs.getString("username", "") ?: ""

    fun getRole(): String = prefs.getString("role", "") ?: ""

    fun sudahLogin(): Boolean = getIdUser() > 0

    fun logout() {
        prefs.edit().clear().apply()
    }
}
