package org.example.project.types.polygon

import org.example.project.types.point.getPointWithDpAsString
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getPolygonWithDpAsString(polygon: Polygon): PolygonWithDpsAsString {
    return PolygonWithDpsAsString(
        polygon.id,
        polygon.points.map { getPointWithDpAsString(it) }
    )
}