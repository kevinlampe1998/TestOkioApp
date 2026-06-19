package org.example.project.testKotlinxSerializer

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import okio.FileSystem
import okio.Path

import org.example.project.testKotlinxSerializer.Data

// example json
// https://jsonplaceholder.typicode.com/todos
@Composable
fun KotlinxSerializer() {

    val jsonEncodedFromObject = Json.encodeToString(Data(42, "str"))
    println("jsonEncodedFromObject " + jsonEncodedFromObject) // {"a":42,"b":"str"}

    val jsonParsedFromStr = Json.parseToJsonElement("""
        {
            "name": "kotlinx.serialization",
            "forks": [{"votes": 42}, {"votes": 9000}, {}]
        }
    """)
    println("jsonParsedFromStr " + jsonParsedFromStr)

    val jsonBuildExample = buildJsonObject {
        put("name", "kotlinx.serialization")
        putJsonObject("owner") {
            put("name", "kotlin")
        }
        putJsonArray("forks") {
            addJsonObject {
                put("votes", 42)
            }
            addJsonObject {
                put("votes", 9000)
            }
        }
    }
    println("jsonBuildExample " + jsonBuildExample)

    @Serializable
    data class Fork(val votes: Int)

    @Serializable
    data class Owner(val name: String)

    @Serializable
    data class ExampleClass(val name: String, val owner: Owner, val forks: List<Fork>)

    val objBuildFromJson = Json.decodeFromJsonElement<ExampleClass>(jsonBuildExample)
    println("objBuildFromJson " + objBuildFromJson)
}