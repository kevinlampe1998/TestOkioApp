/*
MIT License

Copyright (c) 2020 Microsoft Corporation

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
*/
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FluentuiSystemIconsLocationTargetSquare: ImageVector
    get() {
        if (_FluentuiSystemIconsLocationTargetSquare != null) return _FluentuiSystemIconsLocationTargetSquare!!
        
        _FluentuiSystemIconsLocationTargetSquare = ImageVector.Builder(
            name = "location-target-square",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color.White)
            ) {
                moveTo(6.25f, 3f)
                curveTo(4.45507f, 3f, 3f, 4.45507f, 3f, 6.25f)
                verticalLineTo(17.75f)
                curveTo(3f, 19.5449f, 4.45507f, 21f, 6.25f, 21f)
                horizontalLineTo(17.75f)
                curveTo(19.5449f, 21f, 21f, 19.5449f, 21f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45507f, 19.5449f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 6.25f)
                curveTo(4.5f, 5.2835f, 5.2835f, 4.5f, 6.25f, 4.5f)
                horizontalLineTo(17.75f)
                curveTo(18.7165f, 4.5f, 19.5f, 5.2835f, 19.5f, 6.25f)
                verticalLineTo(17.75f)
                curveTo(19.5f, 18.7165f, 18.7165f, 19.5f, 17.75f, 19.5f)
                horizontalLineTo(6.25f)
                curveTo(5.2835f, 19.5f, 4.5f, 18.7165f, 4.5f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(9f, 12f)
                curveTo(9f, 10.3431f, 10.3431f, 9f, 12f, 9f)
                curveTo(13.6569f, 9f, 15f, 10.3431f, 15f, 12f)
                curveTo(15f, 13.6569f, 13.6569f, 15f, 12f, 15f)
                curveTo(10.3431f, 15f, 9f, 13.6569f, 9f, 12f)
                close()
                moveTo(7.56222f, 11.25f)
                horizontalLineTo(6.75f)
                curveTo(6.33579f, 11.25f, 6f, 11.5858f, 6f, 12f)
                curveTo(6f, 12.4142f, 6.33579f, 12.75f, 6.75f, 12.75f)
                horizontalLineTo(7.56222f)
                curveTo(7.87836f, 14.6344f, 9.36562f, 16.1216f, 11.25f, 16.4378f)
                verticalLineTo(17.25f)
                curveTo(11.25f, 17.6642f, 11.5858f, 18f, 12f, 18f)
                curveTo(12.4142f, 18f, 12.75f, 17.6642f, 12.75f, 17.25f)
                verticalLineTo(16.4378f)
                curveTo(14.6344f, 16.1216f, 16.1216f, 14.6344f, 16.4378f, 12.75f)
                horizontalLineTo(17.25f)
                curveTo(17.6642f, 12.75f, 18f, 12.4142f, 18f, 12f)
                curveTo(18f, 11.5858f, 17.6642f, 11.25f, 17.25f, 11.25f)
                horizontalLineTo(16.4378f)
                curveTo(16.1216f, 9.36562f, 14.6344f, 7.87836f, 12.75f, 7.56222f)
                verticalLineTo(6.75f)
                curveTo(12.75f, 6.33579f, 12.4142f, 6f, 12f, 6f)
                curveTo(11.5858f, 6f, 11.25f, 6.33579f, 11.25f, 6.75f)
                verticalLineTo(7.56222f)
                curveTo(9.36562f, 7.87836f, 7.87836f, 9.36562f, 7.56222f, 11.25f)
                close()
                moveTo(13.5f, 12f)
                curveTo(13.5f, 12.8284f, 12.8284f, 13.5f, 12f, 13.5f)
                curveTo(11.1716f, 13.5f, 10.5f, 12.8284f, 10.5f, 12f)
                curveTo(10.5f, 11.1716f, 11.1716f, 10.5f, 12f, 10.5f)
                curveTo(12.8284f, 10.5f, 13.5f, 11.1716f, 13.5f, 12f)
                close()
            }
        }.build()
        
        return _FluentuiSystemIconsLocationTargetSquare!!
    }

private var _FluentuiSystemIconsLocationTargetSquare: ImageVector? = null