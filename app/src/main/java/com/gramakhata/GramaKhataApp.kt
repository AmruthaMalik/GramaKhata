package com.gramakhata

import android.app.Application
import com.gramakhata.data.db.GramaKhataDatabase
import com.gramakhata.data.repository.CustomerRepository
import com.gramakhata.data.repository.ReminderRepository
import com.gramakhata.data.repository.TransactionRepository

class GramaKhataApp : Application() {

    // Using by lazy so the database and the repository are only created when they're needed
    // rather than when the application starts
    val database by lazy { GramaKhataDatabase.getDatabase(this) }
    val customerRepository by lazy { CustomerRepository(database.customerDao()) }
    val transactionRepository by lazy { TransactionRepository(database.transactionDao()) }
    val reminderRepository by lazy { ReminderRepository(database.reminderLogDao()) }

    override fun onCreate() {
        super.onCreate()
        // Application wide initialization if needed
    }
}
