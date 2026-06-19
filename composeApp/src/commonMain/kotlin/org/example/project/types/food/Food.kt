package org.example.project.types.food

import org.example.project.types.point.Point

class Food(

    val name: String,

    val point: Point,

    val type: String,

    val weight: String,

    val amount: Float,

    val note: String

)

enum class FoodType {
    Undefined, Vegetable, Fruit, Meat_Product, Milk_Product
}