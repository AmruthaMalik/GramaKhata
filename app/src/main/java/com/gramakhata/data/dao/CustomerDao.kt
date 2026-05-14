package com.gramakhata.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gramakhata.data.entity.Customer

@Dao
interface CustomerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(customer: Customer): Long

    @Update
    suspend fun update(customer: Customer)

    @Delete
    suspend fun delete(customer: Customer)

    @Query("DELETE FROM customers WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("""
        SELECT c.id, c.name, c.phone, c.lastActivityAt,
               (SELECT SUM(amount) FROM transactions WHERE customerId = c.id AND type = 'CREDIT') as totalCredit,
               (SELECT SUM(amount) FROM transactions WHERE customerId = c.id AND type = 'PAYMENT') as totalPayment
        FROM customers c
        ORDER BY c.lastActivityAt DESC
    """)
    fun getAllCustomersWithBalance(): LiveData<List<com.gramakhata.data.entity.CustomerWithBalance>>

    @Query("""
        SELECT c.id, c.name, c.phone, c.lastActivityAt,
               (SELECT SUM(amount) FROM transactions WHERE customerId = c.id AND type = 'CREDIT') as totalCredit,
               (SELECT SUM(amount) FROM transactions WHERE customerId = c.id AND type = 'PAYMENT') as totalPayment
        FROM customers c
        WHERE c.name LIKE '%' || :query || '%' OR c.phone LIKE '%' || :query || '%'
        ORDER BY c.name ASC
    """)
    fun searchCustomersWithBalance(query: String): LiveData<List<com.gramakhata.data.entity.CustomerWithBalance>>

    @Query("SELECT * FROM customers WHERE id = :id")
    suspend fun getCustomerById(id: Int): Customer?

    @Query("SELECT * FROM customers WHERE name LIKE '%' || :query || '%' OR phone LIKE '%' || :query || '%'")
    fun searchCustomers(query: String): LiveData<List<Customer>>

    @Query("UPDATE customers SET lastActivityAt = :timestamp WHERE id = :customerId")
    suspend fun updateLastActivity(customerId: Int, timestamp: Long)
}
