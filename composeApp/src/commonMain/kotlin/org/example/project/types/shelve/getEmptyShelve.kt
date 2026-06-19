package org.example.project.types.shelve

import org.example.project.types.polygon.getEmptyPolygonValue
import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getEmptyShelve(): Shelve {
    return Shelve(
        getEmptyUuidValue(),
        getEmptyPolygonValue()
    )
}