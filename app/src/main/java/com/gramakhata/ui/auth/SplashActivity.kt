package com.gramakhata.ui.auth

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.gramakhata.databinding.ActivitySplashBinding
import com.gramakhata.ui.home.CustomerListActivity
import com.gramakhata.utils.PreferenceHelper

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private lateinit var preferenceHelper: PreferenceHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceHelper = PreferenceHelper(this)

        Handler(Looper.getMainLooper()).postDelayed({
            navigate()
        }, 2000)
    }

    private fun navigate() {
        val intent = if (preferenceHelper.isFirstLaunch) {
            Intent(this, ShopSetupActivity::class.java)
        } else {
            Intent(this, LoginActivity::class.java)
        }
        startActivity(intent)
        finish()
    }
}
