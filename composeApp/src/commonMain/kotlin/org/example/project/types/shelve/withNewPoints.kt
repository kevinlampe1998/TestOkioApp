package org.example.project.types.shelve

import org.example.project.enums.SupermarketAttribute
import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.withNewAttribute
import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Shelve.withNewPoints(points: List<Point>): Shelve { // to hold the current uuid of polygon/supermarket
    return Shelve(this.id, Polygon(this.polygon.id, points), this.color)
}