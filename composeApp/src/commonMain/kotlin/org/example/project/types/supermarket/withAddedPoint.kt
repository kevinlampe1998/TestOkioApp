package org.example.project.types.supermarket

import org.example.project.enums.SupermarketAttribute
import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Supermarket.withAddedPoint(point: Point): Supermarket {
    val newSupermarket = this.withNewAttribute(
        Polygon(
            if (this.polygon.id == getEmptyUuidValue()) Uuid.random() else this.polygon.id,
            this.polygon.points.toMutableList().apply { add(point) }
        ),
        SupermarketAttribute.Polygon
    )
    return newSupermarket
}