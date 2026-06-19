package org.example.project.utils.converter

import androidx.compose.ui.unit.Dp

fun Converter.toDp(pixel: Float): Dp { return with(density) { pixel.toDp() } }