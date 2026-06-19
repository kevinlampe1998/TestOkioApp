package org.example.project.types.supermarket

fun Supermarket.nameStreetNr(): String {
    return if (this.isPresent()) { "${this.name}-${this.street}-${this.streetNumber}" } else ""
}