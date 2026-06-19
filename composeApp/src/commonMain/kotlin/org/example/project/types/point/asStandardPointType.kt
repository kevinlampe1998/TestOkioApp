package org.example.project.types.point

import androidx.compose.ui.unit.dp

fun PointWithDpsAsString.asStandardPointType(): Point {
    return Point(
        this.x.replace(".dp", "").toFloat().dp,
        this.y.replace(".dp", "").toFloat().dp
    )
}