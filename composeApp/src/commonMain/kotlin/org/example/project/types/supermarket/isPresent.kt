package org.example.project.types.supermarket

fun Supermarket.isPresent(): Boolean {
    return this != getEmptySupermarketValue()
}