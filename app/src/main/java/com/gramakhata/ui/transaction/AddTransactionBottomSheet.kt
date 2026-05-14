package com.gramakhata.ui.transaction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.gramakhata.data.entity.Transaction
import com.gramakhata.databinding.BottomSheetAddTransactionBinding

class AddTransactionBottomSheet(
    private val customerId: Int,
    private val type: String, // "CREDIT" or "PAYMENT"
    private val onSave: (Transaction) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: BottomSheetAddTransactionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetAddTransactionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.bottomSheetTitle.text = if (type == "CREDIT") "Add Credit (+)" else "Add Payment (-)"
        
        binding.saveTransactionButton.setOnClickListener {
            val amountStr = binding.amountEditText.text.toString().trim()
            val note = binding.noteEditText.text.toString().trim()

            if (amountStr.isEmpty()) {
                binding.amountLayout.error = "Amount is required"
                return@setOnClickListener
            }

            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                binding.amountLayout.error = "Enter a valid amount"
                return@setOnClickListener
            }

            val transaction = Transaction(
                customerId = customerId,
                amount = amount,
                type = type,
                note = if (note.isEmpty()) null else note,
                createdAt = System.currentTimeMillis()
            )

            onSave(transaction)
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "AddTransactionBottomSheet"
    }
}
