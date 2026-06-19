package org.example.project.types.uuid

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Uuid.isPresent(): Boolean {
    return this != getEmptyUuidValue()
}