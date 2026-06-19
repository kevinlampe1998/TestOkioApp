package org.example.project.types.shelve

import org.example.project.colors.stringToColor
import org.example.project.enums.SupermarketAttribute
import org.example.project.types.polygon.asStandardPolygonType
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun SerializableShelve.asStandardShelveType(): Shelve {
    val newShelve = Shelve(
        this.id,
        this.polygon.asStandardPolygonType(),
        stringToColor(this.color)
    )
    return newShelve
}