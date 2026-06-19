package org.example.project.types.shoppingList

import org.example.project.types.user.User

data class ShoppingList(

    val user: User,

    val list: List<ShoppingItem>

)