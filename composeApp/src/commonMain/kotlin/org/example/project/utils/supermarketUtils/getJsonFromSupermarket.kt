package org.example.project.utils.supermarketUtils

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.encodeToJsonElement
import org.example.project.types.point.Point
import org.example.project.types.point.PointWithDpsAsString
import org.example.project.types.point.getPointWithDpAsString
import org.example.project.types.polygon.PolygonWithDpsAsString
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import org.example.project.utils.otherFileUtils.pJson
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun getJsonFromSupermarket(supermarket: Supermarket): JsonElement {
    val pointsWithDpsAsString: List<PointWithDpsAsString> = supermarket.polygon.points
        .map { getPointWithDpAsString(it) }
    val supermarketWithDpsAsString = SupermarketWithDpsAsString(
        supermarket.id,
        supermarket.name,
        PolygonWithDpsAsString(supermarket.polygon.id, pointsWithDpsAsString),
        supermarket.street,
        supermarket.streetNumber,
        supermarket.city,
        supermarket.postalCode,
        supermarket.note
    )
    return pJson().encodeToJsonElement(supermarketWithDpsAsString)
}



