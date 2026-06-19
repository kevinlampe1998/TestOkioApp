package org.example.project.pages.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkivanov.decompose.ExperimentalDecomposeApi
import org.example.project.colors.Print
import org.example.project.colors.ProjectColor
import org.example.project.enums.MainScreen
import org.example.project.enums.userRelated.UserStatus
import org.example.project.enums.userRelated.UserStatus.Initial
import org.example.project.koinGlobalState.AppStore
import org.example.project.navigation.RootComponent
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.types.user.User
import org.example.project.utils.ui.BlueFullSizeWidthButtonWithText
import org.koin.compose.koinInject
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalDecomposeApi::class, ExperimentalFoundationApi::class, ExperimentalUuidApi::class)
@Composable
fun HomeScreen(component: HomeComponent, rootComponent: RootComponent) {
    val print = Print(object {})

    val globalStore: AppStore = koinInject()
    val globalState by globalStore.state.collectAsState()

    val username = rememberTextFieldState()
    val password = rememberTextFieldState()

    val userStatus by remember { mutableStateOf<UserStatus>(Initial) }

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {

        if (component.getUserStatus(globalState) == UserStatus.Not_logged_in) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(
                    onClick = { rootComponent.navigate(MainScreen.userRegister) },
                    modifier = Modifier.padding(5.dp).width(200.dp),
                ) { Text("Register") }
                Button(
                    onClick = { rootComponent.navigate(MainScreen.userLogin) },
                    modifier = Modifier.padding(5.dp).width(200.dp)
                ) { Text("Login") }
            }
        } else {
            Column(Modifier.padding(20.dp)) {
                Box() { Text(text = globalState.user.username, color = ProjectColor.blue, fontSize = 30.sp) }
                Box() { Text("TODO: User data") }
                Box() { Text("TODO: Analysis") }
                Box() { Text("TODO: History") }
                Box() { Text("TODO: Alarm") }
                Box() { Text("TODO: Search") }
                Box() { Text("TODO: Supermarket names") }
                Box() { Text("TODO: Nutrition names") }
//                Box(Modifier
//                    .fillMaxWidth()
//                    .height(30.dp)
//                    .background(ProjectColor.blue, RoundedCornerShape(10.dp))
//                    .onClick { globalStore.update { it.copy(user = User(Uuid.random(), "", "")) } },
//                    contentAlignment = Alignment.Center
//                ) { Text("Logout", color = Color.White) }
                BlueFullSizeWidthButtonWithText("Logout",
                    { globalStore.update { it.copy(user = User(Uuid.random(), "", "")) } })
            }
        }


    }
}