package com.mypetshop

import android.app.Application
import com.mypetshop.util.SessionManager

class MyPetshopApp : Application() {
    override fun onCreate() {
        super.onCreate()
        SessionManager.init(this)
    }
}
