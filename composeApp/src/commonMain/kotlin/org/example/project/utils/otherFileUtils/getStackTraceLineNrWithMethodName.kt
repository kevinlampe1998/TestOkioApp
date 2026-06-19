package org.example.project.utils.otherFileUtils

fun getStackTraceLineNrWithMethodName(methodName: String): String {
    val stackTrace = getStackTrace()
    var lineNr = -1
    var output = "-1"
    stackTrace.forEach { str ->
        val position = str.split("(").last().dropLast(1)
        val fileName = position.split(".")[0]
        val result = position.split(":")[1].toIntOrNull()
        if (fileName == methodName) {
            lineNr = if (result != null) result else -1
        }
    }
    if (lineNr != -1) output = lineNr.toString()
    return output
}