/*
 * ShizuCallRecorder: FOSS Call recording powered through ADB/Shizuku!
 *  Copyright (C) 2026-present kitsumed (Med)
 *  This software is licensed under the GNU General Public License v3 or later, with additional terms as permitted under Section 7.
 *  The full license text is available in the LICENSE file at the root of this project.
 *  This software is distributed WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 */

package com.example.pixeltoolbox.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Material Design legacy (keep for compat) ──
// Deep green used by call-recording notifications (ported from ShizuCallRecorder)
val Green40 = Color(0xFF386B20)
val md_theme_light_primary = Color(0xFF006C4C)
val md_theme_light_onPrimary = Color(0xFFFFFFFF)
val md_theme_light_primaryContainer = Color(0xFF89F8C7)
val md_theme_light_onPrimaryContainer = Color(0xFF002114)
val md_theme_dark_primary = Color(0xFF6CDBAC)
val md_theme_dark_onPrimary = Color(0xFF003826)
val md_theme_dark_primaryContainer = Color(0xFF005239)
val md_theme_dark_onPrimaryContainer = Color(0xFF89F8C7)

// Aliases for existing screens. Resolve colors inside the active Material theme.
val iOSBlue: Color
    @Composable get() = MaterialTheme.colorScheme.primary
val iOSGreen: Color
    @Composable get() = MaterialTheme.colorScheme.tertiary
val iOSRed: Color
    @Composable get() = MaterialTheme.colorScheme.error
val iOSOrange: Color
    @Composable get() = MaterialTheme.colorScheme.secondary
val iOSLabel: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface
val iOSSecondaryLabel: Color
    @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
val iOSTertiaryLabel: Color
    @Composable get() = MaterialTheme.colorScheme.outline
val iOSNavUnselected: Color
    @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
val iOSBackground: Color
    @Composable get() = MaterialTheme.colorScheme.background
val iOSCardBackground: Color
    @Composable get() = MaterialTheme.colorScheme.surfaceColorAtElevation(2.dp)
val iOSSeparator: Color
    @Composable get() = MaterialTheme.colorScheme.outlineVariant
val iOSFill: Color
    @Composable get() = MaterialTheme.colorScheme.surfaceVariant
val iOSGlassWhite: Color
    @Composable get() = MaterialTheme.colorScheme.surfaceColorAtElevation(2.dp)
val iOSGlassBorder: Color
    @Composable get() = MaterialTheme.colorScheme.outlineVariant
