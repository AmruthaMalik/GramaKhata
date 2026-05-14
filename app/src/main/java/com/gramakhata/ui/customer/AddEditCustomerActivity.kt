package com.gramakhata.ui.customer

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.gramakhata.GramaKhataApp
import com.gramakhata.data.entity.Customer
import com.gramakhata.databinding.ActivityAddEditCustomerBinding
import com.gramakhata.ui.home.CustomerViewModel
import com.gramakhata.ui.home.CustomerViewModelFactory
import kotlinx.coroutines.launch

class AddEditCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditCustomerBinding
    private val viewModel: CustomerViewModel by viewModels {
        val app = application as GramaKhataApp
        CustomerViewModelFactory(app, app.customerRepository, app.transactionRepository)
    }

    private var customerId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditCustomerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        customerId = intent.getIntExtra("CUSTOMER_ID", -1)
        if (customerId != -1) {
            binding.screenTitle.text = "Edit Customer"
            binding.saveButton.text = "Update Customer"
            loadCustomerData()
        }

        setupListeners()
    }

    private fun loadCustomerData() {
        lifecycleScope.launch {
            val customer = (application as GramaKhataApp).customerRepository.getCustomerById(customerId)
            customer?.let {
                binding.nameEditText.setText(it.name)
                binding.phoneEditText.setText(it.phone)
                binding.addressEditText.setText(it.address)
                binding.notesEditText.setText(it.notes)
            }
        }
    }

    private fun setupListeners() {
        binding.saveButton.setOnClickListener {
            saveCustomer()
        }

        binding.cancelButton.setOnClickListener {
            finish()
        }

        binding.editPhotoFab.setOnClickListener {
            // Implementation for photo picker would go here
            Toast.makeText(this, "Photo picker coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun saveCustomer() {
        val name = binding.nameEditText.text.toString().trim()
        val phone = binding.phoneEditText.text.toString().trim()
        val address = binding.addressEditText.text.toString().trim()
        val notes = binding.notesEditText.text.toString().trim()

        if (name.isEmpty()) {
            binding.nameLayout.error = "Name is required"
            return
        }
        if (phone.isEmpty()) {
            binding.phoneLayout.error = "Phone number is required"
            return
        }

        val customer = Customer(
            id = if (customerId == -1) 0 else customerId,
            name = name,
            phone = phone,
            address = address,
            notes = notes,
            createdAt = if (customerId == -1) System.currentTimeMillis() else 0 // Simplified for now
        )

        lifecycleScope.launch {
            if (customerId == -1) {
                (application as GramaKhataApp).customerRepository.insert(customer)
            } else {
                (application as GramaKhataApp).customerRepository.update(customer)
            }
            Toast.makeText(this@AddEditCustomerActivity, "Customer saved!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
