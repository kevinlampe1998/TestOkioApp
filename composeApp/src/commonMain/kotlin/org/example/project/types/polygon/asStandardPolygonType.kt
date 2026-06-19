package org.example.project.types.polygon

import org.example.project.types.point.asStandardPointType
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun PolygonWithDpsAsString.asStandardPolygonType(): Polygon {
    return Polygon(this.id, this.pointsWithDpsAsString.map { it.asStandardPointType() })
}