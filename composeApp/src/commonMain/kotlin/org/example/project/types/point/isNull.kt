package org.example.project.types.point

import androidx.compose.ui.unit.dp

fun Point.isNull(): Boolean { return this == Point(0.dp, 0.dp) }