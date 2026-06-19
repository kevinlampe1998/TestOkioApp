package org.example.project.utils.supermarketUtils

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.types.returnValueOrNull.ReturnValueOrNull
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import org.example.project.types.supermarket.getEmptySupermarketValue
import org.example.project.utils.otherFileUtils.pJson

fun getSupermarketFromDataStorage(username: String, supermarketName: String, supermarketStreet: String, supermarketStreetNumber: String): ReturnValueOrNull<Supermarket> {
    try {
        val smDirName = "$supermarketName-$supermarketStreet-$supermarketStreetNumber"
        val path = "./dataStorage/users/$username/supermarkets/${smDirName}/details.txt".toPath()
        val smString = FileSystem.SYSTEM.read(path) { readUtf8() }
        val smWithDpsAsStr = pJson().decodeFromString<SupermarketWithDpsAsString>(smString)
        val sm = getSupermarketFromSupermarketWithDpsAsString(smWithDpsAsStr)
        return ReturnValueOrNull(sm, false)
    } catch(error: Exception) {
        println(error)
        println("Error: getSupermarketFromDataStorage")
        return ReturnValueOrNull(getEmptySupermarketValue(), true)
    }
}