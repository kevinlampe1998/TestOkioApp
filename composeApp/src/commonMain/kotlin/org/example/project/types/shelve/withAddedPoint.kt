package org.example.project.types.shelve

import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Shelve.withAddedPoint(point: Point): Shelve {
    return Shelve(
        this.id,
        Polygon(
            if (this.polygon.id == getEmptyUuidValue()) Uuid.random() else this.polygon.id,
            this.polygon.points.toMutableList().apply { add(point) }
        )
    )
}