package org.example.project.utils.otherFileUtils

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Print
import org.example.project.colors.error
import org.example.project.enums.fileSystem.SaveStatus

fun createDirWithPathStr(pathStr: String): SaveStatus {
    val print = Print(object {})
    try {
        FileSystem.SYSTEM.createDirectory(pathStr.toPath())
        return SaveStatus.Successfully
    } catch(error: Exception) {
        print.error()
        return SaveStatus.Something_went_wrong
    }
}