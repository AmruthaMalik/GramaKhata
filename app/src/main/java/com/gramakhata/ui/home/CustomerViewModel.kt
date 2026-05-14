package com.gramakhata.ui.home

import android.app.Application
import androidx.lifecycle.*
import com.gramakhata.GramaKhataApp
import com.gramakhata.data.entity.Customer
import com.gramakhata.data.repository.CustomerRepository
import com.gramakhata.data.repository.TransactionRepository
import kotlinx.coroutines.launch

class CustomerViewModel(
    application: Application,
    private val customerRepository: CustomerRepository,
    private val transactionRepository: TransactionRepository
) : AndroidViewModel(application) {

    private val _searchQuery = MutableLiveData<String>("")
    val customers: LiveData<List<com.gramakhata.data.entity.CustomerWithBalance>> = _searchQuery.switchMap { query ->
        if (query.isNullOrEmpty()) {
            customerRepository.allCustomers
        } else {
            customerRepository.searchCustomers(query)
        }
    }

    // Dashboard calculations
    val totalCredit: LiveData<Double?> = transactionRepository.getTotalCreditAll()
    val totalPayment: LiveData<Double?> = transactionRepository.getTotalPaymentAll()
    
    val netBalance: LiveData<Double> = MediatorLiveData<Double>().apply {
        addSource(totalCredit) { credit -> value = (credit ?: 0.0) - (totalPayment.value ?: 0.0) }
        addSource(totalPayment) { payment -> value = (totalCredit.value ?: 0.0) - (payment ?: 0.0) }
    }

    val todayActivity: LiveData<Double> = transactionRepository.getAllTransactionsToday(
        com.gramakhata.utils.DateUtils.getStartOfDay(System.currentTimeMillis())
    ).map { list ->
        list.sumOf { if (it.type == "CREDIT") it.amount else -it.amount }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun deleteCustomer(customer: Customer) = viewModelScope.launch {
        customerRepository.delete(customer)
    }

    fun deleteCustomer(id: Int) = viewModelScope.launch {
        customerRepository.deleteById(id)
    }
}

class CustomerViewModelFactory(
    private val application: Application,
    private val customerRepository: CustomerRepository,
    private val transactionRepository: TransactionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CustomerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CustomerViewModel(application, customerRepository, transactionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
