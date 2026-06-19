package org.example.project.pages.supermarketList

import LucidePlus
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.onClick
//import androidx.compose.foundation.onClick
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.ExperimentalDecomposeApi
import org.example.project.bottomNote.BottomNoteMode
import org.example.project.bottomNote.BottomNotePayload
import org.example.project.koinGlobalState.AppStore
import org.example.project.navigation.RootComponent
import org.example.project.enums.SaveSupermarketResults
import org.example.project.enums.ShoppingListScreen
import org.example.project.pages.supermarketList.subpages.SingleSupermarketDetails
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.point.Point
import org.example.project.types.polygon.Polygon
import org.example.project.utils.ui.BlueFullSizeWidthButtonWithImageVector
import org.example.project.utils.supermarketUtils.saveSupermarketToDataStorage
import org.example.project.utils.supermarketUtils.updateSupermarketList
import org.example.project.utils.ui.BlueFullSizeWidthButtonWithText
import org.koin.compose.koinInject
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Suppress("RememberReturnType")
@OptIn(ExperimentalDecomposeApi::class, ExperimentalFoundationApi::class, ExperimentalUuidApi::class)
@Composable
fun ShoppingList(component: SupermarketListComponent, rootComponent: RootComponent) {

    val globalStore = koinInject<AppStore>()
    val globalState by globalStore.state.collectAsState()

    var displayAddSupermarketForm by remember { mutableStateOf<Boolean>(false) }

    val name = rememberTextFieldState("")
    val street = rememberTextFieldState("")
    val streetNumber = rememberTextFieldState("")
    val city = rememberTextFieldState("")
    val postalCode = rememberTextFieldState("")
    val note = rememberTextFieldState("")

    var saveSupermarketResult by remember { mutableStateOf<SaveSupermarketResults>(SaveSupermarketResults.Initial) }

    var blueButtonOnClickColor by rememberSaveable { mutableStateOf(Color(0xFF007ca3)) }

    var screen by remember { mutableStateOf<ShoppingListScreen>(ShoppingListScreen.default) }

    LaunchedEffect(true) {
        globalStore.update { it.copy(supermarkets = updateSupermarketList(globalState.user.username)) }
    }

    LaunchedEffect(saveSupermarketResult) {
        if (saveSupermarketResult == SaveSupermarketResults.Supermarket_successfully_saved) {
            globalStore.update { it.copy(
                supermarkets = updateSupermarketList(globalState.user.username)
            ) }
            globalStore.update {
                it.copy(
                    bottomNote = BottomNotePayload(
                        SaveSupermarketResults.Supermarket_successfully_saved.toString(),
                        BottomNoteMode.Vanish
                    )
                )
            }
            displayAddSupermarketForm = false
            saveSupermarketResult = SaveSupermarketResults.Initial
        }
    }

    fun addSupermarketToList() {
        try {
            val supermarketAttributeList = listOf( name, street, streetNumber, city, postalCode )
            if (
                !supermarketAttributeList.map { it.text.toString() }.any { it.isEmpty() }
            ) {
                val newSupermarket = Supermarket(
                    Uuid.random(),
                    name.text.toString(),
                    Polygon(Uuid.random(), listOf<Point>()),
                    street.text.toString(),
                    streetNumber.text.toString(),
                    city.text.toString(),
                    postalCode.text.toString(),
                    note.text.toString()
                )
                saveSupermarketResult = saveSupermarketToDataStorage(
                    globalState.user.username,
                    newSupermarket
                )
                supermarketAttributeList.forEach { it.clearText() }
                note.clearText()
            }
        } catch(error: Exception) {
            println(error)
            println("Error in add-button of ShoppingListScreen")
        }
    }

    if (screen == ShoppingListScreen.default) {
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (displayAddSupermarketForm) {
                Column(
                    Modifier
                ) {
                    listOf("Name", "Street", "Street number", "City", "Postal code", "Note",).forEach { text ->
                        Box(Modifier.padding(1.dp)) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .border(
                                        color = Color(0xFF007ca3),
                                        width = 2.dp,
                                        shape = RoundedCornerShape(50.dp),
                                    )
                                    .fillMaxWidth()
                                    .height(50.dp)
                            ) {
                                TextField(
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = Color.Transparent,
                                        unfocusedContainerColor = Color.Transparent,
                                        disabledContainerColor = Color.Transparent,
                                        errorContainerColor = Color.Transparent,
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent,
                                        disabledIndicatorColor = Color.Transparent
                                    ),
                                    state = when(text) {
                                        "Name" -> name
                                        "Street" -> street
                                        "Street number" -> streetNumber
                                        "City" -> city
                                        "Postal code" -> postalCode
                                        "Note" -> note
                                        else -> throw Error("Error in when statement in add-supermarket-form")
                                    },
                                    label = { Text(text, modifier = Modifier.background(Color.Transparent)) },
                                )
                            }
                        }
                    }
                    BlueFullSizeWidthButtonWithText("Add", { addSupermarketToList() })
                    BlueFullSizeWidthButtonWithText("Back") { displayAddSupermarketForm = false }
                }
            } else {
                BlueFullSizeWidthButtonWithImageVector(LucidePlus, { displayAddSupermarketForm = true })
            }
            globalState.supermarkets.forEach { supermarket ->
                Column(
                    Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .padding(2.dp)
                        .border(1.dp, Color(0xFF007ca3))
                        .combinedClickable(
                            onClick = {
                                globalStore.update { it.copy(supermarket = supermarket) }
                                screen = ShoppingListScreen.single_supermarket
                            }
                        )

                ) {
                    Text(supermarket.name, fontWeight = FontWeight.Bold, modifier = Modifier.padding(2.dp))
                    Text(supermarket.street + " " + supermarket.streetNumber, modifier = Modifier.padding(2.dp))
                }
            }
        }
    } else if (screen == ShoppingListScreen.single_supermarket) {
        SingleSupermarketDetails(globalState.supermarket, { screen = ShoppingListScreen.default })
    } else Text("Something went wrong!")


}

