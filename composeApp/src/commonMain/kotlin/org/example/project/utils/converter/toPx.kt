package org.example.project.utils.converter

import androidx.compose.ui.unit.Dp

fun Converter.toPx(dp: Dp): Float  { return with(density) { dp.toPx() } }