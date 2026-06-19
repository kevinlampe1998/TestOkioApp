package org.example.project.utils.converter

import androidx.compose.ui.geometry.Offset
import org.example.project.types.point.Point

fun Converter.toPoint(offset: Offset): Point { return Point(toDp(offset.x), toDp(offset.y)) }