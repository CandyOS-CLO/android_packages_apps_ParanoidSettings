/*
 * SPDX-FileCopyrightText: 2026 CandyOS
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.settings.display

import android.content.Context
import android.provider.Settings
import android.view.CrossWindowBlurListeners.CROSS_WINDOW_BLUR_SUPPORTED
import androidx.preference.PreferenceScreen
import com.android.settings.core.SliderPreferenceController
import com.android.settingslib.widget.SliderPreference

/** Sets how strong the blur behind system panels is, in percent of the default. */
class BlurStrengthPreferenceController(context: Context, key: String) :
    SliderPreferenceController(context, key) {

    override fun getAvailabilityStatus(): Int =
        if (CROSS_WINDOW_BLUR_SUPPORTED) AVAILABLE else UNSUPPORTED_ON_DEVICE

    override fun displayPreference(screen: PreferenceScreen) {
        super.displayPreference(screen)
        screen.findPreference<SliderPreference>(preferenceKey)?.let {
            it.max = max
            it.min = min
            it.value = sliderPosition
        }
    }

    override fun getSliderPosition(): Int =
        Settings.Secure.getInt(mContext.contentResolver, SETTING, DEFAULT_PERCENT)

    override fun setSliderPosition(position: Int): Boolean =
        Settings.Secure.putInt(mContext.contentResolver, SETTING, position)

    override fun getMin(): Int = MIN_PERCENT

    override fun getMax(): Int = MAX_PERCENT

    private companion object {
        const val SETTING = Settings.Secure.BLUR_STRENGTH
        const val DEFAULT_PERCENT = 100
        const val MIN_PERCENT = 20
        const val MAX_PERCENT = 150
    }
}
