package org.example.project.utils.otherFileUtils

private fun getPackageName(): String {
    return object {}.javaClass.`package`.toString()
}

// code works only on current place, use it directly