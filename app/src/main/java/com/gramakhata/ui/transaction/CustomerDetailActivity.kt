package com.gramakhata.ui.transaction

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramakhata.GramaKhataApp
import com.gramakhata.R
import com.gramakhata.data.entity.Customer
import com.gramakhata.databinding.ActivityCustomerDetailBinding
import com.gramakhata.utils.CurrencyUtils
import com.gramakhata.utils.ReminderHelper
import kotlinx.coroutines.launch

class CustomerDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCustomerDetailBinding
    private val viewModel: TransactionViewModel by viewModels {
        val app = application as GramaKhataApp
        TransactionViewModelFactory(app, app.customerRepository, app.transactionRepository)
    }

    private var customerId: Int = -1
    private var customer: Customer? = null
    private lateinit var adapter: TransactionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomerDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        customerId = intent.getIntExtra("CUSTOMER_ID", -1)
        if (customerId == -1) {
            finish()
            return
        }

        viewModel.setCustomerId(customerId)
        setupRecyclerView()
        setupObservers()
        setupListeners()
        loadCustomerInfo()
    }

    private fun loadCustomerInfo() {
        lifecycleScope.launch {
            customer = (application as GramaKhataApp).customerRepository.getCustomerById(customerId)
            customer?.let {
                binding.customerName.text = it.name
                binding.customerPhone.text = it.phone
                
                // Set initials
                val names = it.name.split(" ")
                val initials = if (names.size >= 2) {
                    "${names[0][0]}${names[1][0]}"
                } else if (names.isNotEmpty() && names[0].isNotEmpty()) {
                    "${names[0][0]}"
                } else {
                    ""
                }
                binding.avatarInitialsDetail.text = initials
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = TransactionAdapter { transaction ->
            showDeleteConfirmation(transaction)
        }
        binding.transactionRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.transactionRecyclerView.adapter = adapter
    }

    private fun setupObservers() {
        viewModel.transactions.observe(this) { transactions ->
            if (transactions.isNullOrEmpty()) {
                binding.emptyTransactionsText.visibility = android.view.View.VISIBLE
                binding.transactionRecyclerView.visibility = android.view.View.GONE
            } else {
                binding.emptyTransactionsText.visibility = android.view.View.GONE
                binding.transactionRecyclerView.visibility = android.view.View.VISIBLE
                adapter.submitList(transactions)
            }
        }

        viewModel.balance.observe(this) { balance ->
            binding.currentBalance.text = CurrencyUtils.formatCurrency(Math.abs(balance))
            if (balance > 0) {
                binding.currentBalance.setTextColor(ContextCompat.getColor(this, R.color.due_red))
                binding.balanceStatus.text = "PENDING DUE"
            } else if (balance < 0) {
                binding.currentBalance.setTextColor(ContextCompat.getColor(this, R.color.payment_green))
                binding.balanceStatus.text = "ADVANCE PAYMENT"
            } else {
                binding.currentBalance.setTextColor(ContextCompat.getColor(this, R.color.text_primary))
                binding.balanceStatus.text = "SETTLED"
            }
        }
    }

    private fun setupListeners() {
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.addCreditButton.setOnClickListener {
            showAddTransactionSheet("CREDIT")
        }

        binding.addPaymentButton.setOnClickListener {
            showAddTransactionSheet("PAYMENT")
        }

        binding.sendReminderButton.setOnClickListener {
            customer?.let { c ->
                val balance = viewModel.balance.value ?: 0.0
                if (balance <= 0) {
                    Toast.makeText(this, "No pending due to remind!", Toast.LENGTH_SHORT).show()
                    return@let
                }

                val message = "Namaskara ${c.name}, your pending due at Grama Khata is ${CurrencyUtils.formatCurrency(balance)}. Kindly clear the payment. — Grama Khata"
                
                val options = arrayOf("WhatsApp", "SMS")
                androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Send Reminder via")
                    .setItems(options) { _, which ->
                        when (which) {
                            0 -> com.gramakhata.utils.ReminderHelper.sendWhatsAppReminder(this, c.phone, message)
                            1 -> com.gramakhata.utils.ReminderHelper.sendSMSReminder(this, c.phone, message)
                        }
                    }
                    .show()
            }
        }
    }

    private fun showAddTransactionSheet(type: String) {
        val bottomSheet = AddTransactionBottomSheet(customerId, type) { transaction ->
            viewModel.addTransaction(transaction)
        }
        bottomSheet.show(supportFragmentManager, AddTransactionBottomSheet.TAG)
    }

    private fun showDeleteConfirmation(transaction: com.gramakhata.data.entity.Transaction) {
        AlertDialog.Builder(this)
            .setTitle("Delete Transaction")
            .setMessage("Are you sure you want to delete this transaction?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteTransaction(transaction)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
