package com.gramakhata.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.gramakhata.data.entity.ReminderLog

@Dao
interface ReminderLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reminderLog: ReminderLog)

    @Query("SELECT * FROM reminder_logs WHERE customerId = :customerId ORDER BY sentAt DESC")
    fun getRemindersForCustomer(customerId: Int): LiveData<List<ReminderLog>>
}
