package org.example.project.pages.userRegister

import com.arkivanov.decompose.ComponentContext
import kotlinx.serialization.json.encodeToJsonElement
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.enums.userRelated.RegisterResults
import org.example.project.types.user.User
import org.example.project.utils.otherFileUtils.pJson
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class RegisterComponent(
    componentContext: ComponentContext
): ComponentContext by componentContext {

    @OptIn(ExperimentalUuidApi::class)
    fun register(username: String, password: String): RegisterResults {
        try {
            val usersDir = "./dataStorage/users"
//            val userJson = buildJsonObject { put("id", putJsonObject(Uuid.random())); put("username", username); put("password", password) }
            val userJson = pJson().encodeToJsonElement(User(Uuid.random(), username, password))
            val directoryContents = FileSystem.SYSTEM.list(usersDir.toPath()).map { it.toString().split("/")[2] }
            directoryContents.forEach { println(it) }
            val existsAlready: Boolean = directoryContents.fold(0) { acc, usernameInDb ->
                if (usernameInDb == username) { return@fold acc + 1 }
                return@fold acc
            } > 0
            if (existsAlready) return RegisterResults.Username_exists_already
            FileSystem.SYSTEM.createDirectories(usersDir.toPath())
            FileSystem.SYSTEM.createDirectories("$usersDir/$username".toPath())
            fun createDirs(dirName: String) {
                FileSystem.SYSTEM.createDirectories("$usersDir/$username/$dirName".toPath())
            }
            listOf("details", "shopping-lists", "supermarkets")
                .forEach { str -> createDirs(str) }
            FileSystem.SYSTEM.write("$usersDir/$username/details/details.txt".toPath())
                { writeUtf8(pJson().encodeToString(userJson)) }
            FileSystem.SYSTEM.write("./dataStorage/currentUser/currentUser.txt".toPath())
                { writeUtf8(pJson().encodeToString(userJson)) }
            return RegisterResults.Successfully_registered
        } catch(error: Exception) {
            println(error)
            println("register error")
            return RegisterResults.Something_went_wrong
        }
    }
}