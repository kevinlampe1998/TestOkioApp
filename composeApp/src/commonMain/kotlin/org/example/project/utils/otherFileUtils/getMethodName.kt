package org.example.project.utils.otherFileUtils

fun getMethodName(objectCurlyBraces: Any): String { // get method name
    return objectCurlyBraces.javaClass.enclosingClass.name.toString().split(".").last().dropLast(2)
}