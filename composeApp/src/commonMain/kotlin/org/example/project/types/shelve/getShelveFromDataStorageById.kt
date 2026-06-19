package org.example.project.types.shelve

import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.colors.stringToColor
import org.example.project.types.returnValueOrNull.ReturnValueOrNull
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User
import org.example.project.utils.listMethods.listMethodEvery
import org.example.project.utils.listMethods.listMethodSome
import org.example.project.utils.otherFileUtils.pJson
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun getShelveFromDataStorageById(user: User, supermarket: Supermarket, shelveId: Uuid): Shelve {
    val print = Print(object {})
    try {
        val mainPathStr = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}"
        var shelveStrList = FileSystem.SYSTEM.list("$mainPathStr/shelves".toPath())
                                .map { it.toString().split("/").last() }
        if (!listMethodSome(shelveStrList, { it == shelveId.toString() })) return getEmptyShelve()
        var shelveFromDataStorage =
            FileSystem.SYSTEM.read("$mainPathStr/shelves/${shelveId.toString()}/details.txt".toPath()) { readUtf8() }
        var shelveWithSerializableType = pJson().decodeFromString<SerializableShelve>(shelveFromDataStorage)
        return shelveWithSerializableType.asStandardShelveType()
    } catch(error: Exception) {
        println(error)
        print.colored("Error - getShelveFromDataStorageById: MainError ")
    }
    return getEmptyShelve()
}