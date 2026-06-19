package com.composables

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CircleZ: ImageVector
    get() {
        if (_CircleZ != null) return _CircleZ!!
        
        _CircleZ = ImageVector.Builder(
            name = "CircleZ",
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
                moveToRelative(-2.979f, 15.787f)
                curveToRelative(0.048f, 0.142f, 0.141f, 0.213f, 0.277f, 0.213f)
                horizontalLineToRelative(6.702f)
                curveToRelative(0.553f, 0f, 1f, 0.447f, 1f, 1f)
                reflectiveCurveToRelative(-0.447f, 1f, -1f, 1f)
                horizontalLineToRelative(-6.702f)
                curveToRelative(-1f, 0f, -1.854f, -0.62f, -2.174f, -1.58f)
                curveToRelative(-0.326f, -0.976f, -0.009f, -2.002f, 0.807f, -2.615f)
                lineToRelative(6.938f, -5.209f)
                curveToRelative(0.166f, -0.124f, 0.141f, -0.293f, 0.111f, -0.383f)
                curveToRelative(-0.048f, -0.142f, -0.141f, -0.213f, -0.277f, -0.213f)
                horizontalLineToRelative(-6.702f)
                curveToRelative(-0.553f, 0f, -1f, -0.447f, -1f, -1f)
                reflectiveCurveToRelative(0.447f, -1f, 1f, -1f)
                horizontalLineToRelative(6.702f)
                curveToRelative(1f, 0f, 1.854f, 0.62f, 2.174f, 1.58f)
                curveToRelative(0.326f, 0.976f, 0.009f, 2.002f, -0.807f, 2.615f)
                lineToRelative(-6.938f, 5.209f)
                curveToRelative(-0.166f, 0.124f, -0.141f, 0.293f, -0.111f, 0.383f)
                close()
            }
        }.build()
        
        return _CircleZ!!
    }

private var _CircleZ: ImageVector? = null

