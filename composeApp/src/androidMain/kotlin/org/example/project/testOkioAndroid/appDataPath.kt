package org.example.project.testOkioAndroid

import android.content.Context
import okio.Path
import okio.Path.Companion.toPath

lateinit var appContext: Context

actual fun appDataPath(): Path =
    appContext.filesDir.absolutePath.toPath()