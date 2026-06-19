package org.example.project.types.polygon

import kotlinx.serialization.Serializable
import org.example.project.types.point.Point
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Polygon @OptIn(ExperimentalUuidApi::class) constructor(

    @Serializable
    val id: Uuid,

    @Serializable
    val points: List<Point>

)