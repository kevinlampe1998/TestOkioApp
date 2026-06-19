package org.example.project.pages.home

import com.arkivanov.decompose.ComponentContext
import org.example.project.enums.userRelated.UserStatus
import org.example.project.koinGlobalState.AppState

class HomeComponent(
    componentContext: ComponentContext
): ComponentContext by componentContext {

    fun getUserStatus(globalState: AppState): UserStatus {
        return if (globalState.user.username == "" || globalState.user.password == "") {
            UserStatus.Not_logged_in
        } else return UserStatus.Logged_in
    }

}