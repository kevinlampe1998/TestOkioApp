package org.example.project.types.supermarket

import kotlinx.serialization.Serializable

@Serializable
data class CurrentSupermarketDirectory(

    @Serializable
    val name: String

)