package com.gramakhata.ui.transaction

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gramakhata.R
import com.gramakhata.data.entity.Transaction
import com.gramakhata.databinding.ItemTransactionBinding
import com.gramakhata.utils.CurrencyUtils
import com.gramakhata.utils.DateUtils

class TransactionAdapter(private val onDeleteClick: (Transaction) -> Unit) :
    ListAdapter<Transaction, TransactionAdapter.TransactionViewHolder>(TransactionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val binding = ItemTransactionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TransactionViewHolder(private val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(transaction: Transaction) {
            binding.transactionNote.text = if (transaction.note.isNullOrEmpty()) {
                if (transaction.type == "CREDIT") "Credit Entry" else "Payment Entry"
            } else {
                transaction.note
            }
            binding.transactionDate.text = DateUtils.formatDateTime(transaction.createdAt)
            
            val amountStr = CurrencyUtils.formatCurrency(transaction.amount)
            if (transaction.type == "CREDIT") {
                binding.transactionAmount.text = "+ $amountStr"
                binding.transactionAmount.setTextColor(ContextCompat.getColor(binding.root.context, R.color.payment_green))
            } else {
                binding.transactionAmount.text = "- $amountStr"
                binding.transactionAmount.setTextColor(ContextCompat.getColor(binding.root.context, R.color.due_red))
            }

            binding.deleteTransaction.setOnClickListener { onDeleteClick(transaction) }
        }
    }

    class TransactionDiffCallback : DiffUtil.ItemCallback<Transaction>() {
        override fun areItemsTheSame(oldItem: Transaction, newItem: Transaction): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Transaction, newItem: Transaction): Boolean {
            return oldItem == newItem
        }
    }
}
