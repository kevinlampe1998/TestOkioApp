package org.example.project.testKotlinxSerializer

import kotlinx.serialization.Serializable

@Serializable
class ModelExample {
    var id: Long = 0
    var firstName: String = ""
    var lastName: String = ""
    val age: Int = 0
    val region: String = ""
}