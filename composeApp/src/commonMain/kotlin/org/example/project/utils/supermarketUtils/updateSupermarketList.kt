package org.example.project.utils.supermarketUtils

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import org.example.project.utils.otherFileUtils.pJson

fun updateSupermarketList(username: String): List<Supermarket> {
    val path = "./dataStorage/users/$username/supermarkets".toPath()
    val supermarketPaths = FileSystem.SYSTEM.list(path)
    val supermarketsWithDpsAsString = supermarketPaths.map { path ->
        val asStr = FileSystem.SYSTEM.read("${path}/details.txt".toPath()) { readUtf8() }
        val asSupermarketWithDpAsString = pJson().decodeFromString<SupermarketWithDpsAsString>(asStr)
        return@map asSupermarketWithDpAsString
    }
    val supermarkets = supermarketsWithDpsAsString.map { getSupermarketFromSupermarketWithDpsAsString(it) }
    return supermarkets
}