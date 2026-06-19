package org.example.project.types.supermarket

import kotlinx.serialization.Serializable
import org.example.project.types.polygon.Polygon
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Supermarket @OptIn(ExperimentalUuidApi::class) constructor(

    @Serializable
    val id: Uuid,

    @Serializable
    val name: String,

    @Serializable
    val polygon: Polygon,

    @Serializable
    val street: String,

    @Serializable
    val streetNumber: String,

    @Serializable
    val city: String,

    @Serializable
    val postalCode: String,

    @Serializable
    val note: String

)