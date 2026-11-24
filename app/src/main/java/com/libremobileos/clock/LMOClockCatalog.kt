/*
 * SPDX-FileCopyrightText: 2024-2026 The LibreMobileOS Foundation
 * SPDX-License-Identifier: Apache-2.0
 */

package com.libremobileos.clock

const val ALBERT_SANS_CLOCK_ID = "AlbertSansClock"
const val BLAKA_CLOCK_ID = "BlakaClock"
const val MYSTERY_QUEST_CLOCK_ID = "MysteryQuestClock"
const val RIDGE_CLOCK_ID = "RidgeClock"
const val BEAUTY_CLOCK_ID = "BeautyClock"
const val SFPRO_CLOCK_ID = "SFProClock"
const val ACCURATIST_CLOCK_ID = "AccuratistClock"
const val NOTHINGDOT_CLOCK_ID = "NothingDotClock"
const val ASIMOVIAN_CLOCK_ID = "AsimovianClock"
const val CABINSKETCH_CLOCK_ID = "CabinSketchClock"
const val INDIEFLOWER_CLOCK_ID = "IndieFlowerClock"
const val SPECIALELITE_CLOCK_ID = "SpecialEliteClock"
const val DEADJIM_CLOCK_ID = "DeadJimClock"
const val BUNGEE_OUTLINE_CLOCK_ID = "BungeeOutlineClock"
const val RUBIK_GLITCH_CLOCK_ID = "RubikGlitchClock"
const val RUBIK_WET_PAINT_CLOCK_ID = "RubikWetPaintClock"

val LMO_CLOCKS = listOf(
    ALBERT_SANS_CLOCK_ID,
    BLAKA_CLOCK_ID,
    MYSTERY_QUEST_CLOCK_ID,
    RIDGE_CLOCK_ID,
    BEAUTY_CLOCK_ID,
    SFPRO_CLOCK_ID,
    ACCURATIST_CLOCK_ID,
    NOTHINGDOT_CLOCK_ID,
    ASIMOVIAN_CLOCK_ID,
    CABINSKETCH_CLOCK_ID,
    INDIEFLOWER_CLOCK_ID,
    SPECIALELITE_CLOCK_ID,
    DEADJIM_CLOCK_ID,
    BUNGEE_OUTLINE_CLOCK_ID,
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
        ALBERT_SANS_CLOCK_ID -> R.string.clock_albert_sans_name
        BLAKA_CLOCK_ID -> R.string.clock_blaka_name
        MYSTERY_QUEST_CLOCK_ID -> R.string.clock_mystery_quest_name
        RIDGE_CLOCK_ID -> R.string.clock_ridge_name
        BEAUTY_CLOCK_ID -> R.string.clock_beauty_name
        SFPRO_CLOCK_ID -> R.string.clock_sfpro_name
        ACCURATIST_CLOCK_ID -> R.string.clock_accuratist_name
        NOTHINGDOT_CLOCK_ID -> R.string.clock_nothingdot_name
        ASIMOVIAN_CLOCK_ID -> R.string.clock_asimovian_name
        CABINSKETCH_CLOCK_ID -> R.string.clock_cabinsketch_name
        INDIEFLOWER_CLOCK_ID -> R.string.clock_indieflower_name
        SPECIALELITE_CLOCK_ID -> R.string.clock_specialelite_name
        DEADJIM_CLOCK_ID -> R.string.clock_deadjim_name
        BUNGEE_OUTLINE_CLOCK_ID -> R.string.clock_bungee_outline_name
        RUBIK_GLITCH_CLOCK_ID -> R.string.clock_rubik_glitch_name
        RUBIK_WET_PAINT_CLOCK_ID -> R.string.clock_rubik_wet_paint_name
        else -> R.string.app_name
    }

    fun descriptionRes(clockId: String): Int = when (clockId) {
        ALBERT_SANS_CLOCK_ID -> R.string.clock_albert_sans_description
        BLAKA_CLOCK_ID -> R.string.clock_blaka_description
        MYSTERY_QUEST_CLOCK_ID -> R.string.clock_mystery_quest_description
        RIDGE_CLOCK_ID -> R.string.clock_ridge_description
        BEAUTY_CLOCK_ID -> R.string.clock_beauty_description
        SFPRO_CLOCK_ID -> R.string.clock_sfpro_description
        ACCURATIST_CLOCK_ID -> R.string.clock_accuratist_description
        NOTHINGDOT_CLOCK_ID -> R.string.clock_nothingdot_description
        ASIMOVIAN_CLOCK_ID -> R.string.clock_asimovian_description
        CABINSKETCH_CLOCK_ID -> R.string.clock_cabinsketch_description
        INDIEFLOWER_CLOCK_ID -> R.string.clock_indieflower_description
        SPECIALELITE_CLOCK_ID -> R.string.clock_specialelite_description
        DEADJIM_CLOCK_ID -> R.string.clock_deadjim_description
        BUNGEE_OUTLINE_CLOCK_ID -> R.string.clock_bungee_outline_description
        RUBIK_GLITCH_CLOCK_ID -> R.string.clock_rubik_glitch_description
        RUBIK_WET_PAINT_CLOCK_ID -> R.string.clock_rubik_wet_paint_description
        else -> R.string.clock_albert_sans_description
    }

    fun fontRes(clockId: String): Int = when (clockId) {
        ALBERT_SANS_CLOCK_ID -> R.font.albertsans
        BLAKA_CLOCK_ID -> R.font.blaka
        MYSTERY_QUEST_CLOCK_ID -> R.font.mysteryquest
        RIDGE_CLOCK_ID -> R.font.ridge
        BEAUTY_CLOCK_ID -> R.font.beauty
        SFPRO_CLOCK_ID -> R.font.sfpro_semibold_rounded
        ACCURATIST_CLOCK_ID -> R.font.accuratist
        NOTHINGDOT_CLOCK_ID -> R.font.nothingdot
        ASIMOVIAN_CLOCK_ID -> R.font.asimovian
        CABINSKETCH_CLOCK_ID -> R.font.cabinsketch
        INDIEFLOWER_CLOCK_ID -> R.font.indieflower
        SPECIALELITE_CLOCK_ID -> R.font.specialelite
        DEADJIM_CLOCK_ID -> R.font.deadjim
        BUNGEE_OUTLINE_CLOCK_ID -> R.font.bungeeoutline
        RUBIK_GLITCH_CLOCK_ID -> R.font.rubikglitch
        RUBIK_WET_PAINT_CLOCK_ID -> R.font.rubikwetpaint
        else -> R.font.accuratist
    }

    /**
     * Per-font line spacing multipliers, tuned to leave a consistent visual gap between the hour
     * and minute lines of the large clock.
     */
    fun lineSpacingRes(clockId: String): Int = when (clockId) {
        ALBERT_SANS_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_albertsans
        BLAKA_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_blaka
        MYSTERY_QUEST_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_mysteryquest
        RIDGE_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_ridge
        BEAUTY_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_beauty
        SFPRO_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_sfpro
        ACCURATIST_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_accuratist
        NOTHINGDOT_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_nothingdot
        ASIMOVIAN_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_asimovian
        CABINSKETCH_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_cabinsketch
        INDIEFLOWER_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_indieflower
        SPECIALELITE_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_specialelite
        DEADJIM_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_deadjim
        BUNGEE_OUTLINE_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_bungeeoutline
        RUBIK_GLITCH_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_rubikglitch
        RUBIK_WET_PAINT_CLOCK_ID -> R.dimen.keyguard_clock_line_spacing_scale_rubikwetpaint
        else -> R.dimen.keyguard_clock_line_spacing_scale
    }
}
