package com.gramakhata.ui.reports

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ShareCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.tabs.TabLayout
import com.gramakhata.GramaKhataApp
import com.gramakhata.R
import com.gramakhata.databinding.ActivityReportsBinding
import com.gramakhata.ui.home.CustomerListActivity
import com.gramakhata.ui.settings.SettingsActivity
import com.gramakhata.ui.transaction.TransactionAdapter
import com.gramakhata.utils.CurrencyUtils
import com.gramakhata.utils.ReportGenerator

class ReportsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReportsBinding
    private val viewModel: ReportViewModel by viewModels {
        val app = application as GramaKhataApp
        ReportViewModelFactory(app, app.transactionRepository)
    }

    private lateinit var adapter: TransactionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        setupRecyclerView()
        setupTabs()
        setupObservers()
        setupListeners()

        // Default to Today
        viewModel.setToday()
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.selectedItemId = R.id.nav_reports
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, CustomerListActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_reports -> true
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = TransactionAdapter { /* Delete not allowed here for simplicity */ }
        binding.reportRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.reportRecyclerView.adapter = adapter
    }

    private fun setupTabs() {
        binding.dateTabs.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> viewModel.setToday()
                    1 -> viewModel.setLast7Days()
                    2 -> viewModel.setThisMonth()
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun setupObservers() {
        viewModel.transactions.observe(this) { list ->
            adapter.submitList(list)
        }

        viewModel.totalCredit.observe(this) { total ->
            binding.reportTotalCredit.text = CurrencyUtils.formatCurrency(total)
        }

        viewModel.totalPayment.observe(this) { total ->
            binding.reportTotalPayment.text = CurrencyUtils.formatCurrency(total)
        }

        viewModel.transactionCount.observe(this) { count ->
            binding.transactionCountText.text = "Showing $count transactions"
        }
    }

    private fun setupListeners() {
        binding.shareReportButton.setOnClickListener {
            val transactions = viewModel.transactions.value ?: emptyList()
            val totalCredit = viewModel.totalCredit.value ?: 0.0
            val totalPayment = viewModel.totalPayment.value ?: 0.0
            val tabTitle = binding.dateTabs.getTabAt(binding.dateTabs.selectedTabPosition)?.text.toString()
            
            val reportText = ReportGenerator.generateTextReport(transactions, totalCredit, totalPayment, tabTitle)
            
            ShareCompat.IntentBuilder(this)
                .setType("text/plain")
                .setChooserTitle("Share Report")
                .setText(reportText)
                .startChooser()
        }
    }
}
