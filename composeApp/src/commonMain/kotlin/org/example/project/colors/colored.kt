package org.example.project.colors

import org.example.project.utils.otherFileUtils.getStackTrace

fun Print.colored(string: String, ansiColor: String = Ansi.BACKGROUND_BLUE) { // with method-/filename and line number
    val stackTrace = getStackTrace()
    var lineNr = -1
    stackTrace.forEach { str ->
        val position = str.split("(").last().dropLast(1)
        val fileName = if (position.split(".").size > 0) position.split(".")[0] else null
        val result = if (position.split(":").size > 1) position.split(":")[1].toIntOrNull() else null
        if (fileName == methodName) {
            lineNr = if (result != null) result else -1
        }
    }
    val fileWithLineNr = if (lineNr == -1) "$methodName:errorLineNr"
                            else "$methodName:$lineNr"
    val outputStr = "${fileWithLineNr.padEnd(50, ' ')} ${string.padStart(50, ' ')}"
    println(ansiColor + outputStr + Ansi.SANE)
}