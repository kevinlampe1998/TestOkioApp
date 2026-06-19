package org.example.project.utils.otherFileUtils

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.colored

//fun <T>saveInstanceAsJsonTxtFile(pathStr: String, instance: T, classOfInstance: ) {
//    val print = Print(object {})
//    try {
//        val classOfInstance = if (instance != null) instance.javaClass else throw Error()
//
//        println()
//        print.colored("classOfInstance $classOfInstance")
//        println()
//        pJson().encodeToString<instance::class>(instance)
//        FileSystem.SYSTEM.write("$pathStr/details.txt".toPath()) { writeUtf8() }
//    } catch(error: Exception) {
//        print.colored(error.toString(), Ansi.BACKGROUND_RED)
//        print.colored("Error: saveInstanceAsJsonTxtFile")
//    }
//}

// does not work until now