package org.example.project.utils.existsInstanceInDataStorage

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.types.user.User

fun existsUserInDataStorage(user: User): Boolean {
    val print = Print(object {})
    val userPathStr = "./dataStorage/users/${user.username}"
    try {
        return FileSystem.SYSTEM.exists(userPathStr.toPath())
    } catch(error: Exception) {
        print.colored("error", Ansi.BACKGROUND_RED)
        return false
    }
}