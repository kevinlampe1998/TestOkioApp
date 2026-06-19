package org.example.project.utils.shelveDataStorageUtils

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.encodeToJsonElement
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored
import org.example.project.enums.fileSystem.SaveStatus
import org.example.project.types.shelve.SerializableShelve
import org.example.project.types.shelve.Shelve
import org.example.project.types.shelve.ShelveWithColorAsStr
import org.example.project.types.shelve.getSerializableShelve
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User
import org.example.project.utils.otherFileUtils.pJson
import java.lang.Exception
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun saveShelveToDataStorage(user: User, supermarket: Supermarket, shelveAsStandardShelveInstance: Shelve): SaveStatus {
    val shelve = getSerializableShelve(shelveAsStandardShelveInstance)
    val print = Print(object {})
    try {
        val dirPath = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}/shelves".toPath()
        try {
            FileSystem.SYSTEM.createDirectory(dirPath)
        } catch(error: Exception) {
            print.colored(error.toString(), Ansi.BACKGROUND_RED)
            print.colored("Error: saveShelve createDirException", Ansi.BACKGROUND_RED)
            return SaveStatus.Something_went_wrong
        }
        val jsonStr = pJson().encodeToString<JsonElement>(pJson().encodeToJsonElement<SerializableShelve>(shelve))
        try {
            val shelveDirStr = (dirPath.toString() + "/${shelve.id}")
            FileSystem.SYSTEM.createDirectory(shelveDirStr.toPath())
            FileSystem.SYSTEM.write("$shelveDirStr/details.txt".toPath()) { writeUtf8(jsonStr) }
        } catch(error: Exception) {
            print.colored(error.toString(), Ansi.BACKGROUND_RED)
            print.colored("Error: saveShelve createFileException", Ansi.BACKGROUND_RED)
            return SaveStatus.Something_went_wrong
        }
        return SaveStatus.Successfully
    } catch(error: Exception) {
        print.colored(error.toString(), Ansi.BACKGROUND_RED)
        print.colored("Error: saveShelve mainException", Ansi.BACKGROUND_RED)
        return SaveStatus.Something_went_wrong
    }

}