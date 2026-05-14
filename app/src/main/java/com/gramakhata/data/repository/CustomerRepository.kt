package com.gramakhata.data.repository

import androidx.lifecycle.LiveData
import com.gramakhata.data.dao.CustomerDao
import com.gramakhata.data.entity.Customer

class CustomerRepository(private val customerDao: CustomerDao) {

    val allCustomers: LiveData<List<com.gramakhata.data.entity.CustomerWithBalance>> = customerDao.getAllCustomersWithBalance()

    suspend fun insert(customer: Customer): Long {
        return customerDao.insert(customer)
    }

    suspend fun update(customer: Customer) {
        customerDao.update(customer)
    }

    suspend fun delete(customer: Customer) {
        customerDao.delete(customer)
    }

    suspend fun deleteById(id: Int) {
        customerDao.deleteById(id)
    }

    suspend fun getCustomerById(id: Int): Customer? {
        return customerDao.getCustomerById(id)
    }

    fun searchCustomers(query: String): LiveData<List<com.gramakhata.data.entity.CustomerWithBalance>> {
        return customerDao.searchCustomersWithBalance(query)
    }

    suspend fun updateLastActivity(customerId: Int, timestamp: Long) {
        customerDao.updateLastActivity(customerId, timestamp)
    }
}
