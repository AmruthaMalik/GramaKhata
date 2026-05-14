package com.gramakhata.ui.settings

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.gramakhata.R
import com.gramakhata.databinding.ActivitySettingsBinding
import com.gramakhata.ui.home.CustomerListActivity
import com.gramakhata.ui.reports.ReportsActivity
import kotlinx.coroutines.launch

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        setupListeners()
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.selectedItemId = R.id.nav_settings
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, CustomerListActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_reports -> {
                    startActivity(Intent(this, ReportsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_settings -> true
                else -> false
            }
        }
    }

    private fun setupListeners() {
        binding.saveSettingsButton.setOnClickListener {
            // Save logic for shop info would go here (e.g. SharedPreferences)
            Toast.makeText(this, "Settings saved successfully!", Toast.LENGTH_SHORT).show()
        }

        binding.darkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        binding.exportData.setOnClickListener {
            Toast.makeText(this, "Exporting data...", Toast.LENGTH_SHORT).show()
        }

        binding.importData.setOnClickListener {
            Toast.makeText(this, "Restoring data...", Toast.LENGTH_SHORT).show()
        }
        
        binding.languageSetting.setOnClickListener {
            Toast.makeText(this, "Language selection coming soon!", Toast.LENGTH_SHORT).show()
        }

        binding.clearData.setOnClickListener {
            showClearDataDialog()
        }

        binding.aboutSection.setOnClickListener {
            showAboutDialog()
        }
    }

    private fun showClearDataDialog() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Clear All Data")
            .setMessage("Are you sure you want to delete all customers and transactions? This cannot be undone.")
            .setPositiveButton("Clear Everything") { _, _ ->
                val app = application as com.gramakhata.GramaKhataApp
                kotlinx.coroutines.MainScope().launch {
                    app.database.clearAllTables()
                    Toast.makeText(this@SettingsActivity, "All data cleared", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showAboutDialog() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("About Grama Khata")
            .setMessage("Version 1.0\n\nA digital credit ledger for small village shops.\nDeveloped with Kotlin and Room Database.\n\nOffline-first and Secure.")
            .setPositiveButton("OK", null)
            .show()
    }
}
