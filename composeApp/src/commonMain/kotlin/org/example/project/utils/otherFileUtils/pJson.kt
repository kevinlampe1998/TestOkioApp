package org.example.project.utils.otherFileUtils

import kotlinx.serialization.json.Json

fun pJson(): Json {
    val prettyJson = Json {
        prettyPrint = true
        prettyPrintIndent = " "
    }
    return prettyJson
}