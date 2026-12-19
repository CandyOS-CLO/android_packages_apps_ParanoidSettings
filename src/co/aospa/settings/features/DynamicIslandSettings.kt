/*
 * SPDX-FileCopyrightText: 2026 CandyOS
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.settings.features

import android.app.settings.SettingsEnums
import android.os.Bundle
import androidx.preference.Preference
import androidx.preference.PreferenceGroup
import com.android.settings.R
import com.android.settings.dashboard.DashboardFragment

/** Sub-toggles for the status bar dynamic island. */
class DynamicIslandSettings : DashboardFragment() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        super.onCreatePreferences(savedInstanceState, rootKey)
        val store = SystemSettingsStore(requireContext().contentResolver)
        assignStore(preferenceScreen, store)
    }

    private fun assignStore(group: PreferenceGroup, store: SystemSettingsStore) {
        for (i in 0 until group.preferenceCount) {
            val pref: Preference = group.getPreference(i)
            if (pref is PreferenceGroup) {
                assignStore(pref, store)
            } else if (pref.key != null) {
                pref.preferenceDataStore = store
            }
        }
    }

    override fun getPreferenceScreenResId() = R.xml.dynamic_island_settings

    override fun getLogTag() = TAG

    override fun getMetricsCategory() = SettingsEnums.DISPLAY

    private companion object {
        const val TAG = "DynamicIslandSettings"
    }
}
