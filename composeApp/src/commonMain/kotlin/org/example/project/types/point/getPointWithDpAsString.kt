package org.example.project.types.point

fun getPointWithDpAsString(point: Point): PointWithDpsAsString {
    val xString = point.x.toString() // x was before dp
    val yString = point.y.toString() // y was before dp
    return PointWithDpsAsString(xString, yString)
}