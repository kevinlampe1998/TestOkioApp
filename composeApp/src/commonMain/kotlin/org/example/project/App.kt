package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.arkivanov.decompose.ExperimentalDecomposeApi
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.navigation.RootComponent
import org.example.project.testAndroidOkio.createMainDir
import org.example.project.testOkioAndroid.appDataPath
import org.example.project.testOkioAndroid.platformFileSystem


@OptIn(ExperimentalDecomposeApi::class)
@Composable
fun App(root: RootComponent) {
//    startKoin {
//        modules(appModule)
//    }
//    RootScreen(root)
//    SupermarketScreen()
//    fileWriter()
//    KotlinxSerializer()
//    TestOkio()
//    val context = LocalContext.current

    var readFile by remember { mutableStateOf("") }

    var appDataRootPath by remember  { mutableStateOf("") }

    var readTestAppDataContent by remember { mutableStateOf("") }

    fun testAppDataPath(): String {
        try {
            val path = appDataPath()
            return path.toString()
        } catch(error: Exception) {
//            return "testAppDataPath: Something went wrong"
            return error.stackTraceToString()
        }
    }

    fun tryToWriteAndReadWithAppDataPath(): String {
        try {
            val dir = appDataPath() / "app-data"
            FileSystem.SYSTEM.createDirectories(dir)
            val path = "${appDataPath()}/app-data/text.txt".toPath()
            FileSystem.SYSTEM.write(path) { writeUtf8("test appData") }
            val testAppDataContent = FileSystem.SYSTEM.read(path) { readUtf8() }
            return testAppDataContent
        } catch(error: Exception) {
            return error.stackTraceToString()
        }
    }

    LaunchedEffect(true) {
        appDataRootPath = testAppDataPath()
        readTestAppDataContent = tryToWriteAndReadWithAppDataPath()
    }

    fun testReadFile(): String {
        try {
            if (!platformFileSystem().exists("test-file.txt".toPath())) {
                platformFileSystem().write("test-file.txt".toPath()) {
                    writeUtf8("test text")
                }
            }
            return platformFileSystem().read("test-file.txt".toPath()) { readUtf8() }
        } catch(error: Exception) {
            return error.stackTraceToString()
        }
    }

    var creatingMainDirResult by remember { mutableStateOf("") }

    LaunchedEffect(true) {
        creatingMainDirResult = createMainDir()
        readFile = testReadFile()
    }

    Column(Modifier.fillMaxSize().background(Color.White)) {

        Text("TestOkio")

        Text(creatingMainDirResult)

        Text(readFile)

        Text("appDataRootPath " + appDataRootPath)

        Text("readTestAppDataContent " + readTestAppDataContent)
    }

}

