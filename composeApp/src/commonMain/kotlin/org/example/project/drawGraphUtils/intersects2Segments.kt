package org.example.project.drawGraphUtils

import androidx.compose.ui.unit.Density
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.types.point.Point
import org.example.project.utils.converter.Converter
import org.example.project.utils.converter.toDp
import org.example.project.utils.converter.toPx
import org.example.project.utils.float.greaterThan

fun intersects2Segments(segmentOne: Pair<Point, Point>, segmentTwo: Pair<Point, Point>, density: Density): Pair<Boolean, Point> {
    val converter = Converter(density)
    val x1 = converter.toPx(segmentOne.first.x)
    val y1 = converter.toPx(segmentOne.first.y)

    val x2 = converter.toPx(segmentOne.second.x)
    val y2 = converter.toPx(segmentOne.second.y)

    val x3 = converter.toPx(segmentTwo.first.x)
    val y3 = converter.toPx(segmentTwo.first.y)

    val x4 = converter.toPx(segmentTwo.second.x)
    val y4 = converter.toPx(segmentTwo.second.y)

    val t = ((x1 -x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / ((x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4))
    val Px = x1 + t * (x2 - x1)
    val Py = y1 + t * (y2 - y1)

    val intersectionPoint = Point(converter.toDp(Px), converter.toDp(Py))

    var booleanAnswer = true

    val segmentOneHigherX = if (segmentOne.first.x > segmentOne.second.x) segmentOne.first.x else segmentOne.second.x
    val segmentOneLowerX = if (segmentOne.first.x < segmentOne.second.x) segmentOne.first.x else segmentOne.second.x

    val segmentOneHigherY = if (segmentOne.first.y > segmentOne.second.y) segmentOne.first.y else segmentOne.second.y
    val segmentOneLowerY = if (segmentOne.first.y < segmentOne.second.y) segmentOne.first.y else segmentOne.second.y

    val segmentTwoHigherX = if (segmentTwo.first.x > segmentTwo.second.x) segmentTwo.first.x else segmentTwo.second.x
    val segmentTwoLowerX = if (segmentTwo.first.x < segmentTwo.second.x) segmentTwo.first.x else segmentTwo.second.x

    val segmentTwoHigherY = if (segmentTwo.first.y > segmentTwo.second.y) segmentTwo.first.y else segmentTwo.second.y
    val segmentTwoLowerY = if (segmentTwo.first.y < segmentTwo.second.y) segmentTwo.first.y else segmentTwo.second.y

    if (intersectionPoint.x > segmentOneHigherX || intersectionPoint.x < segmentOneLowerX) booleanAnswer = false
    if (intersectionPoint.y > segmentOneHigherY || intersectionPoint.y < segmentOneLowerY) booleanAnswer = false

    if (intersectionPoint.x > segmentTwoHigherX || intersectionPoint.x < segmentTwoLowerX) booleanAnswer = false
    if (intersectionPoint.y > segmentTwoHigherY || intersectionPoint.y < segmentTwoLowerY) booleanAnswer = false


    // at the end the values should be still dp
    return Pair(
        booleanAnswer,
        intersectionPoint
    )
}