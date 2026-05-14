package com.gramakhata.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gramakhata.R
import com.gramakhata.data.entity.Customer
import com.gramakhata.databinding.ItemCustomerBinding
import com.gramakhata.utils.CurrencyUtils
import com.gramakhata.utils.DateUtils

class CustomerAdapter(
    private val onCustomerClick: (com.gramakhata.data.entity.CustomerWithBalance) -> Unit,
    private val onCustomerLongClick: (com.gramakhata.data.entity.CustomerWithBalance) -> Unit
) :
    ListAdapter<com.gramakhata.data.entity.CustomerWithBalance, CustomerAdapter.CustomerViewHolder>(CustomerDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomerViewHolder {
        val binding = ItemCustomerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CustomerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CustomerViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CustomerViewHolder(private val binding: ItemCustomerBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(customer: com.gramakhata.data.entity.CustomerWithBalance) {
            binding.customerName.text = customer.name
            binding.lastActivityDate.text = "Last active: ${DateUtils.formatDate(customer.lastActivityAt)}"
            
            // Set initials
            val names = customer.name.split(" ")
            val initials = if (names.size >= 2) {
                "${names[0][0]}${names[1][0]}"
            } else if (names.isNotEmpty() && names[0].isNotEmpty()) {
                "${names[0][0]}"
            } else {
                ""
            }
            binding.avatarInitials.text = initials
            
            val balance = customer.balance
            binding.customerBalance.text = CurrencyUtils.formatCurrency(Math.abs(balance))
            
            if (balance > 0) {
                binding.customerBalance.setTextColor(ContextCompat.getColor(binding.root.context, R.color.due_red))
                binding.balanceLabel.text = "You'll Get"
                binding.balanceLabel.setTextColor(ContextCompat.getColor(binding.root.context, R.color.due_red))
            } else if (balance < 0) {
                binding.customerBalance.setTextColor(ContextCompat.getColor(binding.root.context, R.color.payment_green))
                binding.balanceLabel.text = "You'll Give"
                binding.balanceLabel.setTextColor(ContextCompat.getColor(binding.root.context, R.color.payment_green))
            } else {
                binding.customerBalance.setTextColor(ContextCompat.getColor(binding.root.context, R.color.text_primary))
                binding.balanceLabel.text = "Settled"
                binding.balanceLabel.setTextColor(ContextCompat.getColor(binding.root.context, R.color.text_secondary))
            }
            
            binding.root.setOnClickListener { onCustomerClick(customer) }
            binding.root.setOnLongClickListener {
                onCustomerLongClick(customer)
                true
            }
        }
    }

    class CustomerDiffCallback : DiffUtil.ItemCallback<com.gramakhata.data.entity.CustomerWithBalance>() {
        override fun areItemsTheSame(oldItem: com.gramakhata.data.entity.CustomerWithBalance, newItem: com.gramakhata.data.entity.CustomerWithBalance): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: com.gramakhata.data.entity.CustomerWithBalance, newItem: com.gramakhata.data.entity.CustomerWithBalance): Boolean {
            return oldItem == newItem
        }
    }
}
