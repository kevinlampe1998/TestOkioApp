package org.example.project.unusedFunctions

import org.example.project.koinGlobalState.AppStore
import org.example.project.types.shelve.Shelve

fun setNewShelveList(newShelves: List<Shelve>, globalStore: AppStore) {
    globalStore.update { it.copy(shelves = newShelves) }
}
