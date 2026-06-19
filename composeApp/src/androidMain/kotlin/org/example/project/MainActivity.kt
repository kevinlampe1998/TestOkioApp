package org.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.arkivanov.decompose.ExperimentalDecomposeApi

//import com.arkivanov.decompose.defaultComponentContext // old, before 3.0
import com.arkivanov.decompose.retainedComponent // 3.0 or higher
import org.example.project.koinGlobalState.appModule
import org.example.project.navigation.RootComponent
import org.koin.core.context.startKoin

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalDecomposeApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        // (fullscreen) display
//        enableEdgeToEdge() // by commenting out, no different expected ???

        // bottom bar is hidden, by swiping up on bottom area of phone, bottom bar is shown
//        WindowInsetsControllerCompat(window, window.decorView).let { controller ->
//            controller.hide(WindowInsetsCompat.Type.navigationBars())
//            controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
//        }

//        android:theme="@style/Theme.Material3.DayNight.NoActionBar"
//
//        android:windowSoftInputMode="adjustResize"
//
//        <item name="android:statusBarColor">@android:color/transparent</item>
//        <item name="android:navigationBarColor">@android:color/transparent</item>

        super.onCreate(savedInstanceState)

//        override
//        fun onCreate() {
//            super.onCreate(savedInstanceState)
////            WindowCompat.setDecorFitsSystemWindows(window, false)
//        }
//        onCreate()

        if (org.koin.core.context.GlobalContext.getOrNull() == null) {
            startKoin {
                modules(appModule)
            }
        }
        // old, before 3.0
        // val root = RootComponent(defaultComponentContext())

        // new, 3.0 or higher
        // retained, for turning screen horizontally & vertically
        val root = retainedComponent { context ->
            RootComponent(componentContext = context)
        }

        setContent {
            Scaffold { padding ->

                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .background(Color.Blue)
                ) {
                    App(root)
                }
            }
        }

    }
}

/*
@Composable
fun App(root: RootComponent) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues())
    ) {
        RootScreen(root)
    }
}*/


/*
Scaffold { padding ->

    Box(
        Modifier
            .fillMaxSize()
            .padding(padding)
            .background(Color.Blue)
    ) {
        App(root)
    }
}*/

//setContent {
//    Box(
//        Modifier
//            .background(Color.Blue)
//            .windowInsetsPadding(WindowInsets.statusBars)
//    ) {
//        Box(
//            Modifier
//                .background(Color.Red)
//                .windowInsetsPadding(WindowInsets.safeDrawing)
//        ) {
////                Spacer(
////                    Modifier
////                        .fillMaxSize()
////                        .padding(horizontal = 32.dp)
////                        .background(Color.White)
////                )
//            App(root)
//        }
//    }
//}