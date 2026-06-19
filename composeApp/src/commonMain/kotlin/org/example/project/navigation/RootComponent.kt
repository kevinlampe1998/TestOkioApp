package org.example.project.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.ExperimentalDecomposeApi
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import org.example.project.enums.MainScreen
import org.example.project.pages.home.HomeComponent
import org.example.project.pages.supermarketList.SupermarketListComponent
import org.example.project.pages.superMarketMap.SupermarketMapComponent
import org.example.project.pages.userLogin.LoginComponent
import org.example.project.pages.userRegister.RegisterComponent

@ExperimentalDecomposeApi
class RootComponent(
    componentContext: ComponentContext
): ComponentContext by componentContext {
    private val navigation = StackNavigation<Configuration>()

    val childStack = childStack(
        source = navigation,
        serializer = Configuration.serializer(),
        initialConfiguration = Configuration.LoginConfiguration,
        handleBackButton = true,
        childFactory = ::createChild
    )

    fun navigate(route: MainScreen) {
        val configuration = when(route) {
            MainScreen.home -> Configuration.HomeConfiguration
            MainScreen.userRegister -> Configuration.RegisterConfiguration
            MainScreen.userLogin -> Configuration.LoginConfiguration
            MainScreen.supermarketList -> Configuration.ShoppingListConfiguration
            MainScreen.superMarketMap -> Configuration.SupermarketMap2Configuration
        }
        navigation.bringToFront(configuration)
    }

    private fun createChild(configuration: Configuration, componentContext: ComponentContext): Child {
        return when (configuration) {
            Configuration.HomeConfiguration ->
                Child.HomeChild(HomeComponent(componentContext))
            Configuration.RegisterConfiguration ->
                Child.RegisterChild(RegisterComponent(componentContext))
            Configuration.LoginConfiguration ->
                Child.LoginChild(LoginComponent(componentContext))
            Configuration.ShoppingListConfiguration ->
                Child.ShoppingListChild(SupermarketListComponent(componentContext))
            Configuration.SupermarketMap2Configuration ->
                Child.SupermarketMap2Child(SupermarketMapComponent(componentContext))
        }
    }



}