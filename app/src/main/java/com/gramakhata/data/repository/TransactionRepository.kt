package com.gramakhata.data.repository

import androidx.lifecycle.LiveData
import com.gramakhata.data.dao.TransactionDao
import com.gramakhata.data.entity.Transaction

class TransactionRepository(private val transactionDao: TransactionDao) {

    fun getTransactionsByCustomerId(customerId: Int): LiveData<List<Transaction>> {
        return transactionDao.getTransactionsByCustomerId(customerId)
    }

    suspend fun insert(transaction: Transaction): Long {
        return transactionDao.insert(transaction)
    }

    suspend fun update(transaction: Transaction) {
        transactionDao.update(transaction)
    }

    suspend fun delete(transaction: Transaction) {
        transactionDao.delete(transaction)
    }

    suspend fun getTotalCreditForCustomer(customerId: Int): Double {
        return transactionDao.getTotalCreditForCustomer(customerId) ?: 0.0
    }

    suspend fun getTotalPaymentForCustomer(customerId: Int): Double {
        return transactionDao.getTotalPaymentForCustomer(customerId) ?: 0.0
    }

    fun getAllTransactionsToday(todayStart: Long): LiveData<List<Transaction>> {
        return transactionDao.getAllTransactionsToday(todayStart)
    }

    fun getTotalCreditAll(): LiveData<Double?> {
        return transactionDao.getTotalCreditAll()
    }

    fun getTotalPaymentAll(): LiveData<Double?> {
        return transactionDao.getTotalPaymentAll()
    }

    fun getTransactionsByDateRange(startDate: Long, endDate: Long): LiveData<List<Transaction>> {
        return transactionDao.getTransactionsByDateRange(startDate, endDate)
    }
}
