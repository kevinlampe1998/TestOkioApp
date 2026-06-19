package org.example.project.utils.supermarketUtils

import kotlinx.serialization.json.JsonElement
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.enums.SaveSupermarketResults
import org.example.project.types.supermarket.Supermarket
import org.example.project.utils.otherFileUtils.pJson
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun saveSupermarketToDataStorage(userName: String, supermarket: Supermarket): SaveSupermarketResults {
    try {
        val dirsAlreadyIn = FileSystem.SYSTEM.list("./dataStorage/users/$userName/supermarkets".toPath())
            .map { str ->
                val asList = str.toString().split("/")
                return@map asList[asList.size - 1]
            }
        if (dirsAlreadyIn.any { it == "${supermarket.name}-${supermarket.street}" }) {
            return SaveSupermarketResults.Supermarket_already_existing
        }
        val dirPath = "./dataStorage/users/$userName/supermarkets/${supermarket.name}-${supermarket.street}-${supermarket.streetNumber}"
        FileSystem.SYSTEM.createDirectories(dirPath.toPath())
        val jsonStr = pJson().encodeToString<JsonElement>(getJsonFromSupermarket(supermarket))
        FileSystem.SYSTEM.write("$dirPath/details.txt".toPath()) { writeUtf8(jsonStr) }
        return SaveSupermarketResults.Supermarket_successfully_saved
    } catch(error: Exception) {
        println(error)
        println("Error in saveSupermarket")
        return SaveSupermarketResults.Error_in_saveSupermarket
    }
}