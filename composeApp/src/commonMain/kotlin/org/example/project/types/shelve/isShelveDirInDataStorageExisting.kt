package org.example.project.types.shelve

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.enums.fileSystem.DirStatus
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User

fun isShelveDirInDataStorageExisting(user: User, supermarket: Supermarket): DirStatus {
    val print = Print(object {})
    try {
        val pathStr = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}/shelves"
        return if (FileSystem.SYSTEM.exists(pathStr.toPath())) DirStatus.Exists else DirStatus.Not_found
    } catch(error: Exception) {
        print.colored("\n$error.toString()", Ansi.BACKGROUND_RED)
        print.colored("isShelveDirInDataStorageAlreadyExisting", Ansi.BACKGROUND_RED)
        println()
        return DirStatus.Something_went_wrong
    }
}

