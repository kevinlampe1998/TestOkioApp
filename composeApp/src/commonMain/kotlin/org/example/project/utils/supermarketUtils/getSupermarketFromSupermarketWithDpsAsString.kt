package org.example.project.utils.supermarketUtils

import androidx.compose.ui.unit.dp
import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getSupermarketFromSupermarketWithDpsAsString(supermarketWithDpsAsString: SupermarketWithDpsAsString): Supermarket {

    return Supermarket(
        supermarketWithDpsAsString.id,
        supermarketWithDpsAsString.name,
        Polygon(
            supermarketWithDpsAsString.polygonWithDpsAsString.id,
            supermarketWithDpsAsString.polygonWithDpsAsString.pointsWithDpsAsString.map { pointWithDpsAsString ->
                val point = Point(
                    pointWithDpsAsString.x.split(".")[0].toFloat().dp,
                    pointWithDpsAsString.y.split(".")[0].toFloat().dp,
                )
                return@map point
            }
        ),
        supermarketWithDpsAsString.street,
        supermarketWithDpsAsString.streetNumber,
        supermarketWithDpsAsString.city,
        supermarketWithDpsAsString.postalCode,
        supermarketWithDpsAsString.note,

    );
}