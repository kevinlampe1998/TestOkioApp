package com.composables

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CircleA: ImageVector
    get() {
        if (_CircleA != null) return _CircleA!!
        
        _CircleA = ImageVector.Builder(
            name = "CircleA",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color(0xFFFFFFFF))
            ) {
                moveToRelative(12f, 0f)
                curveTo(5.383f, 0f, 0f, 5.383f, 0f, 12f)
                reflectiveCurveToRelative(5.383f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.383f, 12f, -12f)
                reflectiveCurveTo(18.617f, 0f, 12f, 0f)
                close()
                moveToRelative(3.789f, 17.25f)
                lineToRelative(-0.945f, -3f)
                horizontalLineToRelative(-5.691f)
                lineToRelative(-0.943f, 3f)
                horizontalLineToRelative(-2.126f)
                lineToRelative(3.374f, -10.049f)
                curveToRelative(0.621f, -1.411f, 1.465f, -1.701f, 2.542f, -1.701f)
                curveToRelative(1.077f, 0f, 1.922f, 0.29f, 2.526f, 1.658f)
                lineToRelative(3.39f, 10.092f)
                horizontalLineToRelative(-2.127f)
                close()
                moveToRelative(-6.007f, -5f)
                lineToRelative(1.295f, -4.119f)
                curveToRelative(0.194f, -0.408f, 0.542f, -0.625f, 0.917f, -0.631f)
                curveToRelative(0.388f, 0.005f, 0.736f, 0.223f, 0.9f, 0.555f)
                lineToRelative(1.321f, 4.195f)
                horizontalLineToRelative(-4.433f)
                close()
            }
        }.build()
        
        return _CircleA!!
    }

private var _CircleA: ImageVector? = null

