package org.example.project.types.shelve

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.colors.error
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User
import org.example.project.utils.otherFileUtils.pJson

fun getAllShelvesFromDataStorage(user: User, supermarket: Supermarket): List<Shelve> {
    val print = Print(object {})
    val allShelvesFromDataStorage: MutableList<Shelve> = mutableListOf()
    val mainPathStr = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}/shelves"
    val existsShelvesDir = FileSystem.SYSTEM.exists(mainPathStr.toPath())
    if (!existsShelvesDir) {
        print.error("Shelves not found or not created until yet!")
        return listOf()
    }
    val pathList = FileSystem.SYSTEM.list(mainPathStr.toPath())
        .map { it.toString() }
    for (index in 0..pathList.size - 1) {
        val singlePath = "${pathList[index]}/details.txt".toPath()
        try {
            val singleShelveStr = FileSystem.SYSTEM.read(singlePath) { readUtf8() }
            val singleShelve = pJson().decodeFromString<SerializableShelve>(singleShelveStr)
            allShelvesFromDataStorage.add(singleShelve.asStandardShelveType())
        } catch(error: Exception) {
            print.colored(error.toString(), Ansi.BACKGROUND_RED)
            print.colored("Error: getAllShelves", Ansi.BACKGROUND_RED)
        }
    }
    return allShelvesFromDataStorage
}