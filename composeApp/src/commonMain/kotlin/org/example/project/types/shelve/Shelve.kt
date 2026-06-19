package org.example.project.types.shelve

import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable
import org.example.project.colors.ProjectColor
import org.example.project.types.polygon.Polygon
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class Shelve @OptIn(ExperimentalUuidApi::class) constructor(

    val id: Uuid,

    val polygon: Polygon,

    val color: Color = ProjectColor.blue

)

@Serializable
data class ShelveWithColorAsStr @OptIn(ExperimentalUuidApi::class) constructor(

    @Serializable
    val id: Uuid,

    @Serializable
    val polygon: Polygon,

    @Serializable
    val color: String = ProjectColor.blue.toString()

)