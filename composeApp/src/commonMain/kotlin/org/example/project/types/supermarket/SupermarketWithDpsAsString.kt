package org.example.project.types.supermarket

import kotlinx.serialization.Serializable
import org.example.project.types.polygon.PolygonWithDpsAsString
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class SupermarketWithDpsAsString @OptIn(ExperimentalUuidApi::class) constructor(
    @Serializable
    val id: Uuid,

    @Serializable
    val name: String,

    @Serializable
    val polygonWithDpsAsString: PolygonWithDpsAsString,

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

