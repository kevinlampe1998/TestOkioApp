package org.example.project.utils.supermarketUtils

import kotlinx.serialization.json.Json
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.types.returnValueOrNull.ReturnValueOrNull
import org.example.project.types.user.User
import org.example.project.types.supermarket.CurrentSupermarketDirectory
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import org.example.project.types.supermarket.getEmptySupermarketValue

fun getCurrentSupermarketFromDataStorage(user: User): ReturnValueOrNull<Supermarket> {
    try {
        val dirPath = "./dataStorage/users/${user.username}".toPath()
        val existsDir = FileSystem.SYSTEM.exists(dirPath)
        if (!existsDir) {
            println("dir does not exits")
            return ReturnValueOrNull(getEmptySupermarketValue(), true)
        }
        val filePath = "$dirPath//current-supermarket/details.txt".toPath()
        val existsFile = FileSystem.SYSTEM.exists(filePath)
        if (!existsFile) {
            println("file does not exits")
            return ReturnValueOrNull(getEmptySupermarketValue(), true)
        }
        val supermarketDirName =
            Json.decodeFromString<CurrentSupermarketDirectory>(
                FileSystem.SYSTEM.read(filePath) { readUtf8() }
            ).name
        val supermarketWithDpAsString = Json.decodeFromString<SupermarketWithDpsAsString>(
            FileSystem.SYSTEM.read("$dirPath/supermarkets//$supermarketDirName/details.txt".toPath()) { readUtf8() }
        )
        val supermarket = getSupermarketFromSupermarketWithDpsAsString(
            supermarketWithDpAsString
        )
        return ReturnValueOrNull(supermarket, false)
    } catch(error: Exception) {
        println(error)
        println("Error: getCurrentSupermarketFromDataStorage")
        return ReturnValueOrNull(getEmptySupermarketValue(), true)
    }
}