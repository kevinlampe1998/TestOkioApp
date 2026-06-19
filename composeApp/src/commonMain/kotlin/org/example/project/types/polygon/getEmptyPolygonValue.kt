package org.example.project.types.polygon

import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getEmptyPolygonValue(): Polygon {
    return Polygon(getEmptyUuidValue(), listOf())
}