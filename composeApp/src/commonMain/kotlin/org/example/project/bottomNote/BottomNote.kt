package org.example.project.bottomNote

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.ExperimentalDecomposeApi
import kotlinx.coroutines.Job
import org.example.project.colors.ProjectColor
import org.example.project.enums.MainScreen
import org.example.project.koinGlobalState.AppStore
import org.example.project.utils.time.setInterval
import org.koin.compose.koinInject

@OptIn(ExperimentalDecomposeApi::class)
@Composable
fun BottomNote(screenInstance: String) {
    val store = koinInject<AppStore>()
    val state by store.state.collectAsState()

    var fontColor by remember { mutableStateOf<Color>(Color.Transparent) }
    var interval by remember {
        mutableStateOf<Job>(setInterval(100_000_000) { null }) // interval init
    }

    LaunchedEffect(true) {
        store.update {
            it.copy(bottomNote = BottomNotePayload("Test bottom note", BottomNoteMode.Vanish))
        }
    }

    LaunchedEffect(state.bottomNote) {
        if (state.bottomNote.text != "") {
            fontColor = Color.White
            if (state.bottomNote.mode == BottomNoteMode.Vanish) {
                interval = setInterval(4000) { fontColor = Color.Transparent }
            } else if (state.bottomNote.mode == BottomNoteMode.Persistent) {
                interval = setInterval(100_000_000) { null } // interval pause
            } else { null }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (screenInstance == MainScreen.superMarketMap.toString()) 40.dp
            else 40.dp)
            .background(ProjectColor.blue),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = state.bottomNote.text,
            color = fontColor,
        )
    }
}

enum class BottomNoteMode { Vanish, Persistent }

data class BottomNotePayload(val text: String, val mode: BottomNoteMode)