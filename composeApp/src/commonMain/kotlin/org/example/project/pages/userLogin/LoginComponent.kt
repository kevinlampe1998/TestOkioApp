package org.example.project.pages.userLogin

import com.arkivanov.decompose.ComponentContext
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.enums.userRelated.LoginResults
import org.example.project.types.user.User
import org.example.project.utils.otherFileUtils.pJson

class LoginComponent(
    componentContext: ComponentContext
): ComponentContext by componentContext {

    fun login(username: String, password: String): LoginResults {
        try {
            val exists = FileSystem.SYSTEM.exists("./dataStorage/users/$username".toPath())
            if (!exists) return LoginResults.User_not_found
            val path = "./dataStorage/users/$username/details/details.txt".toPath()
            val textContent = FileSystem.SYSTEM.read(path) { readUtf8() }
            val user = pJson().decodeFromString<User>(textContent)
            if (password != user.password) { return LoginResults.Password_is_wrong }
            val userJson = pJson().decodeFromString<User>(textContent)
            FileSystem.SYSTEM.write("./dataStorage/currentUser/currentUser.txt".toPath())
            { writeUtf8(pJson().encodeToString(userJson)) }
            return LoginResults.Successfully_logged_in
        } catch(error: Exception) {
            println(error)
            println("login error")
            return LoginResults.Something_went_wrong
        }
    }

}