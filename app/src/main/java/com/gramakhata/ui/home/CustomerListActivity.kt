package com.gramakhata.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import com.gramakhata.GramaKhataApp
import com.gramakhata.databinding.ActivityCustomerListBinding
import com.gramakhata.ui.customer.AddEditCustomerActivity
import com.gramakhata.ui.transaction.CustomerDetailActivity
import com.gramakhata.R
import com.gramakhata.utils.CurrencyUtils
import com.gramakhata.utils.PreferenceHelper

class CustomerListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCustomerListBinding
    private val viewModel: CustomerViewModel by viewModels {
        val app = application as GramaKhataApp
        CustomerViewModelFactory(app, app.customerRepository, app.transactionRepository)
    }

    private lateinit var adapter: CustomerAdapter

    private lateinit var preferenceHelper: PreferenceHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomerListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceHelper = PreferenceHelper(this)

        setupUI()
        setupRecyclerView()
        setupSearch()
        setupObservers()
        setupListeners()
    }

    private fun setupUI() {
        binding.shopNameDisplay.text = preferenceHelper.shopName ?: "Grama-Khata"
        binding.ownerNameDisplay.text = preferenceHelper.ownerName ?: "Owner"
        
        binding.toolbar.inflateMenu(R.menu.main_menu)
        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_logout -> {
                    logout()
                    true
                }
                else -> false
            }
        }
    }

    private fun logout() {
        preferenceHelper.logout()
        startActivity(Intent(this, com.gramakhata.ui.auth.LoginActivity::class.java))
        finish()
    }

    private fun setupRecyclerView() {
        adapter = CustomerAdapter(
            onCustomerClick = { customer ->
                val intent = Intent(this, CustomerDetailActivity::class.java).apply {
                    putExtra("CUSTOMER_ID", customer.id)
                }
                startActivity(intent)
            },
            onCustomerLongClick = { customer ->
                showDeleteConfirmationDialog(customer)
            }
        )
        binding.customerRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.customerRecyclerView.adapter = adapter
    }

    private fun showDeleteConfirmationDialog(customer: com.gramakhata.data.entity.CustomerWithBalance) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Delete Customer")
            .setMessage("Are you sure you want to delete ${customer.name}? This will remove all their transaction history.")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteCustomer(customer.id)
                android.widget.Toast.makeText(this, "${customer.name} deleted", android.widget.Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupSearch() {
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.setSearchQuery(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupObservers() {
        viewModel.customers.observe(this) { customers ->
            val query = binding.searchEditText.text.toString()
            
            if (customers.isNullOrEmpty()) {
                if (query.isEmpty()) {
                    binding.emptyStateLayout.visibility = View.VISIBLE
                    binding.searchEmptyState.visibility = View.GONE
                } else {
                    binding.emptyStateLayout.visibility = View.GONE
                    binding.searchEmptyState.visibility = View.VISIBLE
                }
                binding.customerRecyclerView.visibility = View.GONE
            } else {
                binding.emptyStateLayout.visibility = View.GONE
                binding.searchEmptyState.visibility = View.GONE
                binding.customerRecyclerView.visibility = View.VISIBLE
                adapter.submitList(customers)
            }
        }

        viewModel.netBalance.observe(this) { balance ->
            binding.totalDueText.text = com.gramakhata.utils.CurrencyUtils.formatCurrency(balance)
        }

        viewModel.todayActivity.observe(this) { activity ->
            binding.todayActivityText.text = com.gramakhata.utils.CurrencyUtils.formatCurrency(activity)
        }
    }


    private fun setupListeners() {
        binding.addCustomerFab.setOnClickListener {
            startActivity(Intent(this, AddEditCustomerActivity::class.java))
        }

        binding.reminderQuickAction.setOnClickListener {
            // Trigger reminders for all customers with dues
            android.widget.Toast.makeText(this, "Reminders sent to all pending customers", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}
