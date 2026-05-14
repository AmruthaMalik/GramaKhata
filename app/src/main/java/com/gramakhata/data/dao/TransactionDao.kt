package com.gramakhata.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gramakhata.data.entity.Transaction

@Dao
interface TransactionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: Transaction): Long

    @Update
    suspend fun update(transaction: Transaction)

    @Delete
    suspend fun delete(transaction: Transaction)

    @Query("SELECT * FROM transactions WHERE customerId = :customerId ORDER BY createdAt DESC")
    fun getTransactionsByCustomerId(customerId: Int): LiveData<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE createdAt BETWEEN :startDate AND :endDate ORDER BY createdAt DESC")
    fun getTransactionsByDateRange(startDate: Long, endDate: Long): LiveData<List<Transaction>>

    @Query("SELECT SUM(amount) FROM transactions WHERE customerId = :customerId AND type = 'CREDIT'")
    suspend fun getTotalCreditForCustomer(customerId: Int): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE customerId = :customerId AND type = 'PAYMENT'")
    suspend fun getTotalPaymentForCustomer(customerId: Int): Double?

    @Query("SELECT * FROM transactions WHERE createdAt >= :todayStart ORDER BY createdAt DESC")
    fun getAllTransactionsToday(todayStart: Long): LiveData<List<Transaction>>

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'CREDIT'")
    fun getTotalCreditAll(): LiveData<Double?>

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'PAYMENT'")
    fun getTotalPaymentAll(): LiveData<Double?>
}
