package org.example.project.utils.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.colors.ProjectColor
import org.example.project.utils.time.setTimeout

@Composable fun NavButtonImgVec(imageVector: ImageVector, text: String, clickFunc: () -> Unit, width: Dp = 70.dp) {
    var buttonColor by remember { mutableStateOf(ProjectColor.blue) }
    Column(
        modifier = Modifier
            .width(width)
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
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(imageVector, contentDescription = imageVector.toString())
        Text(
            text = text,
            color = Color.White,
            fontSize = 10.sp
        )
    }
}
