package com.gramakhata.utils

import com.gramakhata.data.entity.Transaction
import java.lang.StringBuilder

object ReportGenerator {

    fun generateTextReport(transactions: List<Transaction>, totalCredit: Double, totalPayment: Double, rangeTitle: String): String {
        val sb = StringBuilder()
        sb.append("Grama Khata - Collection Report\n")
        sb.append("Period: $rangeTitle\n")
        sb.append("----------------------------\n")
        
        if (transactions.isEmpty()) {
            sb.append("No transactions found for this period.\n")
        } else {
            transactions.forEach { t ->
                val type = if (t.type == "CREDIT") "(+)" else "(-)"
                val date = DateUtils.formatDate(t.createdAt)
                sb.append("$date: $type ₹${t.amount} ${t.note ?: ""}\n")
            }
        }
        
        sb.append("----------------------------\n")
        sb.append("Total Credits: ₹$totalCredit\n")
        sb.append("Total Payments: ₹$totalPayment\n")
        sb.append("Net Difference: ₹${totalCredit - totalPayment}\n")
        sb.append("----------------------------\n")
        sb.append("Generated via Grama Khata App")
        
        return sb.toString()
    }
}
