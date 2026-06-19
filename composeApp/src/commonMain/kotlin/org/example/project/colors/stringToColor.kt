package org.example.project.colors

import androidx.compose.ui.graphics.Color


fun stringToColor(colorAsString: String): Color {
    val print = Print(object {})
    val rgbaList = colorAsString.split("(")[1].split(",").dropLast(1)
        .map { (it.toFloat() * 255).toInt() }
    val (red, green, blue, alpha) = rgbaList
    val output = Color(red, green, blue, alpha)
    return output
}