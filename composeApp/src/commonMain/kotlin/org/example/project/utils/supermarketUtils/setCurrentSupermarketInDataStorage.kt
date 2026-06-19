package org.example.project.utils.supermarketUtils

import kotlinx.serialization.json.Json
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.enums.fileSystem.SaveStatus
import org.example.project.types.user.User
import org.example.project.types.supermarket.CurrentSupermarketDirectory
import org.example.project.types.supermarket.Supermarket

fun setCurrentSupermarketInDataStorage(user: User, currentSupermarket: Supermarket): SaveStatus {
    try {
        val dirPathStr = "./dataStorage/users/${user.username}/current-supermarket"
        val txtPath = "$dirPathStr/details.txt".toPath()
        val dirName = "${currentSupermarket.name}-${currentSupermarket.street}-${currentSupermarket.streetNumber}"
        val asString = Json.encodeToString<CurrentSupermarketDirectory>(CurrentSupermarketDirectory(dirName))
        FileSystem.SYSTEM.createDirectory(dirPathStr.toPath())
        FileSystem.SYSTEM.write(txtPath) { writeUtf8(asString) }
        return SaveStatus.Successfully
    } catch(error: Exception) {
        println(error)
        println("Error: setCurrentSupermarketInDataStorage")
        return SaveStatus.Something_went_wrong
    }
}