package org.example.project.colors

fun Print.error(message: String = "Error") {
    this.colored(message, Ansi.BACKGROUND_RED)
}