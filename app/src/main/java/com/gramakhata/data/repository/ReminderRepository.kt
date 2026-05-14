package com.gramakhata.data.repository

import androidx.lifecycle.LiveData
import com.gramakhata.data.dao.ReminderLogDao
import com.gramakhata.data.entity.ReminderLog

class ReminderRepository(private val reminderLogDao: ReminderLogDao) {

    fun getRemindersForCustomer(customerId: Int): LiveData<List<ReminderLog>> {
        return reminderLogDao.getRemindersForCustomer(customerId)
    }

    suspend fun insert(reminderLog: ReminderLog) {
        reminderLogDao.insert(reminderLog)
    }
}
