/*
 * SPDX-FileCopyrightText: 2024-2026 The LibreMobileOS Foundation
 * SPDX-License-Identifier: Apache-2.0
 */

package com.libremobileos.clock

// Replaced clocks keep their original ID strings so existing selections survive the font swap.
// The constant names reflect the replacement font.
const val MANROPE_CLOCK_ID = "AlbertSansClock"
const val CAIRO_CLOCK_ID = "BlakaClock"
const val OXANIUM_CLOCK_ID = "RidgeClock"
const val BODONI_MODA_CLOCK_ID = "BeautyClock"
const val IBM_PLEX_SANS_CLOCK_ID = "AccuratistClock"
const val DOTO_CLOCK_ID = "NothingDotClock"
const val EXO_2_CLOCK_ID = "AsimovianClock"
const val CAVEAT_CLOCK_ID = "IndieFlowerClock"
const val COURIER_PRIME_CLOCK_ID = "SpecialEliteClock"

const val SFPRO_CLOCK_ID = "SFProClock"
const val RUBIK_GLITCH_CLOCK_ID = "RubikGlitchClock"
const val RUBIK_WET_PAINT_CLOCK_ID = "RubikWetPaintClock"

val LMO_CLOCKS = listOf(
    MANROPE_CLOCK_ID,
    CAIRO_CLOCK_ID,
    OXANIUM_CLOCK_ID,
    BODONI_MODA_CLOCK_ID,
    SFPRO_CLOCK_ID,
    IBM_PLEX_SANS_CLOCK_ID,
    DOTO_CLOCK_ID,
    EXO_2_CLOCK_ID,
    CAVEAT_CLOCK_ID,
    COURIER_PRIME_CLOCK_ID,
    RUBIK_GLITCH_CLOCK_ID,
    RUBIK_WET_PAINT_CLOCK_ID,
)

/**
 * Central mapping between a clock id and the plugin resources used to render it.
 *
 * Keeping this in one place avoids the name/description/font/line-spacing tables drifting apart
 * between the provider, controller and view.
 */
internal object LMOClockCatalog {
    fun nameRes(clockId: String): Int = when (clockId) {
        MANROPE_CLOCK_ID -> R.string.clock_manrope_name
        CAIRO_CLOCK_ID -> R.string.clock_cairo_name
        OXANIUM_CLOCK_ID -> R.string.clock_oxanium_name
        BODONI_MODA_CLOCK_ID -> R.string.clock_bodonimoda_name
        SFPRO_CLOCK_ID -> R.string.clock_sfpro_name
        IBM_PLEX_SANS_CLOCK_ID -> R.string.clock_ibmplexsans_name
        DOTO_CLOCK_ID -> R.string.clock_doto_name
        EXO_2_CLOCK_ID -> R.string.clock_exo2_name
        CAVEAT_CLOCK_ID -> R.string.clock_caveat_name
        COURIER_PRIME_CLOCK_ID -> R.string.clock_courierprime_name
        RUBIK_GLITCH_CLOCK_ID -> R.string.clock_rubik_glitch_name
        RUBIK_WET_PAINT_CLOCK_ID -> R.string.clock_rubik_wet_paint_name
        else -> R.string.app_name
    }

    fun descriptionRes(clockId: String): Int = when (clockId) {
        MANROPE_CLOCK_ID -> R.string.clock_manrope_description
        CAIRO_CLOCK_ID -> R.string.clock_cairo_description
        OXANIUM_CLOCK_ID -> R.string.clock_oxanium_description
        BODONI_MODA_CLOCK_ID -> R.string.clock_bodonimoda_description
        SFPRO_CLOCK_ID -> R.string.clock_sfpro_description
        IBM_PLEX_SANS_CLOCK_ID -> R.string.clock_ibmplexsans_description
        DOTO_CLOCK_ID -> R.string.clock_doto_description
        EXO_2_CLOCK_ID -> R.string.clock_exo2_description
        CAVEAT_CLOCK_ID -> R.string.clock_caveat_description
        COURIER_PRIME_CLOCK_ID -> R.string.clock_courierprime_description
        RUBIK_GLITCH_CLOCK_ID -> R.string.clock_rubik_glitch_description
        RUBIK_WET_PAINT_CLOCK_ID -> R.string.clock_rubik_wet_paint_description
        else -> R.string.clock_manrope_description
    }

    fun fontRes(clockId: String): Int = when (clockId) {
        MANROPE_CLOCK_ID -> R.font.manrope
        CAIRO_CLOCK_ID -> R.font.cairo
        OXANIUM_CLOCK_ID -> R.font.oxanium
        BODONI_MODA_CLOCK_ID -> R.font.bodonimoda
        SFPRO_CLOCK_ID -> R.font.sfpro_semibold_rounded
        IBM_PLEX_SANS_CLOCK_ID -> R.font.ibmplexsans
        DOTO_CLOCK_ID -> R.font.doto
        EXO_2_CLOCK_ID -> R.font.exo2
        CAVEAT_CLOCK_ID -> R.font.caveat
        COURIER_PRIME_CLOCK_ID -> R.font.courierprime
        RUBIK_GLITCH_CLOCK_ID -> R.font.rubikglitch
        RUBIK_WET_PAINT_CLOCK_ID -> R.font.rubikwetpaint
        else -> R.font.manrope
    }

    /**
     * Per-font line spacing multipliers, tuned to leave a consistent visual gap between the hour
     * and minute lines of the large clock.
     */
    fun lineSpacingRes(clockId: String): Int = when (clockId) {
        MANROPE_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_manrope
        CAIRO_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_cairo
        OXANIUM_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_oxanium
        BODONI_MODA_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_bodonimoda
        SFPRO_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_sfpro
        IBM_PLEX_SANS_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_ibmplexsans
        DOTO_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_doto
        EXO_2_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_exo2
        CAVEAT_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_caveat
        COURIER_PRIME_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_courierprime
        RUBIK_GLITCH_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_rubikglitch
        RUBIK_WET_PAINT_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_rubikwetpaint
        else -> R.dimen.keyguard_clock_line_spacing_scale
    }
}
