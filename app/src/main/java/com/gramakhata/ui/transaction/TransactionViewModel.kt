package com.gramakhata.ui.transaction

import android.app.Application
import androidx.lifecycle.*
import com.gramakhata.GramaKhataApp
import com.gramakhata.data.entity.Transaction
import com.gramakhata.data.repository.CustomerRepository
import com.gramakhata.data.repository.TransactionRepository
import kotlinx.coroutines.launch

class TransactionViewModel(
    application: Application,
    private val customerRepository: CustomerRepository,
    private val transactionRepository: TransactionRepository
) : AndroidViewModel(application) {

    private val _customerId = MutableLiveData<Int>()
    val transactions: LiveData<List<Transaction>> = _customerId.switchMap { id ->
        transactionRepository.getTransactionsByCustomerId(id)
    }

    val balance: LiveData<Double> = transactions.map { list ->
        val credit = list.filter { it.type == "CREDIT" }.sumOf { it.amount }
        val payment = list.filter { it.type == "PAYMENT" }.sumOf { it.amount }
        credit - payment
    }

    fun setCustomerId(id: Int) {
        _customerId.value = id
    }

    fun addTransaction(transaction: Transaction) = viewModelScope.launch {
        transactionRepository.insert(transaction)
        customerRepository.updateLastActivity(transaction.customerId, System.currentTimeMillis())
    }

    fun deleteTransaction(transaction: Transaction) = viewModelScope.launch {
        transactionRepository.delete(transaction)
    }
}

class TransactionViewModelFactory(
    private val application: Application,
    private val customerRepository: CustomerRepository,
    private val transactionRepository: TransactionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TransactionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TransactionViewModel(application, customerRepository, transactionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
