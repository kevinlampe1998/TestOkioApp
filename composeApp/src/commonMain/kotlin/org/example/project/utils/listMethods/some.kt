package org.example.project.utils.listMethods

import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored

fun <T> List<T>.some(callback: (T) -> Boolean): Boolean {
    val print = Print(object {})
    if (this.isEmpty()) {
        print.colored("Empty list error!", Ansi.BACKGROUND_RED)
        throw Error("empty Array")
    }
    var count = 0
    for (item in this) if (callback(item)) count++
    return count > 0
}