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

val FluentuiSystemIconsSquareHintApps: ImageVector
    get() {
        if (_FluentuiSystemIconsSquareHintApps != null) return _FluentuiSystemIconsSquareHintApps!!
        
        _FluentuiSystemIconsSquareHintApps = ImageVector.Builder(
            name = "square-hint-apps",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color.White)
            ) {
                moveTo(7f, 3.75f)
                curveTo(7f, 3.33579f, 6.66421f, 3f, 6.25f, 3f)
                curveTo(4.45507f, 3f, 3f, 4.45507f, 3f, 6.25f)
                curveTo(3f, 6.66421f, 3.33579f, 7f, 3.75f, 7f)
                curveTo(4.16421f, 7f, 4.5f, 6.66421f, 4.5f, 6.25f)
                curveTo(4.5f, 5.2835f, 5.2835f, 4.5f, 6.25f, 4.5f)
                curveTo(6.66421f, 4.5f, 7f, 4.16421f, 7f, 3.75f)
                close()
                moveTo(9f, 3.75f)
                curveTo(9f, 3.33579f, 9.33579f, 3f, 9.75f, 3f)
                horizontalLineTo(14.25f)
                curveTo(14.6642f, 3f, 15f, 3.33579f, 15f, 3.75f)
                curveTo(15f, 4.16421f, 14.6642f, 4.5f, 14.25f, 4.5f)
                horizontalLineTo(9.75f)
                curveTo(9.33579f, 4.5f, 9f, 4.16421f, 9f, 3.75f)
                close()
                moveTo(17.75f, 4.5f)
                curveTo(17.3358f, 4.5f, 17f, 4.16421f, 17f, 3.75f)
                curveTo(17f, 3.33579f, 17.3358f, 3f, 17.75f, 3f)
                curveTo(19.5449f, 3f, 21f, 4.45507f, 21f, 6.25f)
                verticalLineTo(7.25f)
                curveTo(21f, 7.66421f, 20.6642f, 8f, 20.25f, 8f)
                curveTo(19.8358f, 8f, 19.5f, 7.66421f, 19.5f, 7.25f)
                verticalLineTo(6.25f)
                curveTo(19.5f, 5.2835f, 18.7165f, 4.5f, 17.75f, 4.5f)
                close()
                moveTo(3.75f, 17f)
                curveTo(3.33579f, 17f, 3f, 17.3358f, 3f, 17.75f)
                curveTo(3f, 19.5449f, 4.45507f, 21f, 6.25f, 21f)
                horizontalLineTo(7.25f)
                curveTo(7.66421f, 21f, 8f, 20.6642f, 8f, 20.25f)
                curveTo(8f, 19.8358f, 7.66421f, 19.5f, 7.25f, 19.5f)
                horizontalLineTo(6.25f)
                curveTo(5.2835f, 19.5f, 4.5f, 18.7165f, 4.5f, 17.75f)
                curveTo(4.5f, 17.3358f, 4.16421f, 17f, 3.75f, 17f)
                close()
                moveTo(3.75f, 15f)
                curveTo(3.33579f, 15f, 3f, 14.6642f, 3f, 14.25f)
                verticalLineTo(9.75f)
                curveTo(3f, 9.33579f, 3.33579f, 9f, 3.75f, 9f)
                curveTo(4.16421f, 9f, 4.5f, 9.33579f, 4.5f, 9.75f)
                verticalLineTo(14.25f)
                curveTo(4.5f, 14.6642f, 4.16421f, 15f, 3.75f, 15f)
                close()
                moveTo(12.25f, 15.499f)
                horizontalLineTo(15.5f)
                verticalLineTo(12.249f)
                curveTo(15.5f, 11.0064f, 16.5074f, 9.99902f, 17.75f, 9.99902f)
                horizontalLineTo(20.75f)
                curveTo(21.9926f, 9.99902f, 23f, 11.0064f, 23f, 12.249f)
                verticalLineTo(19.749f)
                curveTo(23f, 21.5439f, 21.5449f, 22.999f, 19.75f, 22.999f)
                horizontalLineTo(12.25f)
                curveTo(11.0074f, 22.999f, 10f, 21.9917f, 10f, 20.749f)
                verticalLineTo(17.749f)
                curveTo(10f, 16.5064f, 11.0074f, 15.499f, 12.25f, 15.499f)
                close()
                moveTo(17f, 12.249f)
                verticalLineTo(15.499f)
                horizontalLineTo(21.5f)
                verticalLineTo(12.249f)
                curveTo(21.5f, 11.8348f, 21.1642f, 11.499f, 20.75f, 11.499f)
                horizontalLineTo(17.75f)
                curveTo(17.3358f, 11.499f, 17f, 11.8348f, 17f, 12.249f)
                close()
                moveTo(15.5f, 21.499f)
                verticalLineTo(16.999f)
                horizontalLineTo(12.25f)
                curveTo(11.8358f, 16.999f, 11.5f, 17.3348f, 11.5f, 17.749f)
                verticalLineTo(20.749f)
                curveTo(11.5f, 21.1632f, 11.8358f, 21.499f, 12.25f, 21.499f)
                horizontalLineTo(15.5f)
                close()
                moveTo(17f, 16.999f)
                verticalLineTo(21.499f)
                horizontalLineTo(19.75f)
                curveTo(20.7165f, 21.499f, 21.5f, 20.7155f, 21.5f, 19.749f)
                verticalLineTo(16.999f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        
        return _FluentuiSystemIconsSquareHintApps!!
    }

private var _FluentuiSystemIconsSquareHintApps: ImageVector? = null