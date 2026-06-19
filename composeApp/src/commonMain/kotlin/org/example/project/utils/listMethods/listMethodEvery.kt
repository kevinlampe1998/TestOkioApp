package org.example.project.utils.listMethods

import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored

fun <T>listMethodEvery(list: List<T>, callback: (T) -> Boolean): Boolean {
    val print = Print(object {})
    if (list.isEmpty()) {
        print.colored("Empty list error!", Ansi.BACKGROUND_RED)
        throw Error("empty Array")
    }
    for (item in list) {
        if (!callback(item)) return false
    }
    return true
}
