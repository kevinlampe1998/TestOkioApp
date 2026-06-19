package org.example.project.utils.supermarketUtils

import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Print
import org.example.project.colors.error
import org.example.project.enums.SupermarketAttribute
import org.example.project.enums.fileSystem.SaveStatus
import org.example.project.types.polygon.Polygon
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.supermarket.SupermarketWithDpsAsString
import org.example.project.types.user.User
import org.example.project.types.supermarket.withNewAttribute
import org.example.project.types.supermarket.getEmptySupermarketValue
import org.example.project.types.user.getEmptyUserValue
import org.example.project.utils.otherFileUtils.pJson

fun saveSupermarketPolygon(user: User, selectedSupermarket: Supermarket, newPolygon: Polygon): SaveStatus {
    val print = Print(object {})
    try {
        if (user == getEmptyUserValue() || selectedSupermarket == getEmptySupermarketValue()) {
            print.error()
            return SaveStatus.Something_went_wrong
        }
        val mainPath = "./dataStorage/users/${user.username}/supermarkets/${selectedSupermarket.name}-${selectedSupermarket.street}-${selectedSupermarket.streetNumber}/details.txt".toPath()
        val preSmWithDpsAsString = pJson().decodeFromString<SupermarketWithDpsAsString>(FileSystem.SYSTEM.read(mainPath) { readUtf8() })
        val preSm = getSupermarketFromSupermarketWithDpsAsString(preSmWithDpsAsString)
        val postSm = getJsonFromSupermarket(preSm.withNewAttribute(newPolygon, SupermarketAttribute.Polygon))
        val postSmAsStr = pJson().encodeToString(postSm)
        FileSystem.SYSTEM.write(mainPath) { writeUtf8(postSmAsStr) }
        return SaveStatus.Successfully
    } catch(error: Exception) {
        print.error()
        return SaveStatus.Something_went_wrong
    }
}