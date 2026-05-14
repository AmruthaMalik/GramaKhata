package com.gramakhata.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.gramakhata.databinding.ActivityShopSetupBinding
import com.gramakhata.ui.home.CustomerListActivity
import com.gramakhata.utils.PreferenceHelper

class ShopSetupActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShopSetupBinding
    private lateinit var preferenceHelper: PreferenceHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShopSetupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceHelper = PreferenceHelper(this)

        binding.setupButton.setOnClickListener {
            validateAndSave()
        }
    }

    private fun validateAndSave() {
        val shopName = binding.shopNameEdit.text.toString().trim()
        val ownerName = binding.ownerNameEdit.text.toString().trim()
        val mobile = binding.mobileEdit.text.toString().trim()
        val mpin = binding.mpinEdit.text.toString().trim()
        val confirmMpin = binding.confirmMpinEdit.text.toString().trim()

        if (shopName.isEmpty() || ownerName.isEmpty() || mobile.length < 10 || mpin.length < 4) {
            Toast.makeText(this, "Please fill all details correctly", Toast.LENGTH_SHORT).show()
            return
        }

        if (mpin != confirmMpin) {
            Toast.makeText(this, "MPINs do not match", Toast.LENGTH_SHORT).show()
            return
        }

        preferenceHelper.apply {
            this.shopName = shopName
            this.ownerName = ownerName
            this.mobileNumber = mobile
            this.mpin = mpin
            this.isFirstLaunch = false
            this.isLoggedIn = true
        }

        startActivity(Intent(this, CustomerListActivity::class.java))
        finish()
    }
}
