package org.example.project.types.user

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class User @OptIn(ExperimentalUuidApi::class) constructor(

    @Serializable
    val id: Uuid,

    @Serializable
    val username: String,

    @Serializable
    val password: String

)