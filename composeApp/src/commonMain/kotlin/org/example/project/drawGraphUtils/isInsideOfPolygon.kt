package org.example.project.drawGraphUtils

import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.example.project.types.point.Point

fun Point.isInsideOfPolygon(polygonPoints: List<Point>, screenWidth: Dp, density: Density): Pair<Boolean, List<Point>> { // inside a single polygon
    val point = this
    val pointTilRightEnd = Pair(point, Point(screenWidth, point.y))
    val pointTilLeftEnd = Pair(Point(0.dp, point.y), point)

    println("point $point")
    println("pointTilRightEnd $pointTilRightEnd")

    var intersectionAmount = 0
    var intersectionPoints = mutableListOf<Point>()

    for (i in 0..polygonPoints.size - 2) {
        val intersects = intersects2Segments(
            pointTilRightEnd,
            Pair(polygonPoints[i], polygonPoints[i + 1]),
            density
        )
        if (intersects.first) intersectionAmount += 1
        if (intersects.first) intersectionPoints.add(intersects.second)
    }

    val intersectsLastAndFirst = intersects2Segments(
        pointTilRightEnd,
        Pair(
            polygonPoints[polygonPoints.size - 1],
            polygonPoints[0]
        ),
        density
    )

    if (intersectsLastAndFirst.first) intersectionAmount += 1
    if (intersectsLastAndFirst.first) intersectionPoints.add(intersectsLastAndFirst.second)

    println("intersectionAmount $intersectionAmount")
    println("intersectionPoints ${intersectionPoints.toString()}")

    return Pair(
        intersectionAmount.mod(2) > 0,
        intersectionPoints
    )
}
