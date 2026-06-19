package org.example.project.enums

import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

enum class SupermarketAttribute {
    Id,
    Name,
    Polygon,
    Street,
    StreetNumber,
    City,
    PostalCode,
    Note
}