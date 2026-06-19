package org.example.project.types.supermarket

import org.example.project.types.polygon.Polygon
import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getEmptySupermarketValue(): Supermarket {
    return Supermarket(
        getEmptyUuidValue(),
        "",
        Polygon(getEmptyUuidValue(), listOf()),
        "",
        "",
        "",
        "",
        ""
    )
}