package org.example.project.utils.otherFileUtils

private fun getCurrentMethodName(): String {
    return object {}.javaClass.enclosingClass.name.toString()
}

// works only with directly using this code line, here it prints only "getCurrentMethodName"


// this should be output, when used directly
// object {}.javaClass.enclosingMethod.name org.example.project.pages.superMarketMap2.SuperMarketMap2ScreenKt$SupermarketMap2Screen$6$1
