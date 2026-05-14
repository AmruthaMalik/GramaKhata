package com.gramakhata.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a customer in the Grama Khata application.
 */
@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val phone: String,
    val address: String? = null,
    val notes: String? = null,
    val photoUri: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val lastActivityAt: Long = System.currentTimeMillis()
)
