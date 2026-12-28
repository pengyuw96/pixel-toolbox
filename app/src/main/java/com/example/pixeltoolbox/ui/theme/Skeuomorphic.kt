/*
 * Pixel Toolbox (像素工具箱)
 * Copyright (C) 2026 Pixel Toolbox Project
 * SPDX-License-Identifier: GPL-3.0-or-later
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 */

package com.example.pixeltoolbox.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.large,
    backgroundColor: Color = iOSCardBackground,
    content: @Composable BoxScope.() -> Unit
) {
    Surface(modifier.padding(vertical = 4.dp), shape = shape, color = backgroundColor,
        contentColor = MaterialTheme.colorScheme.onSurface) {
        Box(Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun iOSButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    shape: Shape = ButtonDefaults.shape,
    backgroundColor: Color = iOSBlue,
    contentColor: Color = contentColorFor(backgroundColor),
    content: @Composable BoxScope.() -> Unit
) {
    Button(onClick, modifier.heightIn(min = 48.dp), shape = shape,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor, contentColor = contentColor)) {
        Box(content = content)
    }
}

@Composable
fun iOSOutlineButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    shape: Shape = ButtonDefaults.shape,
    content: @Composable BoxScope.() -> Unit
) {
    OutlinedButton(onClick, modifier.heightIn(min = 48.dp), shape = shape) { Box(content = content) }
}

// ── Backward compat aliases for existing code ──
@Composable
fun SkeuomorphicCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.large,
    backgroundColor: Color = iOSGlassWhite,
    content: @Composable BoxScope.() -> Unit
) = GlassCard(modifier, shape, backgroundColor, content)

@Composable
fun SkeuomorphicButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    shape: Shape = ButtonDefaults.shape,
    backgroundColor: Color = iOSBlue,
    content: @Composable BoxScope.() -> Unit
) = iOSButton(modifier, onClick, shape, backgroundColor, contentColorFor(backgroundColor), content)
