package org.example.project.types.shelve

import org.example.project.types.polygon.getPolygonWithDpAsString
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getSerializableShelve(shelve: Shelve): SerializableShelve {
    return SerializableShelve(
        shelve.id,
        getPolygonWithDpAsString(shelve.polygon),
        shelve.color.toString()
    )
}