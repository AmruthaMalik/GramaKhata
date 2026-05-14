package com.gramakhata.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.gramakhata.R
import com.gramakhata.databinding.ActivityLoginBinding
import com.gramakhata.ui.home.CustomerListActivity
import com.gramakhata.utils.PreferenceHelper

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var preferenceHelper: PreferenceHelper
    private var enteredMpin = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceHelper = PreferenceHelper(this)

        setupUI()
        setupKeypad()
    }

    private fun setupUI() {
        binding.shopNameText.text = preferenceHelper.shopName ?: "Grama-Khata"
        binding.welcomeText.text = "Welcome back, ${preferenceHelper.ownerName ?: "Owner"}"
        
        binding.forgotMpinButton.setOnClickListener {
            Toast.makeText(this, "Please contact support to reset MPIN", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupKeypad() {
        val listener = View.OnClickListener { v ->
            if (v is Button && enteredMpin.length < 4) {
                enteredMpin += v.text
                updateDots()
                if (enteredMpin.length == 4) {
                    verifyMpin()
                }
            }
        }

        // Assign listener to numeric buttons (0-9)
        // In the XML they are just child views of keypadGrid
        for (i in 0 until binding.keypadGrid.childCount) {
            val child = binding.keypadGrid.getChildAt(i)
            if (child is Button && child.id != R.id.forgotMpinButton && child.id != R.id.backspaceButton) {
                child.setOnClickListener(listener)
            }
        }

        binding.backspaceButton.setOnClickListener {
            if (enteredMpin.isNotEmpty()) {
                enteredMpin = enteredMpin.substring(0, enteredMpin.length - 1)
                updateDots()
            }
        }
    }

    private fun updateDots() {
        val dots = arrayOf(binding.dot1, binding.dot2, binding.dot3, binding.dot4)
        for (i in dots.indices) {
            if (i < enteredMpin.length) {
                dots[i].setBackgroundResource(R.drawable.mpin_dot_filled)
            } else {
                dots[i].setBackgroundResource(R.drawable.mpin_dot_empty)
            }
        }
    }

    private fun verifyMpin() {
        if (enteredMpin == preferenceHelper.mpin) {
            preferenceHelper.isLoggedIn = true
            startActivity(Intent(this, CustomerListActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Incorrect MPIN", Toast.LENGTH_SHORT).show()
            enteredMpin = ""
            updateDots()
        }
    }
}
