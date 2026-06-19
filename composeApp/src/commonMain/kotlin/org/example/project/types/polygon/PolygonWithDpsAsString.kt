package org.example.project.types.polygon

import kotlinx.serialization.Serializable
import org.example.project.types.point.PointWithDpsAsString
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class PolygonWithDpsAsString @OptIn(ExperimentalUuidApi::class) constructor(
    @Serializable
    val id: Uuid,

    @Serializable
    val pointsWithDpsAsString: List<PointWithDpsAsString>
)