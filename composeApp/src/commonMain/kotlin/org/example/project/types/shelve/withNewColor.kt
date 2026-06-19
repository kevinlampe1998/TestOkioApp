package org.example.project.types.shelve

import androidx.compose.ui.graphics.Color
import kotlin.uuid.ExperimentalUuidApi


@OptIn(ExperimentalUuidApi::class)
fun Shelve.withNewColor(color: Color): Shelve {
    return Shelve(
        this.id,
        this.polygon,
        color
    )
}