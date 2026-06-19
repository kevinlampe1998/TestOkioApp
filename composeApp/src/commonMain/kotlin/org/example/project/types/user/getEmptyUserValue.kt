package org.example.project.types.user

import org.example.project.types.uuid.getEmptyUuidValue
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun getEmptyUserValue(): User {
    return User(getEmptyUuidValue(), "", "" )
}