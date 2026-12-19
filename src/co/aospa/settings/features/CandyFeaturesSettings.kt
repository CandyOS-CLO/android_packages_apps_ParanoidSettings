/*
 * SPDX-FileCopyrightText: 2026 CandyOS
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.settings.features

import android.app.settings.SettingsEnums
import android.os.Bundle
import androidx.preference.Preference
import com.android.settings.R
import com.android.settings.dashboard.DashboardFragment

/** Top-level toggles for CandyOS Toffee features. */
class CandyFeaturesSettings : DashboardFragment() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        super.onCreatePreferences(savedInstanceState, rootKey)
        val resolver = requireContext().contentResolver
        val systemStore = SystemSettingsStore(resolver)
        val secureStore = SecureSettingsStore(resolver)
        for (key in SECURE_KEYS) {
            findPreference<Preference>(key)?.preferenceDataStore = secureStore
        }
        for (key in SYSTEM_KEYS) {
            findPreference<Preference>(key)?.preferenceDataStore = systemStore
        }
    }

    override fun getPreferenceScreenResId() = R.xml.candy_features_settings

    override fun getLogTag() = TAG

    override fun getMetricsCategory() = SettingsEnums.DISPLAY

    private companion object {
        const val TAG = "CandyFeaturesSettings"
        val SECURE_KEYS = setOf("status_bar_network_speed", "double_tap_to_sleep")
        val SYSTEM_KEYS =
            setOf(
                "status_bar_show_dynamic_island",
                "status_bar_brightness_control",
                "qs_show_data_usage_tile",
                "heads_up_timeout",
                "notification_sound_vib_screen_on",
                "screenshot_shutter_sound",
                "lockscreen_pin_scramble_layout",
                "lockscreen_show_carrier",
                "lockscreen_show_custom_carrier_text",
                "enable_ripple_effect",
                "volume_rocker_wake",
            )
    }
}
