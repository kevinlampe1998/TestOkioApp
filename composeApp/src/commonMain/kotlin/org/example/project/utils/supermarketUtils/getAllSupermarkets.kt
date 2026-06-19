package org.example.project.utils.supermarketUtils

import kotlinx.serialization.json.decodeFromJsonElement
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.returnValueOrNull.ReturnValueOrNull
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import org.example.project.utils.otherFileUtils.pJson


fun getAllSupermarkets(username: String): ReturnValueOrNull<List<Supermarket>> {

    val pathStr = "./dataStorage/users/$username/supermarkets"
    val supermarketsWithDpsAsString = FileSystem.SYSTEM.list(pathStr.toPath()).map { pathStr ->
        val smJson = pJson().parseToJsonElement(FileSystem.SYSTEM.read("${pathStr}/details.txt".toPath()) { readUtf8() })
        val sm = pJson().decodeFromJsonElement<SupermarketWithDpsAsString>(smJson)
        return@map sm
    }
    val supermarkets = supermarketsWithDpsAsString.map { getSupermarketFromSupermarketWithDpsAsString(it) }
    return ReturnValueOrNull<List<Supermarket>>(supermarkets, true)
}