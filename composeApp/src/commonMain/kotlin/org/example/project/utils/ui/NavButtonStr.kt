package org.example.project.utils.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.example.project.colors.ProjectColor
import org.example.project.utils.time.setTimeout

@Composable fun NavButtonStr(text: String, clickFunc: () -> Unit, fontColor: Color = Color.Black) {
    var buttonColor by remember { mutableStateOf(ProjectColor.blue) }
    Box(
        modifier = Modifier
            .width(80.dp)
            .fillMaxHeight()
            .background(buttonColor)
            .combinedClickable(
                onClick = {
                    buttonColor = ProjectColor.lightblue
                    setTimeout(200) { buttonColor = ProjectColor.blue }
                    clickFunc()
                }
            )
        ,
        contentAlignment = Alignment.Center
    ) { Text(text, color = fontColor, textAlign = TextAlign.Center) }
}
