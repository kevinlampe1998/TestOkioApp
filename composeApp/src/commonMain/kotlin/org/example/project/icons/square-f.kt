package com.composables

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val SquareF: ImageVector
    get() {
        if (_SquareF != null) return _SquareF!!
        
        _SquareF = ImageVector.Builder(
            name = "SquareF",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 15f,
            viewportHeight = 15f
        ).apply {
            path(
                fill = SolidColor(Color(0xFFFF0000))
            ) {
                moveToRelative(21f, 0f)
                horizontalLineTo(3f)
                curveTo(1.346f, 0f, 0f, 1.346f, 0f, 3f)
                verticalLineToRelative(21f)
                horizontalLineToRelative(24f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.654f, -1.346f, -3f, -3f, -3f)
                close()
                moveToRelative(-3f, 7f)
                horizontalLineToRelative(-10f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.103f, 0.897f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        
        return _SquareF!!
    }

private var _SquareF: ImageVector? = null

