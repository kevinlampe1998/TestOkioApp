package org.example.project.testAndroidOkio

import okio.Path.Companion.toPath
import org.example.project.testOkioAndroid.platformFileSystem

fun createMainDir(): String {
    try {
        platformFileSystem().createDirectory("./main".toPath())
        return "Saved main dir successfully"
    } catch(error: Exception)  {
        return "createMainDir: Something went wrong!"
    }
}