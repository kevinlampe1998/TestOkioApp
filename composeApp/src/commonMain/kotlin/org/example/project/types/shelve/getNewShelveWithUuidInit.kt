package org.example.project.types.shelve

import org.example.project.types.polygon.Polygon
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun getNewShelveWithUuidInit(): Shelve {
    return Shelve(Uuid.random(), Polygon(Uuid.random(), listOf()))
}