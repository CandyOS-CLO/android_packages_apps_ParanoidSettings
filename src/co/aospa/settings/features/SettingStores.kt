/*
 * SPDX-FileCopyrightText: 2026 CandyOS
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.settings.features

import android.content.ContentResolver
import android.provider.Settings
import androidx.preference.PreferenceDataStore

class SystemSettingsStore(private val resolver: ContentResolver) : PreferenceDataStore() {
    override fun getBoolean(key: String, defValue: Boolean): Boolean =
        Settings.System.getInt(resolver, key, if (defValue) 1 else 0) != 0

    override fun putBoolean(key: String, value: Boolean) {
        Settings.System.putInt(resolver, key, if (value) 1 else 0)
    }

    override fun getString(key: String, defValue: String?): String? =
        Settings.System.getString(resolver, key) ?: defValue

    override fun putString(key: String, value: String?) {
        Settings.System.putString(resolver, key, value)
    }

    override fun getInt(key: String, defValue: Int): Int =
        Settings.System.getInt(resolver, key, defValue)

    override fun putInt(key: String, value: Int) {
        Settings.System.putInt(resolver, key, value)
    }
}

class SecureSettingsStore(private val resolver: ContentResolver) : PreferenceDataStore() {
    override fun getBoolean(key: String, defValue: Boolean): Boolean =
        Settings.Secure.getInt(resolver, key, if (defValue) 1 else 0) != 0

    override fun putBoolean(key: String, value: Boolean) {
        Settings.Secure.putInt(resolver, key, if (value) 1 else 0)
    }

    override fun getString(key: String, defValue: String?): String? =
        Settings.Secure.getString(resolver, key) ?: defValue

    override fun putString(key: String, value: String?) {
        Settings.Secure.putString(resolver, key, value)
    }

    override fun getInt(key: String, defValue: Int): Int =
        Settings.Secure.getInt(resolver, key, defValue)

    override fun putInt(key: String, value: Int) {
        Settings.Secure.putInt(resolver, key, value)
    }
}
