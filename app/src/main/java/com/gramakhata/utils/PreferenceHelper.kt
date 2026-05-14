package com.gramakhata.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class PreferenceHelper(context: Context) {

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        "grama_khata_secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    companion object {
        private const val KEY_FIRST_LAUNCH = "is_first_launch"
        private const val KEY_SHOP_NAME = "shop_name"
        private const val KEY_OWNER_NAME = "owner_name"
        private const val KEY_MOBILE_NUMBER = "mobile_number"
        private const val KEY_MPIN = "mpin"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }

    var isFirstLaunch: Boolean
        get() = prefs.getBoolean(KEY_FIRST_LAUNCH, true)
        set(value) = prefs.edit().putBoolean(KEY_FIRST_LAUNCH, value).apply()

    var shopName: String?
        get() = prefs.getString(KEY_SHOP_NAME, null)
        set(value) = prefs.edit().putString(KEY_SHOP_NAME, value).apply()

    var ownerName: String?
        get() = prefs.getString(KEY_OWNER_NAME, null)
        set(value) = prefs.edit().putString(KEY_OWNER_NAME, value).apply()

    var mobileNumber: String?
        get() = prefs.getString(KEY_MOBILE_NUMBER, null)
        set(value) = prefs.edit().putString(KEY_MOBILE_NUMBER, value).apply()

    var mpin: String?
        get() = prefs.getString(KEY_MPIN, null)
        set(value) = prefs.edit().putString(KEY_MPIN, value).apply()

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    fun logout() {
        isLoggedIn = false
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }
}
