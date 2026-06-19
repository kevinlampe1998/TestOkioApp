package org.example.project.koinGlobalState

import androidx.compose.ui.unit.dp
import org.example.project.bottomNote.BottomNoteMode
import org.example.project.bottomNote.BottomNotePayload
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.point.Point
import org.example.project.types.shelve.Shelve
import org.example.project.types.user.User
import org.example.project.types.supermarket.getEmptySupermarketValue
import org.example.project.types.user.getEmptyUserValue
import kotlin.uuid.ExperimentalUuidApi

data class AppState @OptIn(ExperimentalUuidApi::class) constructor(

    //    -- main --------------------------
    val user: User = getEmptyUserValue(),
    val supermarkets: List<Supermarket> = listOf(),
    val supermarket: Supermarket = getEmptySupermarketValue(),

    //    -- information --------------------------
    val touchPoint: Point = Point(0.dp, 0.dp),
    val bottomNote: BottomNotePayload = BottomNotePayload("", BottomNoteMode.Vanish),

    //    -- SupermarketMap --------------------------
    val shelves: List<Shelve> = listOf(),
    val enableMove: Boolean = false,
    val addingPointsAllowed: Boolean = true
)