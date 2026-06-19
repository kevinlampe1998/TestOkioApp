package org.example.project.testOkio

import androidx.compose.runtime.Composable
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath

@Composable
fun TestOkio() {
    println("TestOkio")

//    val files = FileSystem.SYSTEM.list("./dataStorage".toPath()) // start reading at ~/composeApp ("./")
//    println("files " + files)
//    // FakeFileSystem for making fast tests
//
//    val fileSource = FileSystem.SYSTEM.source("./dataStorage/user.txt".toPath()) // creates a Source instance (can be used for file/text crud also)
//    println("fileSource " + fileSource)
//
//    val fileSink = FileSystem.SYSTEM.sink("target".toPath()) // creates a Sink instance (can be used for file/text crud also)
//    println("fileSink " + fileSink)
//
//    val path = "./dataStorage/user.txt".toPath() // path to storage file with storage name
//
//    val userContent = FileSystem.SYSTEM.read(path) { readUtf8() } // returns back all text rows
//    println("userContent " + userContent)
//
//    val updateContent = userContent.replace("test", "great") // replace all words with "test" with "great"
//    FileSystem.SYSTEM.write(path) { writeUtf8(updateContent) }

//    FileSystem.SYSTEM.createDirectories("./dataStorage/exampleDir/exampleDir2".toPath())

//    val text = """
//        |[user]
//        |  email = name@example.com
//        |""".trimMargin()
//    FileSystem.SYSTEM.write("./dataStorage/exampleDir".toPath() / "testFile.txt") { writeUtf8(text) }



}