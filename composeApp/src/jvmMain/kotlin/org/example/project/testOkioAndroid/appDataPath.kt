package org.example.project.testOkioAndroid

import okio.Path
import okio.Path.Companion.toPath

actual fun appDataPath(): Path =
    System.getProperty("user.home").toPath()