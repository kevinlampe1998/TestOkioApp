package org.example.project.utils.otherFileUtils

import java.io.PrintWriter
import java.io.StringWriter

fun getStackTrace(): List<String> { // only top 5 lines because they only needed till now
    val stringWriter = StringWriter()
    Throwable().printStackTrace(PrintWriter(stringWriter))
    val stackTrace = stringWriter.toString().split("\n").slice(IntRange(0, 5))
    return stackTrace
}
