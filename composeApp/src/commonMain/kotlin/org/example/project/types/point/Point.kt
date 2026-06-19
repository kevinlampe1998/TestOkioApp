package org.example.project.types.point

import androidx.compose.ui.unit.Dp
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class Point(

    @Serializable
    @Contextual
    val x: Dp,

    @Serializable
    @Contextual
    val y: Dp
)