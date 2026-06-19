package org.example.project.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkivanov.decompose.ExperimentalDecomposeApi
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.example.project.colors.ProjectColor
import org.example.project.enums.MainScreen
import org.example.project.icons.LucideHouse
import org.example.project.icons.LucideLayoutDashboard
import org.example.project.icons.MaterialIconsClose
import org.example.project.koinGlobalState.AppStore
import org.example.project.navigation.Child.HomeChild
import org.example.project.pages.home.HomeScreen
import org.example.project.pages.supermarketList.ShoppingList
import org.example.project.pages.superMarketMap.SupermarketMapScreen
import org.example.project.pages.userLogin.LoginScreen
import org.example.project.pages.userRegister.RegisterScreen
import org.example.project.types.user.checkCurrentUserInDataStorage
import org.example.project.utils.time.setTimeout
import org.example.project.utils.ui.NavButtonImgVec
import org.koin.compose.koinInject

@OptIn(ExperimentalDecomposeApi::class)
@Composable
fun RootScreen(rootComponent: RootComponent) {
//    val childStack by component.childStack.subscribeAsState()

    val store = koinInject<AppStore>()
    val state by store.state.collectAsState()

    val currentScreen by rootComponent.childStack.subscribeAsState()
    var screenInstance by remember { mutableStateOf("") }

    LaunchedEffect(true) {
        val readResult = checkCurrentUserInDataStorage()
        if (!readResult.isNull) store.update { it.copy(user = readResult.value) }
    }

    LaunchedEffect(currentScreen.active) {
        screenInstance = currentScreen
            .active
            .instance
            .toString()
            .split("(")[1]
            .dropLast(0)
            .split("=")[1]
            .split(".")[4]
    }

    LaunchedEffect(state.user, true, currentScreen.active) {
        if (
            (state.user.username != "" && screenInstance == MainScreen.userLogin.toString()) ||
            (state.user.username != "" && screenInstance == MainScreen.userRegister.toString())
        ) { rootComponent.navigate(MainScreen.home) }
        if (
            (state.user.username == "" && screenInstance == MainScreen.home.toString()) ||
            (state.user.username == "" && screenInstance == MainScreen.supermarketList.toString())
        ) { rootComponent.navigate(MainScreen.userLogin) }
    }

    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        // Screen
        Children(stack = rootComponent.childStack, Modifier.weight(1f)) { // for Boris
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                when (val child = it.instance) {
                    is HomeChild -> HomeScreen(child.component, rootComponent = rootComponent)
                    is Child.RegisterChild -> RegisterScreen(child.component, rootComponent = rootComponent)
                    is Child.LoginChild -> LoginScreen(child.component, rootComponent = rootComponent)
                    is Child.ShoppingListChild -> ShoppingList(child.component, rootComponent = rootComponent)
                    is Child.SupermarketMap2Child -> SupermarketMapScreen(child.component, rootComponent = rootComponent)
                }
            }
        }
//        Column {
//            BottomNote(screenInstance)
            // Navigation Bar Bottom
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier
                    .background(Color(0xFF007ca3))
                    .height(50.dp)
                    .fillMaxWidth()
            ) {
                listOf<MainScreen>(
                    MainScreen.home,
//                    MainScreen.shoppingList,
                    MainScreen.superMarketMap
                ).forEachIndexed { i, screenName ->
//                    Box(
//                        contentAlignment = Alignment.Center,
//                        modifier = Modifier.weight(1f)
//                            .fillMaxHeight()
//                            .padding(5.dp, 0.dp)
//                            .clickable { rootComponent.navigate(screenName) }
//                    ) {
//                        Image(
//                            imageVector = when (screenName) {
//                                MainScreen.home -> LucideHouse
////                                MainScreen.shoppingList -> MaterialIconsFormatListBulleted
//                                MainScreen.superMarketMap -> LucideLayoutDashboard
//                                else -> MaterialIconsClose
//                            },
//                            contentDescription = screenName.toString(),
//                        )
//                    }
//                    BlueFullSizeWidthButtonWithImageVector(
//                            when (screenName) {
//                                MainScreen.home -> LucideHouse
//                                MainScreen.superMarketMap -> LucideLayoutDashboard
//                                else -> MaterialIconsClose
//                            }
//                        , { rootComponent.navigate(screenName) }
//                    )
                    NavButtonImgVec(
                        if (screenName == MainScreen.home) LucideHouse
                        else if (screenName == MainScreen.superMarketMap) LucideLayoutDashboard
                        else MaterialIconsClose,
                        screenName.toString(),
                        { rootComponent.navigate(screenName) },
                        110.dp
                    )
                }
            }
//        }

    }
}
