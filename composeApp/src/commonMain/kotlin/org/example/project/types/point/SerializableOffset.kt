package org.example.project.types.point

import kotlinx.serialization.Serializable

@Serializable
data class SerializableOffset(

    @Serializable
    val x: Float,

    @Serializable
    val y: Float

)
