package org.example.project.types.user

import kotlinx.serialization.json.decodeFromJsonElement
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.types.returnValueOrNull.ReturnValueOrNull
import org.example.project.utils.otherFileUtils.pJson
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun checkCurrentUserInDataStorage(): ReturnValueOrNull<User> {
    try {
        val textContent = FileSystem.SYSTEM.read("./dataStorage/currentUser/currentUser.txt".toPath()) { readUtf8() }
        if (textContent == "") return ReturnValueOrNull(User(Uuid.random(), "", ""), true)
        try {
            val userAsJson = pJson().parseToJsonElement(textContent)
            val userAsUserInstance = pJson().decodeFromJsonElement<User>(userAsJson)
            return ReturnValueOrNull(userAsUserInstance, false)
        } catch(error: Exception) {
            println(error)
            println("Error in checkCurrentUser by trying creating User instance")
        }
    } catch(error: Exception) {
        println(error)
        println("Error has occurred in checkCurrentUser")
    }
    return ReturnValueOrNull(User(Uuid.random(), "", ""), true)
}