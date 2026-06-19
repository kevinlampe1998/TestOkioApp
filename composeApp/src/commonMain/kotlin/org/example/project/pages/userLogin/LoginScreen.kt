package org.example.project.pages.userLogin

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.onClick
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.ExperimentalDecomposeApi
import org.example.project.navigation.RootComponent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.enums.MainScreen
import org.example.project.enums.userRelated.LoginResults
import org.example.project.koinGlobalState.AppStore
import org.example.project.types.user.checkCurrentUserInDataStorage
import org.example.project.utils.supermarketUtils.getAllSupermarkets
import org.koin.compose.koinInject
import kotlin.uuid.ExperimentalUuidApi

@Suppress("RememberReturnType")
@OptIn(ExperimentalDecomposeApi::class, ExperimentalFoundationApi::class, ExperimentalUuidApi::class)
@Composable
fun LoginScreen(component: LoginComponent, rootComponent: RootComponent) {

    val username = rememberTextFieldState()
    val password = rememberTextFieldState()

    val store = koinInject<AppStore>()
    val state by store.state.collectAsState()

    var loginResults by remember { mutableStateOf<LoginResults>(LoginResults.Initial) }

    LaunchedEffect(loginResults) {
        if (loginResults == LoginResults.Successfully_logged_in) {
            val currentUserFromDataStorage = checkCurrentUserInDataStorage().value
            store.update { it.copy(
                user = currentUserFromDataStorage,
                supermarkets = getAllSupermarkets(currentUserFromDataStorage.username).value
            ) }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.padding(5.dp)) { Text("Login") }
            Column(Modifier.padding(5.dp)) {

                listOf<String>("Username", "Password").forEach { text ->
                    Box(
                        modifier = Modifier.border(
                            color = Color.Black,
                            width = 2.dp,
                            shape = RoundedCornerShape(50.dp),
                        )
                    ) {
                        TextField(
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent,
                                errorContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent
                            ),
                            state = if (text == "Username") username else password,
                            label = { Text(text, modifier = Modifier.background(Color.Transparent)) },
                        )
                    }
                    Box(Modifier.height(5.dp)) // just space
                }
            }
            Column(Modifier.padding(5.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Button(
                    onClick = {
                        if (username.text.toString() != "" && password.text.toString() != "") {
                            loginResults = component.login(username.text.toString(), password.text.toString())
                        } else loginResults = LoginResults.Please_fill_out_all_inputs
                    },
                ) { Text("Submit") }
                Box() {
                    Text(
                        text = if (loginResults != LoginResults.Initial) {
                            loginResults.toString() } else { "" },
                        color = Color.Red
                    )
                }
                Box(
                    modifier = Modifier
                        .combinedClickable(onClick = { rootComponent.navigate(MainScreen.userRegister) })
                ) { Text("Register instead") }
            }
        }
    }
}