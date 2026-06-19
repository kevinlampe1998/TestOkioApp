package org.example.project.types.point

import androidx.compose.ui.geometry.Offset

fun normalToSerializableOffset(offset: Offset): SerializableOffset {
    return SerializableOffset(offset.x, offset.y)
}