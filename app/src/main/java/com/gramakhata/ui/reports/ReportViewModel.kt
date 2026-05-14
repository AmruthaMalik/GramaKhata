package com.gramakhata.ui.reports

import android.app.Application
import androidx.lifecycle.*
import com.gramakhata.data.entity.Transaction
import com.gramakhata.data.repository.TransactionRepository
import com.gramakhata.utils.DateUtils
import java.util.*

class ReportViewModel(
    application: Application,
    private val transactionRepository: TransactionRepository
) : AndroidViewModel(application) {

    private val _dateRange = MutableLiveData<Pair<Long, Long>>()
    val transactions: LiveData<List<Transaction>> = _dateRange.switchMap { range ->
        transactionRepository.getTransactionsByDateRange(range.first, range.second)
    }

    val totalCredit = transactions.map { list ->
        list.filter { it.type == "CREDIT" }.sumOf { it.amount }
    }

    val totalPayment = transactions.map { list ->
        list.filter { it.type == "PAYMENT" }.sumOf { it.amount }
    }

    val transactionCount = transactions.map { it.size }

    fun setToday() {
        val start = DateUtils.getStartOfDay(System.currentTimeMillis())
        val end = DateUtils.getEndOfDay(System.currentTimeMillis())
        _dateRange.value = Pair(start, end)
    }

    fun setLast7Days() {
        val calendar = Calendar.getInstance()
        val end = DateUtils.getEndOfDay(calendar.timeInMillis)
        calendar.add(Calendar.DAY_OF_YEAR, -6)
        val start = DateUtils.getStartOfDay(calendar.timeInMillis)
        _dateRange.value = Pair(start, end)
    }

    fun setThisMonth() {
        val calendar = Calendar.getInstance()
        val end = DateUtils.getEndOfDay(calendar.timeInMillis)
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        val start = DateUtils.getStartOfDay(calendar.timeInMillis)
        _dateRange.value = Pair(start, end)
    }
}

class ReportViewModelFactory(
    private val application: Application,
    private val transactionRepository: TransactionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReportViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReportViewModel(application, transactionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
