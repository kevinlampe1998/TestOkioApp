package org.example.project.types.uuid

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun getEmptyUuidValue(): Uuid {
    return Uuid.parse("550e8400e29b41d4a716-44665540000".toList().joinToString("") { "0" })
}