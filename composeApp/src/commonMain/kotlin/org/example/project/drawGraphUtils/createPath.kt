package org.example.project.drawGraphUtils

import androidx.compose.ui.geometry.Offset
import org.example.project.colors.colored
import org.example.project.colors.error
import org.example.project.types.point.Point
import org.example.project.types.shelve.Shelve
import org.example.project.utils.converter.toOffset
import org.example.project.utils.converter.toPoint
import org.example.project.utils.converter.toPx

//fun createPath() {
//    print.colored("createPath")
//    val supermarketPoints = globalState.supermarket.polygon.points
//    val shelves: List<Shelve> = globalState.shelves
//    val allShelvePoints: List<Point> = shelves.fold(mutableListOf(), { acc, shelve ->
//        shelve.polygon.points.forEach { point -> acc.add(point) }
//        acc
//    })
//    val allShelveEdges: List<Pair<Point, Point>> = shelves.fold(mutableListOf()) { acc, shelve ->
//        val points = shelve.polygon.points
//        for (i in 0..points.size-2) {
//            acc.add(Pair(points[i], points[i+1]))
//        }
//        acc.add(Pair(points[points.size-1], points[0])) // last & first poin // last edge
//        acc
//    }
//    val startPoint = startPosition
//    val endPoint = endPosition
//    val allOtherPoints = supermarketPoints.union(allShelvePoints).toList()
//
//    var allFirstPossibleLines = allOtherPoints.fold(mutableListOf<Pair<Point, Point>>()) { acc, otherPoint ->
//        acc.add(Pair(startPoint, otherPoint))
//        acc
//    }
//
////        for (point in allOtherPoints) {
////            drawLines = drawLines.toMutableList().apply { add(Pair(startPoint, point)) }
////        }
//
//    fun intersects2Segments(segmentOne: Pair<Point, Point>, segmentTwo: Pair<Point, Point>): Boolean {
//        val x1 = converter.toPx(segmentOne.first.x)
//        val y1 = converter.toPx(segmentOne.first.y)
//
//        val x2 = converter.toPx(segmentOne.second.x)
//        val y2 = converter.toPx(segmentOne.second.y)
//
//        val x3 = converter.toPx(segmentTwo.first.x)
//        val y3   = converter.toPx(segmentTwo.first.y)
//
//        val x4 = converter.toPx(segmentTwo.second.x)
//        val y4 = converter.toPx(segmentTwo.second.y)
//
//        val Px = (((x1*y2-y1*x2)*(x3-x4))-((x1-x2)*(x3*y4-y3*x4))) / ((x1-x2)*(y3-y4)-(y1-y2)*(x3-x4))
//        val Py = ((x1*y2-y1*x2)*(y3-y4)-(y1-y2)*(x3*y4-y3*x4)) / ((x1-x2)*(y3-y4)-(y1-y2)*(x3-x4))
//
//        println("Px " + Px)
//        println("Py " + Py)
//        val intersectionPoint = converter.toPoint(Offset(Px, Py))
//        val intersectionOffset = converter.toOffset(intersectionPoint)
//
////                intersectionPoints = intersectionPoints.toMutableList().apply { add(intersectionPoint) }
//
//        val affectedOffsets = listOf(
//            segmentOne.first, segmentOne.second,
//            segmentTwo.first, segmentTwo.second
//        ).map { converter.toOffset(it) }
//
//        var samePointOccurrence = 0
//
//        for (offset in affectedOffsets) { // check if intersection is the same as one of the segment endPoints
//            println(offset)
//            if (intersectionOffset == offset) {
//                samePointOccurrence += 1
//            }
////                if (intersectionOffset.x > offset.x && intersectionOffset.y < offset.y) {
////                    return true
////                }
//        }
//        for (offset in affectedOffsets) {
//            for (offset in affectedOffsets) {
//
//            }
//        }
//
//        print.error("intersection2Segments reached end of function")
//        return false
//    }
//
//    val validSegments = mutableListOf<Pair<Point, Point>>()
//
//    for (possibleLine in allFirstPossibleLines) {
//        for (shelveEdge in allShelveEdges) {
//            if (!intersects2Segments(possibleLine, shelveEdge)) {
//                drawLines = drawLines.toMutableList().apply { add(possibleLine) }
//            }
//        }
//    }
//
////        for (edge in allShelvePoints) {
////            val edgeOffset = converter.toOffset(edge)
////            for (walkSegment in drawLines) {
////
////            }
////        }
//
////        fun singleStep() {
////            // test
////            val segmentOne = Pair(startPoint, allShelvePoints[0])
////            val segmentTwo = Pair(shelves[0].polygon.points[0], shelves[0].polygon.points[1])
////
//////            val newDrawLines = drawLines.toMutableList()
//////            newDrawLines.add(segmentOne)
//////            newDrawLines.add(segmentTwo)
//////            drawLines = newDrawLines
////
////            println("segmentOne.first " + segmentOne.first)
////            println("segmentOne.second " + segmentOne.second)
////            println("segmentTwo.first " + segmentTwo.first)
////            println("segmentTwo.second " + segmentTwo.second)
////
////
////
////            val intersection2Segments = intersects2Segments(segmentOne, segmentTwo)
////            print.colored("intersection2Segments $intersection2Segments", Ansi.BACKGROUND_GREEN)
////        }
////        singleStep()
//}