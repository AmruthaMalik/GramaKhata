package com.gramakhata.utils

import java.text.NumberFormat
import java.util.*

object CurrencyUtils {
    fun formatCurrency(amount: Double, symbol: String = "₹"): String {
        val format = NumberFormat.getNumberInstance(Locale("en", "IN"))
        val formatted = format.format(amount.toLong())
        return "$symbol$formatted"
    }
}
