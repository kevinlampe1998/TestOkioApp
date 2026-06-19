package org.example.project.types.shelve

import kotlinx.serialization.Serializable
import org.example.project.types.polygon.Polygon
import org.example.project.types.polygon.PolygonWithDpsAsString
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class SerializableShelve @OptIn(ExperimentalUuidApi::class) constructor(

    @Serializable
    val id: Uuid,

    @Serializable
    val polygon: PolygonWithDpsAsString,

    @Serializable
    val color: String
)