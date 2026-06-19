package org.example.project.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Configuration {
    @Serializable data object HomeConfiguration: Configuration()
    @Serializable data object RegisterConfiguration: Configuration()
    @Serializable data object LoginConfiguration: Configuration()
    @Serializable data object ShoppingListConfiguration: Configuration()
    @Serializable data object SupermarketMap2Configuration: Configuration()

}