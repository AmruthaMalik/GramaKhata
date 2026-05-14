package com.gramakhata.data.entity

import androidx.room.DatabaseView

data class CustomerWithBalance(
    val id: Int,
    val name: String,
    val phone: String,
    val lastActivityAt: Long,
    val totalCredit: Double?,
    val totalPayment: Double?
) {
    val balance: Double
        get() = (totalCredit ?: 0.0) - (totalPayment ?: 0.0)
}
