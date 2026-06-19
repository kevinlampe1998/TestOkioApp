package org.example.project.testOkioAndroid

import okio.FileSystem

actual fun platformFileSystem(): FileSystem = FileSystem.SYSTEM

