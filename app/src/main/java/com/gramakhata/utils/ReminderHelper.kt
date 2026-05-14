package com.gramakhata.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object ReminderHelper {

    fun sendWhatsAppReminder(context: Context, phone: String, message: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            val url = "https://api.whatsapp.com/send?phone=$phone&text=${Uri.encode(message)}"
            intent.setPackage("com.whatsapp")
            intent.data = Uri.parse(url)
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }

    fun sendSMSReminder(context: Context, phone: String, message: String) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("smsto:$phone")
            intent.putExtra("sms_body", message)
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "SMS app not found", Toast.LENGTH_SHORT).show()
        }
    }

    fun sendGeneralReminder(context: Context, message: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, message)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Send Reminder via")
        context.startActivity(shareIntent)
    }
}
