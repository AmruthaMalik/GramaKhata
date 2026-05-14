package com.gramakhata.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.gramakhata.data.dao.CustomerDao
import com.gramakhata.data.dao.ReminderLogDao
import com.gramakhata.data.dao.TransactionDao
import com.gramakhata.data.entity.Customer
import com.gramakhata.data.entity.ReminderLog
import com.gramakhata.data.entity.Transaction

@Database(
    entities = [Customer::class, Transaction::class, ReminderLog::class],
    version = 1,
    exportSchema = false
)
abstract class GramaKhataDatabase : RoomDatabase() {

    abstract fun customerDao(): CustomerDao
    abstract fun transactionDao(): TransactionDao
    abstract fun reminderLogDao(): ReminderLogDao

    companion object {
        @Volatile
        private var INSTANCE: GramaKhataDatabase? = null

        fun getDatabase(context: Context): GramaKhataDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GramaKhataDatabase::class.java,
                    "grama_khata_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
