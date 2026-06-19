package org.example.project.types.point

import kotlinx.serialization.Serializable

@Serializable
data class PointWithDpsAsString(

    @Serializable
    val x: String,

    @Serializable
    val y: String,

    )