package org.example.project.types.supermarket

import org.example.project.enums.SupermarketAttribute
import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.types.uuid.getEmptyUuidValue
import org.example.project.types.uuid.isPresent
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Supermarket.withNewPoints(points: List<Point>): Supermarket { // to hold the current uuid of polygon/supermarket
    return this.withNewAttribute(
        Polygon(
            if (this.polygon.id == getEmptyUuidValue()) Uuid.random() else this.polygon.id,
            points
        ),
        SupermarketAttribute.Polygon
    )
}