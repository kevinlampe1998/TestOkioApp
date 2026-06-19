package org.example.project.utils.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.onClick
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import org.example.project.colors.ProjectColor
import org.example.project.utils.time.setTimeout

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BlueFullSizeWidthButtonWithImageVector(imageVector: ImageVector, func: () -> Unit) {

    var blueButtonOnClickColor by rememberSaveable { mutableStateOf(ProjectColor.blue) }

    Box(Modifier.padding(1.dp)) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .background(blueButtonOnClickColor, RoundedCornerShape(20.dp))
                .fillMaxWidth()
                .height(30.dp)
                .combinedClickable(
                    onClick = {
                        blueButtonOnClickColor = ProjectColor.lightblue
                        setTimeout(500, { blueButtonOnClickColor = ProjectColor.lightblue })
                        setTimeout(100, { func() })
                    }
                )
        ) {
            Image(
                imageVector,
                contentDescription = imageVector.name,
            )
        }
    }
}