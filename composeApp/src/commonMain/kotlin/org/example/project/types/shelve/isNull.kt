package org.example.project.types.shelve

fun Shelve.isNull(shelve: Shelve): Boolean {
    return shelve == getEmptyShelve()
}