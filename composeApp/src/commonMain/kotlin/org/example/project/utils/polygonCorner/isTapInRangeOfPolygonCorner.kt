package org.example.project.utils.polygonCorner


import androidx.compose.ui.geometry.Offset

fun isTapInRangeOfPolygonCorner(cornerPoint: Offset, tapPoint: Offset): Boolean {
    val maxDp = 20f
    return (maxDp - getDistance(cornerPoint, tapPoint)) > 0f
}