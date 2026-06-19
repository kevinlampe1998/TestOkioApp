package org.example.project.utils.polygonCorner

import androidx.compose.ui.geometry.Offset
import kotlin.math.pow
import kotlin.math.sqrt

fun getDistance(firstPoint: Offset, secondPoint: Offset): Float {
    val xResult = (firstPoint.x.toDouble() - secondPoint.x.toDouble()).pow(2.0)
    val yResult = (firstPoint.y.toDouble() - secondPoint.y.toDouble()).pow(2.0)
    val resultInPixel = sqrt(xResult + yResult)
    return resultInPixel.toFloat()
}