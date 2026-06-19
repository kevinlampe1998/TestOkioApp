package org.example.project.navigation

import org.example.project.pages.home.HomeComponent
import org.example.project.pages.supermarketList.SupermarketListComponent
import org.example.project.pages.superMarketMap.SupermarketMapComponent
import org.example.project.pages.userLogin.LoginComponent
import org.example.project.pages.userRegister.RegisterComponent

sealed class Child {
    data class HomeChild(val component: HomeComponent): Child()
    data class RegisterChild(val component: RegisterComponent): Child()
    data class LoginChild(val component: LoginComponent): Child()
    data class ShoppingListChild(val component: SupermarketListComponent): Child()
    data class SupermarketMap2Child(val component: SupermarketMapComponent): Child()
}