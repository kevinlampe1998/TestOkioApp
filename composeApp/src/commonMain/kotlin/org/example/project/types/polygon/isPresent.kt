package org.example.project.types.polygon

fun Polygon.isPresent(): Boolean {
    return this != getEmptyPolygonValue()
}