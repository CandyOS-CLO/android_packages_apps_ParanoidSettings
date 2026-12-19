/*
 * SPDX-FileCopyrightText: 2026 CandyOS
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.settings.display

import android.content.Context
import android.provider.Settings
import androidx.preference.ListPreference
import androidx.preference.Preference
import com.android.settings.core.BasePreferenceController

/** Picks the look of the Quick Settings tiles. */
class QsTileStylePreferenceController(context: Context, key: String) :
    BasePreferenceController(context, key), Preference.OnPreferenceChangeListener {

    override fun getAvailabilityStatus(): Int = AVAILABLE

    override fun updateState(preference: Preference) {
        val style = Settings.Secure.getInt(mContext.contentResolver, SETTING, 0)
        (preference as ListPreference).value = style.toString()
        preference.summary = preference.entry
    }

    override fun onPreferenceChange(preference: Preference, newValue: Any?): Boolean {
        val style = (newValue as? String)?.toIntOrNull() ?: return false
        if (!Settings.Secure.putInt(mContext.contentResolver, SETTING, style)) return false
        updateState(preference)
        return true
    }

    private companion object {
        const val SETTING = Settings.Secure.QS_TILE_STYLE
    }
}
