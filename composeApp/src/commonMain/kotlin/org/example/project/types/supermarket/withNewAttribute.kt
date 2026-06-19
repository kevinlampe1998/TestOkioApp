package org.example.project.types.supermarket

import org.example.project.enums.SupermarketAttribute
import org.example.project.types.polygon.Polygon
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun <T> Supermarket.withNewAttribute(attribute: T, type: SupermarketAttribute): Supermarket {
    return Supermarket(
        (if (type == SupermarketAttribute.Id) (attribute as Uuid) else this.id),
        (if (type == SupermarketAttribute.Name) (attribute as String) else this.name),
        (if (type == SupermarketAttribute.Polygon) (attribute as Polygon) else this.polygon),
        (if (type == SupermarketAttribute.Street) (attribute as String) else this.street),
        (if (type == SupermarketAttribute.StreetNumber) (attribute as String) else this.streetNumber),
        (if (type == SupermarketAttribute.City) (attribute as String) else this.city),
        (if (type == SupermarketAttribute.PostalCode) (attribute as String) else this.postalCode),
        (if (type == SupermarketAttribute.Note) (attribute as String) else this.note),
    )
}