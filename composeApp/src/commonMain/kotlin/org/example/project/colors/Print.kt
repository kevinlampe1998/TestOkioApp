package org.example.project.colors

import org.example.project.utils.otherFileUtils.getMethodName

class Print( // print colored class
    val objectCurlyBraces: Any, // object {} is needed to be written inside function which is using this class
//    var methodName: String = ""
) {
    var methodName = getMethodName(objectCurlyBraces)
}