package org.example.project

import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
//import com.arkivanov.decompose.defaultComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.decompose.ExperimentalDecomposeApi
import com.arkivanov.decompose.extensions.compose.lifecycle.LifecycleController
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.arkivanov.essenty.lifecycle.destroy
import com.arkivanov.essenty.lifecycle.resume
import org.example.project.koinGlobalState.appModule
import org.example.project.navigation.RootComponent
import org.koin.core.context.startKoin

@OptIn(ExperimentalDecomposeApi::class)
fun main() = application {
    var lifecycle = remember { LifecycleRegistry() }

    val windowState = rememberWindowState(
        width = 400.dp,
        height = 800.dp,
        position = WindowPosition(Alignment.TopStart)
    )



    startKoin { modules(appModule) }

    val root = remember {
        RootComponent(
            componentContext = DefaultComponentContext(lifecycle = lifecycle)
        )
    }

    LifecycleController(lifecycle, windowState)

    Window(
        onCloseRequest = ::exitApplication,
        state = windowState,
        title = "KotlinProject",
    ) {
        App(root)
    }

}