package org.example.project.utils.existsInstanceInDataStorage

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.types.shelve.Shelve
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun existsShelveInDataStorage(user: User, supermarket: Supermarket, shelve: Shelve): Boolean {
    val print = Print(object {})
    try {
        if (existsUserInDataStorage(user) && existsSupermarketInDataStorage(user, supermarket)) {
            val shelvePathStr = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}/shelves/${shelve.id}"
            return FileSystem.SYSTEM.exists(shelvePathStr.toPath())
        } else return false
    } catch(error: Exception) {
        print.colored("Error", Ansi.BACKGROUND_RED)
        return false
    }
}