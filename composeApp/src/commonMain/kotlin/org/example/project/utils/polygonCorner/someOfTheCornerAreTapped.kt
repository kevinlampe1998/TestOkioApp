package org.example.project.utils.polygonCorner

import androidx.compose.ui.geometry.Offset

fun someOfTheCornerIsTapped(touchPosition: Offset, polygonPoints: List<Offset>): List<Offset> {
    var inRange = mutableListOf<Offset>()
    for (i in 0..<polygonPoints.size) {
        if (isTapInRangeOfPolygonCorner(polygonPoints[i], touchPosition)) {
            inRange.add(polygonPoints[i])
        }
    }
    return inRange.toList()
}