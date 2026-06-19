package org.example.project.types.point

import androidx.compose.ui.geometry.Offset

fun serializableToNormalOffset(serializableOffset: SerializableOffset): Offset {
    return Offset(serializableOffset.x, serializableOffset.y)
}