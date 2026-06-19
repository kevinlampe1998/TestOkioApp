package org.example.project.types.shelve

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.ProjectColor
import org.example.project.colors.colored
import org.example.project.colors.error
import org.example.project.enums.fileSystem.SaveStatus
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.types.user.User
import org.example.project.types.uuid.getEmptyUuidValue
import org.example.project.utils.existsInstanceInDataStorage.existsShelveInDataStorage
import org.example.project.utils.existsInstanceInDataStorage.existsSupermarketInDataStorage
import org.example.project.utils.existsInstanceInDataStorage.existsUserInDataStorage
import org.example.project.utils.otherFileUtils.createDirWithPathStr
import org.example.project.utils.otherFileUtils.pJson
import java.io.File
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun addShelveToDataStorage(user: User, supermarket: Supermarket, shelve: Shelve): SaveStatus {
    val print = Print(object {})
    try {
        if (shelve.id == getEmptyUuidValue()) {
            print.colored("uuid is null", Ansi.BACKGROUND_RED) }
        val shelveAsDefaultInstance = shelve.withNewColor(ProjectColor.darkBlue)
        if (existsSupermarketInDataStorage(user, supermarket)) {
            val dirPathStr = "./dataStorage/users/${user.username}/supermarkets/${supermarket.nameStreetNr()}/shelves"
            createDirWithPathStr(dirPathStr)
            val mainPathStr = "$dirPathStr/${shelve.id}"
            createDirWithPathStr(mainPathStr)
            val shelveAsSerializableInstance = getSerializableShelve(shelveAsDefaultInstance)
            val shelveAsStr = pJson().encodeToString<SerializableShelve>(shelveAsSerializableInstance)
            FileSystem.SYSTEM.write("$mainPathStr/details.txt".toPath()) { writeUtf8(shelveAsStr) }
            return SaveStatus.Successfully
        } else {
            print.error()
            return SaveStatus.Path_str_is_wrong
        }
    } catch(error: Exception) {
        print.error()
        return SaveStatus.Something_went_wrong
    }

}