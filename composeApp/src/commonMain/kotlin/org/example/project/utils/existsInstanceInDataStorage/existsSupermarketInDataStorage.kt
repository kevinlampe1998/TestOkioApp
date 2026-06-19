package org.example.project.utils.existsInstanceInDataStorage

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.colors.error
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User

fun existsSupermarketInDataStorage(user: User, supermarket: Supermarket): Boolean {
    val print = Print(object {})
    try {
        if (existsUserInDataStorage(user)) {
            val supermarketPathStr = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}"
            print.error("supermarketPathStr $supermarketPathStr")
            return FileSystem.SYSTEM.exists(supermarketPathStr.toPath())
        } else {
            print.error()
            return false
        }
    } catch(error: Exception) {
        print.colored("Error", Ansi.BACKGROUND_RED)
        return false
    }
}