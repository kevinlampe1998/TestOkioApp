package org.example.project.colors

import androidx.compose.ui.graphics.Color

fun Print.multilnColored(vararg strings: String, color: String = Ansi.BACKGROUND_BLUE) {
    println()
    strings.forEach { string ->this.colored(string, color) }
    println()
}