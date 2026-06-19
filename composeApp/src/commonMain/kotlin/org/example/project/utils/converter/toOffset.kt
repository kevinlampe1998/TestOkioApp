package org.example.project.utils.converter

import androidx.compose.ui.geometry.Offset
import org.example.project.types.point.Point

fun Converter.toOffset(point: Point): Offset { return Offset(toPx(point.x), toPx(point.y)) }