package org.example.project.types.shelve

fun List<Shelve>.withReplacedShelve(index: Int, newShelve: Shelve): List<Shelve> {
    return this.toMutableList().apply { set(index, newShelve) }.toList()
}