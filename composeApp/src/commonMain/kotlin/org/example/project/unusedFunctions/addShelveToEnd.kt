package org.example.project.unusedFunctions

import org.example.project.koinGlobalState.AppState
import org.example.project.koinGlobalState.AppStore
import org.example.project.types.shelve.Shelve

fun addShelveToEnd(shelve: Shelve, globalStore: AppStore, globalState: AppState) {
    globalStore.update { it.copy(
        shelves = globalState.shelves.toMutableList().apply { add(shelve) }
    ) }
}