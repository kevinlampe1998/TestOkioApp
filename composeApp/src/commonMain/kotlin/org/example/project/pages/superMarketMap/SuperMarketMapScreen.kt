package org.example.project.pages.superMarketMap

import FeatherSquare
import FluentuiSystemIconsLocationTargetSquare
import FluentuiSystemIconsSquareHintApps
import LucidePlus
import SaveIcon
import MaterialSymbolsNavigateNext
import RadixReset
import StoreIcon
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.onClick
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.vector.ImageVector

import androidx.compose.ui.platform.LocalViewConfiguration


import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.arkivanov.decompose.ExperimentalDecomposeApi
import com.composables.CircleA
import com.composables.CircleZ
import com.composables.SquareF
import okio.FileSystem
import okio.Path.Companion.toPath
import org.example.project.colors.Ansi
import org.example.project.colors.Print
import org.example.project.colors.ProjectColor
import org.example.project.colors.error
import org.example.project.colors.multilnColored
import org.example.project.drawGraphUtils.intersects2Segments
import org.example.project.enums.MainScreen
import org.example.project.enums.fileSystem.DirStatus
import org.example.project.enums.SupermarketAttribute
import org.example.project.enums.fileSystem.SaveStatus
import org.example.project.icons.HamburgerIcon
import org.example.project.icons.MaterialIconsClose
import org.example.project.icons.blueX
import org.example.project.koinGlobalState.AppState
import org.example.project.koinGlobalState.AppStore
import org.example.project.navigation.RootComponent
import org.example.project.types.returnValueOrNull.ReturnValueOrNull
import org.example.project.utils.supermarketUtils.getAllSupermarkets
import org.example.project.utils.supermarketUtils.saveSupermarketPolygon
import org.example.project.types.supermarket.Supermarket
import org.example.project.types.point.Point
import org.example.project.types.point.SerializableOffset
import org.example.project.types.point.emptyPoint
import org.example.project.types.point.isPresent
import org.example.project.types.point.normalToSerializableOffset
import org.example.project.types.point.serializableToNormalOffset
import org.example.project.types.point.walkWayPoint.emptyWalkWayPoint
import org.koin.compose.koinInject
import kotlin.uuid.ExperimentalUuidApi

import org.example.project.types.supermarket.withNewAttribute
import org.example.project.types.polygon.Polygon
import org.example.project.types.supermarket.nameStreetNr
import org.example.project.utils.converter.Converter
import org.example.project.utils.converter.toOffset
import org.example.project.utils.converter.toPoint
import org.example.project.types.polygon.isPresent
import org.example.project.types.shelve.Shelve
import org.example.project.types.shelve.addShelveToDataStorage
import org.example.project.types.shelve.getAllShelvesFromDataStorage
import org.example.project.types.shelve.isShelveDirInDataStorageExisting
import org.example.project.types.shelve.withNewPoints
import org.example.project.types.supermarket.isPresent
import org.example.project.types.supermarket.withAddedPoint
import org.example.project.types.supermarket.withNewPoints
import org.example.project.types.uuid.getEmptyUuidValue
import org.example.project.utils.converter.toDp
import org.example.project.utils.converter.toPx
import org.example.project.utils.listMethods.isPresent
import org.example.project.utils.listMethods.some
import org.example.project.utils.otherFileUtils.pJson
import org.example.project.utils.polygonCorner.someOfTheCornerIsTapped
import org.example.project.utils.time.setTimeout
import org.example.project.utils.supermarketUtils.getCurrentSupermarketFromDataStorage
import org.example.project.utils.supermarketUtils.setCurrentSupermarketInDataStorage
import org.example.project.utils.ui.BlueFullSizeWidthButtonWithText
import org.example.project.utils.ui.NavButtonImgVec
import org.example.project.utils.ui.NavButtonStr
import kotlin.collections.listOf
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sqrt
import kotlin.uuid.Uuid

@Suppress("RememberReturnType", "MutableCollectionMutableState")
@OptIn(ExperimentalDecomposeApi::class, ExperimentalMaterial3ExpressiveApi::class, ExperimentalFoundationApi::class,
    ExperimentalUuidApi::class
)
@Composable
fun SupermarketMapScreen(component: SupermarketMapComponent, rootComponent: RootComponent) {
    val print = Print(object {})

    var zoomUnit = 1.0f

    val globalStore = koinInject<AppStore>()
    val globalState: AppState by globalStore.state.collectAsState()

    val density = LocalDensity.current
    val converter = Converter(density)

    var currentSubject by remember { mutableStateOf<Subject>(Subject.None) }
    var currentShape by remember { mutableStateOf<Shape>(Shape.None) }

    var availablePrimaryModes by remember { mutableStateOf(listOf(PrimaryMode.Edit, PrimaryMode.View)) }
    var availableSubjects by remember { mutableStateOf(listOf(
        Subject.Supermarket, Subject.Shelves, Subject.A_Z
    )) }
    var availableShapes by remember { mutableStateOf(listOf(Shape.Polygon)) }

    var editMode by remember { mutableStateOf(EditMode.Off) }

    var layerOrder by remember { mutableStateOf<List<Layer>>(listOf(
        Layer.SupermarketTouch,
        Layer.Information,
        Layer.Corners,
        Layer.DrawGraph,
        Layer.Foods,
        Layer.A_Z,
        Layer.Shelves,
        Layer.Supermarket
    )) }

    var showSupermarketList by remember { mutableStateOf(false) }

    var supermarketOffsets by remember { mutableStateOf<List<Offset>>(listOf()) }
    var supermarketColor by remember { mutableStateOf(ProjectColor.blue) }
    var supermarketActionButtons by remember { mutableStateOf<List<ActionButton>>(listOf()) }

    var shelvesActionButtons by remember { mutableStateOf<List<ActionButton>>(listOf()) }
    var selectedShelveUuid by remember { mutableStateOf<Uuid>(getEmptyUuidValue()) }

    var AZActionButtons by remember { mutableStateOf<List<ActionButton>>(listOf()) }
    var startPoint by remember { mutableStateOf(Point(0.dp, 0.dp)) }
    var endPoint by remember { mutableStateOf(Point(0.dp, 0.dp)) }
    var selectedPosition by remember { mutableStateOf(AZPosition.None) }

    var corners by remember { mutableStateOf<List<Point>>(listOf()) }
    var relocateCornerOffsets by remember { mutableStateOf(listOf<Offset>()) }
    var connectLastAndFirst by remember { mutableStateOf(false) }

    var bottomNote by remember { mutableStateOf("") }

    val localViewConfigCurrent = LocalViewConfiguration.current

    fun getShelveByUuid(uuid: Uuid): Shelve {
        val found = globalState.shelves.filter { shelve -> shelve.id == uuid }
        if (found.size == 1) {
            return found[0]
        } else {
            print.error()
            throw Error()
        }
    }
    fun removeLastShelve() {
        globalStore.update { it.copy(
            shelves = if (globalState.shelves.size > 0)
                globalState.shelves.toMutableList().apply { slice(
                    IntRange(0, globalState.shelves.size - 1)
                ) }
            else globalState.shelves
        ) }
    }
    fun setColorToShelve(uuid: Uuid, color: Color) {
        val newShelve = Shelve(getShelveByUuid(uuid).id, getShelveByUuid(uuid).polygon, color = color)
        val newShelveList = globalState.shelves.toMutableList().apply { set(
            globalState.shelves.indexOf(getShelveByUuid(uuid)),
            newShelve
        ) }
        if (globalState.shelves.size > 0) {
            globalStore.update { it.copy(shelves = newShelveList.toMutableList().toList()) }
        }
    }
    fun changePointsOfShelveInShelveList(shelveUuid: Uuid, points: List<Point>) {
        globalStore.update { it.copy(
            shelves = globalState.shelves.toMutableList().apply { set(
                globalState.shelves.indexOf(getShelveByUuid(shelveUuid)),
                getShelveByUuid(shelveUuid).withNewPoints(points)
            ) }
        ) }
    }
    fun saveStartAndEndPosition(startPosition: Point, endPosition: Point): SaveStatus {
        try {
            val dirPathStr = "./dataStorage/users/${globalState.user.username}/supermarkets/${globalState.supermarket.nameStreetNr()}/a-z"
            FileSystem.SYSTEM.createDirectory(dirPathStr.toPath())
            val startPositionAsString = pJson().encodeToString<SerializableOffset>(
                normalToSerializableOffset(converter.toOffset(startPosition)))
            val endPositionAsString = pJson().encodeToString<SerializableOffset>(
                normalToSerializableOffset(converter.toOffset(endPosition)))
            FileSystem.SYSTEM.write("$dirPathStr/start-position.txt".toPath()) { writeUtf8(startPositionAsString) }
            FileSystem.SYSTEM.write("$dirPathStr/end-position.txt".toPath()) { writeUtf8(endPositionAsString) }
            return SaveStatus.Successfully
        } catch(error: Exception) {
            print.multilnColored(error.toString(), color = Ansi.BACKGROUND_RED)
            return SaveStatus.Something_went_wrong
        }
    }
    fun existsPositionInDataStorage(pathStr: String): Boolean {
        try {
            return FileSystem.SYSTEM.exists(pathStr.toPath())
        } catch(error: Exception) {
            print.error()
            return false
        }
    }
    fun getStartAndEndPositionFromDataStorage(supermarket: Supermarket): ReturnValueOrNull<StartAndEndPosition> {
        try {

            val startPathStr = "./dataStorage/users/${globalState.user.username}/supermarkets/${supermarket.nameStreetNr()}/a-z/start-position.txt"
            val endPathStr = "./dataStorage/users/${globalState.user.username}/supermarkets/${supermarket.nameStreetNr()}/a-z/end-position.txt"

            if (existsPositionInDataStorage(startPathStr) && existsPositionInDataStorage(endPathStr)) {
                val startPositionAsStr = FileSystem.SYSTEM.read(startPathStr.toPath()) { readUtf8() }
                val endPositionStr = FileSystem.SYSTEM.read(endPathStr.toPath()) { readUtf8() }
                val startSerializable = pJson().decodeFromString<SerializableOffset>(startPositionAsStr)
                val endSerializable = pJson().decodeFromString<SerializableOffset>(endPositionStr)
                val startFromDataStorage = converter.toPoint(serializableToNormalOffset(startSerializable))
                val endFromDataStorage = converter.toPoint(serializableToNormalOffset(endSerializable))
                return ReturnValueOrNull(StartAndEndPosition(startFromDataStorage, endFromDataStorage), false)
            } else {
                print.error("Start- and/or end-position does not exist!")
                return ReturnValueOrNull(
                    StartAndEndPosition(Point(-1.dp, -1.dp), Point(-1.dp, -1.dp)
                    ), true)
            }
        } catch(error: Exception) {
            print.multilnColored(error.toString(), color = Ansi.BACKGROUND_RED)
            return ReturnValueOrNull(StartAndEndPosition(
                    Point(0.dp, 0.dp), Point(0.dp, 0.dp)), true)
        }
    }

    fun temporaryChangeBottomNote(message: String, seconds: Long = 1000) {
        val before = bottomNote
        bottomNote = message
        setTimeout(seconds, { bottomNote = before })
    }

    // returns distance between two points
    fun euclideanDistance(firstPoint: Point, secondPoint: Point): Float {

        val p1 = converter.toPx(firstPoint.x)
        val p2 = converter.toPx(firstPoint.y)
        val q1 = converter.toPx(secondPoint.x)
        val q2 = converter.toPx(secondPoint.y)

        val distance = sqrt((p1 - q1).pow(2) + (p2 - q2).pow(2))
        return distance
    }


    LaunchedEffect(true) {
        val currentSupermarket = getCurrentSupermarketFromDataStorage(globalState.user).value
        if (currentSupermarket.isPresent()) { globalStore.update { it.copy(supermarket = currentSupermarket ) } }
        if (currentSupermarket.polygon.points.isEmpty()) { showSupermarketList = true }
    }

    LaunchedEffect(globalState.supermarket) {
        bottomNote = globalState.supermarket.nameStreetNr()
        showSupermarketList = if (globalState.supermarket.isPresent()) false else true
        if (globalState.supermarket.polygon.points.isPresent()) { // if (currentSupermarket.polygon.points.isPresent())
            showSupermarketList = false
            if (isShelveDirInDataStorageExisting(globalState.user, globalState.supermarket) == DirStatus.Exists) {
                val shelvesFromDataStorage = getAllShelvesFromDataStorage(
                    globalState.user, globalState.supermarket)
                globalStore.update { it.copy(shelves = shelvesFromDataStorage) }
            }
            val startAndEndPosition = getStartAndEndPositionFromDataStorage(globalState.supermarket)
            if (!startAndEndPosition.isNull) { // isPresent
                startPoint = startAndEndPosition.value.start
                endPoint = startAndEndPosition.value.end
            }
        }
    }
    // top navigation bars

    @Composable fun SelectAndPrimaryMode() {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = ProjectColor.blue)
                .height(30.dp)
                .padding(20.dp, 0.dp)
            ,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Box(Modifier.width(100.dp).fillMaxHeight(), contentAlignment = Alignment.Center) {
                Text(if (editMode == EditMode.Off) "ViewMode" else "EditMode"
                    , color = Color.White, textAlign = TextAlign.Center) }
            Box(Modifier.width(100.dp).fillMaxHeight()) {
                NavButtonStr("Select", { rootComponent.navigate(MainScreen.supermarketList) }, Color.White)
            }
        }
    }

    @Composable fun SelectSubject() {
        fun isSelected(subj: Subject): Color {
            return if (subj == currentSubject && subj != Subject.Dummy) ProjectColor.lightblue
            else ProjectColor.blue
        }
        Row(
            Modifier
                .fillMaxWidth()
                .background(color = ProjectColor.blue)
                .width(50.dp)
                .height(60.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            availableSubjects.forEach { subj ->
                if (subj != Subject.None) {
                    Box(Modifier.border(2.dp, isSelected(subj))) {
                        NavButtonImgVec(
                            when (subj) {
                                Subject.Supermarket -> FeatherSquare
                                Subject.Shelves -> FluentuiSystemIconsSquareHintApps
                                Subject.A_Z -> FluentuiSystemIconsLocationTargetSquare
                                Subject.Dummy -> blueX
                            },
                            when (subj) {
                                Subject.Supermarket -> Subject.Supermarket.toString()
                                Subject.Shelves -> Subject.Shelves.toString()
                                Subject.A_Z -> Subject.A_Z.toString()
                                Subject.Dummy -> ""
                            },
                            {
                                currentSubject = subj
                                when (subj) {
                                    Subject.Supermarket -> {
                                        availableSubjects = listOf(Subject.Supermarket, Subject.Dummy, Subject.Dummy)
                                        if (globalState.supermarket.polygon.points.isPresent()) {
                                            currentSubject = Subject.Supermarket
                                            editMode = EditMode.Relocate
                                            supermarketActionButtons = listOf(ActionButton.Reset, ActionButton.Save)
                                            connectLastAndFirst = true
                                            corners = globalState.supermarket.polygon.points
                                            supermarketColor = ProjectColor.silver
                                        } else {
                                            currentSubject = Subject.Supermarket
                                            editMode = EditMode.Tap_corner_points
                                            supermarketActionButtons = listOf(ActionButton.Reset, ActionButton.Next)
                                            connectLastAndFirst = false
                                            supermarketColor = Color.Transparent
                                        }
                                        val newLayerOrder = layerOrder
                                            .toMutableList()
                                            .drop(1)
                                            .toMutableList()
                                            .apply { add(0, Layer.SupermarketTouch) }
                                        layerOrder = newLayerOrder
                                    }
                                    Subject.Shelves -> {
                                        currentSubject = Subject.Shelves
                                        editMode = EditMode.Active
                                        val newLayerOrder = layerOrder
                                            .toMutableList()
                                            .drop(1)
                                            .toMutableList()
                                            .apply { add(0, Layer.ShelvesTouch) }
                                        layerOrder = newLayerOrder
                                        shelvesActionButtons = listOf(ActionButton.Add)
                                    }
                                    Subject.A_Z -> {
                                        currentSubject = Subject.A_Z
                                        val newLayerOrder = layerOrder
                                            .toMutableList()
                                            .drop(1)
                                            .toMutableList()
                                            .apply { add(0, Layer.A_Z_Touch) }
                                        layerOrder = newLayerOrder
                                        shelvesActionButtons = listOf(
                                            ActionButton.A_letter,
                                            ActionButton.Z_letter,
                                            ActionButton.Save
                                        )
                                    }
                                    Subject.Dummy -> {}
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    @Composable fun SelectShape() {
        Row(
            Modifier.height(0.dp).fillMaxWidth().background(ProjectColor.blue),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            availableShapes.forEach { shape ->
                    NavButtonStr(
                        shape.toString(),
                        { currentShape = if (shape == Shape.Polygon) Shape.Polygon else Shape.Square },
                        ProjectColor.blue,
                    )
            }
        }
    }

    //         all layers have to be over the next one
    //         touch layer has to be on the top
    //    ---- drawing ----------------------------------------------------------------------

    //    TODO: 3D Framework

                // drawing objects

            @Suppress("UnusedMaterial3ScaffoldPaddingParameter")
            @Composable fun SupermarketLayer(zIndex: Float) {
                LaunchedEffect(globalState.supermarket, editMode) {
                    if (globalState.supermarket.isPresent()) {
                        supermarketOffsets = globalState.supermarket.polygon.points.map { converter.toOffset(it) }
                    }
                    if (currentSubject == Subject.Supermarket) {
                        if (editMode != EditMode.Tap_corner_points) {
                            supermarketOffsets = globalState.supermarket.polygon.points.map { converter.toOffset(it) }
                        }
                        if (currentSubject == Subject.Supermarket) {
                            if (editMode == EditMode.Relocate) supermarketColor = ProjectColor.silver
                            else if (editMode == EditMode.Tap_corner_points) supermarketColor = Color.Transparent
                            else supermarketColor = ProjectColor.blue
                        } else supermarketColor = ProjectColor.blue
                    }
                }
                Box(Modifier.fillMaxSize()) {
                    if (supermarketOffsets.isNotEmpty()) {
                        Scaffold(
                            modifier = Modifier.zIndex(zIndex).background(Color.Transparent),
                            content = {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Canvas(
                                        modifier = Modifier
                                            .fillMaxSize()
                                    ) {
                                        drawIntoCanvas { canvas ->
                                            canvas.drawOutline(
                                                outline = Outline.Generic(
                                                    if (supermarketOffsets.isNotEmpty()) {
                                                        Path().apply {
                                                            moveTo(supermarketOffsets.first().x, supermarketOffsets.first().y)
                                                            supermarketOffsets.drop(1).forEach { offset ->
                                                                lineTo(offset.x, offset.y)
                                                            }
                                                            close()
                                                        }
                                                    } else Path()
                                                ),
                                                paint = Paint().apply {
                                                    color = supermarketColor
                                                    pathEffect = PathEffect.cornerPathEffect(10f)
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }

            @Suppress("UnusedMaterial3ScaffoldPaddingParameter")
            @Composable fun ShelvesLayer(zIndex: Float) {
                Box(Modifier.fillMaxSize().zIndex(zIndex)) {
                    if (globalState.shelves.size > 0) {
                        globalState.shelves.forEach { shelve ->
                            val shelveOffsets = shelve.polygon.points.map { converter.toOffset(it) }
                                Column(Modifier.fillMaxSize().zIndex(zIndex), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                    Canvas(modifier = Modifier.fillMaxSize(),) {
                                        drawIntoCanvas { canvas ->
                                            canvas.drawOutline(
                                                outline = Outline.Generic(
                                                    if (shelveOffsets.isNotEmpty()) {
                                                        Path().apply {
                                                            moveTo(shelveOffsets.first().x, shelveOffsets.first().y)
                                                            shelveOffsets.drop(1).forEach { offset ->
                                                                lineTo(offset.x, offset.y)
                                                            }
                                                            close()
                                                        }
                                                    } else Path()
                                                ),
                                                paint = Paint().apply {
                                                    color = shelve.color
//                                                    pathEffect = PathEffect.cornerPathEffect(10f)
                                                }
                                            )
                                        }
                                    }
                                }
                        }
                    }
                }

            }

            @Composable fun A_ZLayer(zIndex: Float) {
                @Composable fun Position(point: Point, text: String) {
                    val squareSize = 24.dp
                    val squareSizeHalf = 12.dp
                    Box(
                        Modifier
                            .width(squareSize)
                            .height(squareSize)
                            .offset(
                                x = point.x - squareSizeHalf,
                                y = point.y - squareSizeHalf
                            )
                            .border(1.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) { Text(text, color = Color.White) }
                }

                LaunchedEffect(startPoint, endPoint) {
                    print.multilnColored(
                       "startPosition " + startPoint.toString(),
                        "endPosition " + endPoint.toString()
                    )
                }

                Box(Modifier.zIndex(zIndex).fillMaxSize()) {
                    if (startPoint.isPresent()) { Position(startPoint, "A") }
                    if (endPoint.isPresent()) { Position(endPoint, "Z") }
                }
            }

            @Composable fun FoodsLayer(zIndex: Float) {
                Box(Modifier.zIndex(zIndex).fillMaxSize()) {}
            }

//    ----------------- variables & functions for navMesh & pathFinding ----------------------

    var exampleStops by remember { mutableStateOf<List<Point>>(listOf()) }

    var drawAreaWidth by remember { mutableStateOf<Dp>(-1.dp) }
    var drawAreaHeight by remember { mutableStateOf<Dp>(-1.dp) }

    var intersectionPoints by remember { mutableStateOf<List<Point>>(listOf()) }
    var navMeshPoints by remember { mutableStateOf<List<Point>>(listOf()) }

    var allShelveEdges by remember { mutableStateOf<List<Pair<Point, Point>>>(listOf()) }

    var navMeshGap by remember { mutableStateOf<Int>(10) }

    var displayedAStarPoints by remember { mutableStateOf<List<Point>>(listOf()) }

    var closestPoints by remember { mutableStateOf<List<Point>>(listOf()) }

    var allShelveCorners by remember { mutableStateOf<List<Point>>(listOf()) }

    var walkWayRoot by remember { mutableStateOf<WalkWayPoint>(emptyWalkWayPoint()) }

    var foodPointListExample by remember { mutableStateOf<MutableList<Point>>(mutableListOf(
        Point(360.dp, 360.dp),
        Point(300.dp, 300.dp),
        Point(300.dp, 200.dp),
        Point(200.dp, 200.dp),
        Point(200.dp, 300.dp),
        Point(100.dp, 100.dp),
        Point(100.dp, 200.dp),
        Point(200.dp, 100.dp)
    )) }

    var foodNearestNavMeshPoints by remember { mutableStateOf<MutableList<Point>>(mutableListOf()) }

    fun initAllShelveCorners() {
        val corners = mutableListOf<Point>()
        globalState.shelves.forEach { shelve -> shelve.polygon.points.forEach { corners.add(it) } }
        allShelveCorners = corners
    }

    fun createNavMesh() {
            val allNavMeshPoints = mutableListOf<Point>()
            val removedWhichAreInsideShelves = mutableListOf<Point>()
            val removedWhichAreOutsideTheSupermarket = mutableListOf<Point>()

            for (x in 0..<converter.toPx(drawAreaWidth).roundToInt() step navMeshGap) {
                for (y in 0..<converter.toPx(drawAreaHeight).roundToInt() step navMeshGap) {
                    val point = Point(converter.toDp(x.toFloat()), converter.toDp(y.toFloat()))
                    allNavMeshPoints.add(point)
                }
            }

            for (shelve in globalState.shelves) {
                for (i in 0..shelve.polygon.points.size - 2) {
                    allShelveEdges = allShelveEdges.toMutableList().apply { add(
                        Pair(shelve.polygon.points[i], shelve.polygon.points[i + 1])
                    ) }
                }
                allShelveEdges = allShelveEdges.toMutableList().apply { add(
                    Pair(shelve.polygon.points[shelve.polygon.points.size - 1], shelve.polygon.points[0])
                ) }
            }

            for (i in 0..allNavMeshPoints.size - 2) {
                var intersectionAmount = 0
                var isIntersectionOnCorner = false
                val meshPointWithMaxX = Pair(allNavMeshPoints[i], Point(drawAreaWidth, allNavMeshPoints[i].y))
                for (edge in allShelveEdges) {
                    val intersection = intersects2Segments(meshPointWithMaxX, edge, density)
                    if (intersection.first) intersectionAmount += 1
                    if (intersection.first && allShelveCorners.some { it.x == intersection.second.x && it.y == intersection.second.y}) {
                        isIntersectionOnCorner = true
                    }
                }
                if (
                    (!isIntersectionOnCorner && intersectionAmount % 2 == 0) ||
                    (isIntersectionOnCorner && intersectionAmount % 2 != 0)
                ) removedWhichAreInsideShelves.add(allNavMeshPoints[i])
            }

            val supermarketEdges = mutableListOf<Pair<Point, Point>>()
            for (i in 0..globalState.supermarket.polygon.points.size - 2) {
                val points = globalState.supermarket.polygon.points
                supermarketEdges.add(Pair(points[i], points[i + 1]))
            }
            supermarketEdges.add(Pair(
                globalState.supermarket.polygon.points[globalState.supermarket.polygon.points.size - 1],
                globalState.supermarket.polygon.points[0]
            ))

            for (i in 0..removedWhichAreInsideShelves.size - 2) {
                var intersectionAmount = 0
                var intersectionAmount2 = 0
                val pointTilRightEnd = Pair(removedWhichAreInsideShelves[i], Point(drawAreaWidth, removedWhichAreInsideShelves[i].y))
                for (edge in supermarketEdges) {
                    val intersection = intersects2Segments(pointTilRightEnd, edge, density)
                    if (intersection.first) intersectionAmount += 1
                }
                val pointTilLeftEnd = Pair(
                    removedWhichAreInsideShelves[i],
                    Point(0.dp, removedWhichAreInsideShelves[i].y)
                )
                for (edge in supermarketEdges) {
                    val intersection = intersects2Segments(pointTilLeftEnd, edge, density)
                    if (intersection.first) intersectionAmount2 += 1
                }
                if ((intersectionAmount % 2 != 0) && (intersectionAmount2 % 2 != 0)) removedWhichAreOutsideTheSupermarket.add(removedWhichAreInsideShelves[i])
            }

            navMeshPoints = removedWhichAreOutsideTheSupermarket
    }

    fun getNeighbours(mainPoint: Point): List<Point> {

        val topPoint = Point(mainPoint.x, mainPoint.y - 10.dp)
        val bottomPoint = Point(mainPoint.x, mainPoint.y + 10.dp)
        val leftPoint = Point(mainPoint.x - 10.dp, mainPoint.y)
        val rightPoint = Point(mainPoint.x + 10.dp, mainPoint.y)
        val topRightPoint = Point(mainPoint.x + 10.dp, mainPoint.y - 10.dp)
        val rightBottomPoint = Point(mainPoint.x + 10.dp, mainPoint.y + 10.dp)
        val bottomLeftPoint = Point(mainPoint.x - 10.dp, mainPoint.y + 10.dp)
        val leftTopPoint = Point(mainPoint.x - 10.dp, mainPoint.y - 10.dp)

        val aroundPoints = listOf(
            topPoint,
            bottomPoint,
            leftPoint,
            rightPoint,
            topRightPoint,
            rightBottomPoint,
            bottomLeftPoint,
            leftTopPoint
        )

        var includesAmount = 0

        var existingNeighbours = listOf<Point>()

        aroundPoints.forEach { aroundPoint ->
            var includes = false
            navMeshPoints.forEach { navMeshPoint ->
                if (
                    converter.toPx(aroundPoint.x) == converter.toPx(navMeshPoint.x) &&
                    converter.toPx(aroundPoint.y) == converter.toPx(navMeshPoint.y)
                ) {
                    includes = true
                    includesAmount += 1
                }
            }
            if (includes) existingNeighbours = existingNeighbours.toMutableList().apply { add(aroundPoint) }.toList()
        }

        displayedAStarPoints = displayedAStarPoints.toMutableList().apply { existingNeighbours.forEach { add(it) } }

        return existingNeighbours
    }

    fun findNavMeshPointNextToFoodPoint(navMeshPoints: List<Point>, freePoint: Point): Pair<Pair<Point, Point>, Float> {
        var closestTwoPoints = Pair(emptyPoint(), emptyPoint())
        var distanceOfClosestPoints = euclideanDistance(freePoint, navMeshPoints[0])
        for (i in 1..navMeshPoints.size - 1) {
            val newDistance = euclideanDistance(freePoint, navMeshPoints[i])
            if (newDistance < distanceOfClosestPoints) {
                closestTwoPoints = Pair(freePoint, navMeshPoints[i])
                distanceOfClosestPoints = newDistance
            }
        }
        return Pair(closestTwoPoints, distanceOfClosestPoints)
    }

    fun setFirstWalkWayPointNearStartPoint(beforePoint: Point) {
        val closestTwoPoints = findNavMeshPointNextToFoodPoint(navMeshPoints, beforePoint).first
        walkWayRoot = WalkWayPoint(closestTwoPoints.second)
        displayedAStarPoints = displayedAStarPoints.toMutableList().apply { add(closestTwoPoints.second) }
        closestPoints = closestPoints.toMutableList().apply { add(closestTwoPoints.second) }
        getNeighbours(walkWayRoot.point).forEach { walkWayRoot.children.add(WalkWayPoint(it)) }
    }

    fun List<WalkWayPoint>.sortByDistanceToPoint(mainPoint: Point): List<WalkWayPoint> {
        return this.sortedWith(compareBy { euclideanDistance(mainPoint, it.point) })
    }

    fun List<WalkWayPoint>.getClosestPointTo(mainPoint: Point): WalkWayPoint {
        return this.sortByDistanceToPoint(mainPoint)[0]
    }

    var walkWaySectionIndex by remember { mutableStateOf(0) }

    var startWalkWay by remember { mutableStateOf(false) }

    var toggleToStartNextWalkWaySection by remember { mutableStateOf(false) }

    var toggleToRunNextWalkWay = false

    fun setNearestNavMeshPointsNextToFoodPoints() {
        val resultingNavMeshPoints = mutableListOf<Point>()
        for (foodPoint in foodPointListExample) {
            val singleNavMeshPoint = findNavMeshPointNextToFoodPoint(navMeshPoints, foodPoint)
            resultingNavMeshPoints.add(singleNavMeshPoint.first.second)
        }
        foodNearestNavMeshPoints = resultingNavMeshPoints
    }

    fun processWalkWay(lastStop: Point, nextStop: Point) {
        println("processWalkWay")

        setFirstWalkWayPointNearStartPoint(lastStop)

        val stopDistance = 10F

        var allNoticedPoints = mutableListOf<Point>()
        var pointsTriedAlready = mutableListOf<Point>()

        var repetition = 0

        fun walkWayBuilder(walkWay: WalkWayPoint) {
            repetition += 1
            println("walkWayBuilder runs $repetition times")
            fun singleStep() {
                if (walkWay.children.isPresent()) {
                } else {
                    var neighbours = listOf<WalkWayPoint>()
                    neighbours = getNeighbours(walkWay.point).map { WalkWayPoint(it) }
                        .filter { around -> allNoticedPoints.none { wasTaken -> around.point == wasTaken } }

                    if (neighbours.isEmpty()) {
                        neighbours = getNeighbours(walkWay.point).map { WalkWayPoint(it) }
                            .filter { around -> pointsTriedAlready.none { it == around } }
                    }
                    val closest = neighbours.getClosestPointTo(nextStop)
                    pointsTriedAlready.add(closest.point)
                    walkWay.children = neighbours.toMutableList()
                    displayedAStarPoints = displayedAStarPoints + walkWay.children.map { it.point }
                    allNoticedPoints = (allNoticedPoints + neighbours.map { it.point }).toMutableList()
                    closestPoints = closestPoints.toMutableList().apply { add(closest.point)}.toList()
                    val distanceToGoal = euclideanDistance(closest.point, nextStop)
                    if (distanceToGoal > stopDistance) {
                        walkWayBuilder(closest)
                    } else if (walkWaySectionIndex < exampleStops.size - 2) {
                        walkWaySectionIndex += 1
                        processWalkWay(exampleStops[walkWaySectionIndex], exampleStops[walkWaySectionIndex + 1])
                    }
                }
            }
            setTimeout(100, { singleStep() })
        }

        walkWayBuilder(walkWayRoot.children.getClosestPointTo(nextStop))
    }

    fun setExampleStops() {
        val stops = mutableListOf<Point>()
        stops.add(startPoint)
        foodNearestNavMeshPoints.forEach { stops.add(it) }
        stops.add(endPoint)
        exampleStops = stops
    }

    fun createGraph() {
        initAllShelveCorners()
        createNavMesh()
        setNearestNavMeshPointsNextToFoodPoints()
        setExampleStops()
        processWalkWay(exampleStops[walkWaySectionIndex], exampleStops[walkWaySectionIndex + 1])
    }

            @Composable fun DrawGraph(zIndex: Float) {

                Column(
                    Modifier.fillMaxSize().zIndex(zIndex)
                        .onSizeChanged { size ->
                            size.width
                            drawAreaWidth = converter.toDp(size.width.toFloat())
                            drawAreaHeight = converter.toDp(size.height.toFloat())
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Canvas(Modifier.fillMaxSize()) {
                        if (closestPoints.size > 1) {
                                for (i in 0..closestPoints.size - 2) {
                                    drawLine(
                                        start = converter.toOffset(closestPoints[i]),
                                        end = converter.toOffset(closestPoints[i + 1]),
                                        color = Color.Green,
                                        strokeWidth = 1F
                                    )
                                }
                        }
                        drawPoints( // nav mesh
                            points = navMeshPoints.map { converter.toOffset(it) },
                            pointMode = PointMode.Points,
                            color = Color.Red,
                            strokeWidth = 2F,
                            cap = StrokeCap.Round
                        )
                        drawPoints( // aroundPoints
                            points = displayedAStarPoints.map { converter.toOffset(it) },
                            pointMode = PointMode.Points,
                            color = Color.Magenta,
                            strokeWidth = 5F,
                            cap = StrokeCap.Round
                        )
                        drawPoints( // foodPoints normally also non nav mesh points avalaible
                            points = foodPointListExample.map { converter.toOffset(it) },
                            pointMode = PointMode.Points,
                            color = Color.Cyan,
                            strokeWidth = 8F,
                            cap = StrokeCap.Round
                        )
                        drawPoints( // foodNearestNavMeshPoints
                            points = exampleStops.map { converter.toOffset(it) },
                            pointMode = PointMode.Points,
                            color = Color.Yellow,
                            strokeWidth = 8F,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }

                // drawing additional

            @Composable fun CornersLayer(zIndex: Float) {
                LaunchedEffect(globalState.supermarket) {
                    if (currentSubject == Subject.Supermarket) {
                        if (editMode == EditMode.Tap_corner_points || editMode == EditMode.Relocate) {
                            corners = globalState.supermarket.polygon.points
//                        else if (currentSubject == Subject.Shelves) {
//                            if (shelveIndex != -1) {
//                                globalState.shelves[shelveIndex].polygon.points
//                            } else listOf()
//                        } else listOf()
                        }
                    }
                }
                Canvas(modifier = Modifier.fillMaxSize().zIndex(zIndex)) {
                    corners.forEach { point ->
                        drawCircle(color = Color.Black, radius = 5.dp.toPx(), center = converter.toOffset(point))
                    }
                    if (corners.size > 1) {
                        for (i in 1..<corners.size) {
                            val start = converter.toOffset(corners[i - 1])
                            val end = converter.toOffset(corners[i])
                            drawLine(color = Color.Black, start, end)
                        }
                    }
                    if (connectLastAndFirst && corners.isNotEmpty()) {
                        drawLine(
                            color = Color.Black,
                            converter.toOffset(corners[corners.size - 1]),
                            converter.toOffset(corners[0])
                        )
                    }
                }
            }

            @Composable fun InformationLayer(zIndex: Float) {
                var showInfo by remember { mutableStateOf(false) } // manual setting
                if (showInfo) {
                    Box(Modifier.zIndex(zIndex)) {
                        if (currentSubject != Subject.Shelves) {
                            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start) {
                                Text("state.touchPoint.x " + globalState.touchPoint.x)
                                Text("state.touchPoint.y " + globalState.touchPoint.y)
                            }
                        }
                        if (currentSubject == Subject.Supermarket) {
                            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.End) {
                                Text("smPoints")
                                globalState.supermarket.polygon.points.forEach { Text(it.toString()) }
                            }
                        } else if (currentSubject == Subject.Shelves) {
                            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start) {
                                Text(globalState.shelves.size.toString())
                                if (globalState.shelves.size == 1) Text(globalState.shelves[0].polygon.points.toString())
                                globalState.shelves.forEach { shelve -> Text(shelve.polygon.points.toString()) }
                                Text("")

                            }
                        }
                        Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.Start) {
                            Text("currentSubject $currentSubject")
                            Text("supermarketColor " + supermarketColor)
                            Text("EditMode " + editMode.toString())
                            Text("selectedSupermarket " + globalState.supermarket.nameStreetNr())
                        }
                        Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.End) {
                            layerOrder.forEach { Text(it.toString()) }
                            Text("")
                        }
                    }
                } else { Box(Modifier.fillMaxSize()) {} }
            }

            @Composable fun SupermarketList(zIndex: Float) {
                val supermarkets = getAllSupermarkets(globalState.user.username).value

                Column(
                    Modifier
                        .fillMaxSize()
                        .zIndex(zIndex)
                        .verticalScroll(rememberScrollState())
                        .background(ProjectColor.lightblue)
                        .padding(10.dp)
                ) {
                    Box(
                        Modifier.fillMaxWidth().height(50.dp)
                            .border(1.dp, Color.White, RoundedCornerShape(5.dp)),
                        contentAlignment = Alignment.Center
                    ) { Text("Please select a supermarket!", color = Color.White) }
                    Column(Modifier.fillMaxWidth().padding(5.dp)) {
                        if (globalState.user.username.isNotEmpty()) {
                            supermarkets.forEach { sm: Supermarket ->
                                BlueFullSizeWidthButtonWithText(sm.nameStreetNr(),
                                    {
                                        setCurrentSupermarketInDataStorage(globalState.user, sm)
                                        val newShelves = getAllShelvesFromDataStorage(
                                            globalState.user,
                                            sm
                                        )
                                        val startAndEndPosition = getStartAndEndPositionFromDataStorage(sm).value

                                        globalStore.update { it.copy(
                                            supermarket = sm,
                                            shelves = newShelves,
                                        ) }
                                        startPoint = startAndEndPosition.start
                                        endPoint = startAndEndPosition.end
                                        editMode = EditMode.Off
                                        if (sm.polygon.isPresent()) supermarketColor = ProjectColor.blue
                                                    else supermarketColor = Color.Transparent
                                        showSupermarketList = false
                                    })
                            }
                        }
                    }
                }
            }

                // drawing touch

            @Composable fun SupermarketTouchLayer(zIndex: Float) {
                var dragStart by remember { mutableStateOf(Offset(0f, 0f)) }
                var indexToChange by remember { mutableStateOf(-1) }
                var changingAllowed by remember { mutableStateOf(false) }

                // isOnCorner: is a list because multiple cornerPoints could be in range of the touchpoint
                // if they are close to each other enough
                var isOnCorner by remember { mutableStateOf(listOf<Offset>()) }

                var relocateCornerOffsets by remember { mutableStateOf(listOf<Offset>()) }

                LaunchedEffect(editMode) {
                    if (currentSubject == Subject.Supermarket) {
                        if (editMode == EditMode.Relocate) {
                            relocateCornerOffsets = globalState.supermarket.polygon.points
                                .map { converter.toOffset(it) }
                        }
                    }
                }

                LaunchedEffect(relocateCornerOffsets) {
                    if (currentSubject == Subject.Supermarket) {
                        if (relocateCornerOffsets.isNotEmpty() && editMode == EditMode.Relocate) {
                            globalStore.update { it.copy(
                                supermarket = globalState.supermarket.withNewAttribute(
                                    Polygon(
                                        globalState.supermarket.polygon.id,
                                        relocateCornerOffsets.map { offset ->  converter.toPoint(offset) }
                                    ), SupermarketAttribute.Polygon
                                )
                            ) }
                        }
                    }
                }

                if (editMode != EditMode.Relocate) {
                    Box(
                        modifier = Modifier
                            .zIndex(zIndex)
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onTap = { offset ->
                                        globalStore.update { it.copy(
                                            touchPoint = converter.toPoint(offset)
                                        ) }
                                        if (
                                            editMode == EditMode.Tap_corner_points &&
                                            currentSubject == Subject.Supermarket &&
                                            globalState.touchPoint != Point(0.dp, 0.dp)
                                        ) {
                                            globalStore.update { it.copy(
                                                supermarket = globalState.supermarket
                                                    .withAddedPoint(converter.toPoint(offset))
                                            ) }
                                        }
                                    }
                                )
                            },
                        contentAlignment = Alignment.CenterStart
                    ) {}
                } else if (editMode == EditMode.Relocate) {
                    Box(
                        Modifier
                            .zIndex(zIndex)
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectDragGestures(
                                    onDragStart = { offset: Offset ->
                                        changingAllowed = false
                                        isOnCorner = listOf()
                                        isOnCorner = someOfTheCornerIsTapped(offset, relocateCornerOffsets)

                                    },
                                    onDrag = { change: PointerInputChange, dragAmount: Offset ->
                                        change.consume()
                                        globalStore.update { it.copy(touchPoint = converter.toPoint(change.position)) }
                                        if (isOnCorner.isNotEmpty()) {
                                            val indexFound = relocateCornerOffsets.indexOf(isOnCorner[0])
                                            if (indexFound > -1) {
                                                indexToChange = indexFound
                                                changingAllowed = true
                                            }
                                            if (indexToChange != -1) changingAllowed = true
                                            if (changingAllowed && isOnCorner.isNotEmpty()) {
                                                val newOffsets = relocateCornerOffsets.toMutableList().apply {
                                                    set(indexToChange, change.position)
                                                }
                                                relocateCornerOffsets = newOffsets
                                            }
                                        } else if (isOnCorner.isEmpty()) { // to move entire polygon
                                            val newOffsets = globalState.supermarket.polygon.points.map { converter.toOffset(it) + dragAmount }
                                            if (newOffsets.isNotEmpty()) {
                                                val newPath = Path().apply {
                                                    moveTo(newOffsets.first().x, newOffsets.first().y)
                                                    newOffsets.drop(1).forEach { offset ->
                                                        lineTo(offset.x, offset.y)
                                                    }
                                                    close()
                                                }
                                                val touchPath = Path().apply {
                                                    addOval(Rect(
                                                            center = change.position,
                                                            radius = .5f
                                                    ))
                                                }
                                                val differencePath = Path.combine(
                                                    operation = PathOperation.Difference,
                                                    touchPath,
                                                    newPath
                                                )
                                                if (differencePath.isEmpty) {
                                                    relocateCornerOffsets = globalState.supermarket.polygon.points.map { converter.toOffset(it) + dragAmount }
                                                }
                                            }
                                        }
//                                        else pln("Something went wrong! TouchLayer onDrag", ansi.RED)
                                    },
                                    onDragEnd = {
                                        changingAllowed = false
                                        isOnCorner = listOf<Offset>()
                                        dragStart = Offset(0f, 0f)
                                    },
                                )
                            },
                        contentAlignment = Alignment.CenterStart
                    ) {}
                }
            }

            @Composable fun ShelvesTouchLayer(zIndex: Float) {
                var dragStart by remember { mutableStateOf(Offset(0f, 0f)) }
                var indexToChange by remember { mutableStateOf(-1) }
                var changingAllowed by remember { mutableStateOf(false) }

                // isOnCorner: is a list because multiple cornerPoints could be in range of the touchpoint
                // if they are close to each other enough
                var isOnCorner by remember { mutableStateOf(listOf<Offset>()) }

                LaunchedEffect(editMode) {
                    relocateCornerOffsets = if (
                            editMode == EditMode.Relocate &&
                            globalState.shelves.isNotEmpty()
                        )
                        getShelveByUuid(selectedShelveUuid).polygon.points.map { converter.toOffset(it) }
                    else listOf()
                }

                LaunchedEffect(relocateCornerOffsets) {
                    if (
                        relocateCornerOffsets.isNotEmpty() &&
                        editMode == EditMode.Relocate &&
                        globalState.shelves.size > 0
                    ) changePointsOfShelveInShelveList(selectedShelveUuid, relocateCornerOffsets.map { offset ->  converter.toPoint(offset) })
                }

                if (editMode == EditMode.Tap_corner_points) {
                    Box(modifier = Modifier.zIndex(zIndex).fillMaxSize()
                            .pointerInput(Unit) { detectTapGestures(onTap = { offset ->
                                corners = corners.toMutableList().apply { add(converter.toPoint(offset)) }
                            }) },
                    ) {}
                } else if (editMode == EditMode.Off || editMode == EditMode.Active) {
                    Box(modifier = Modifier.zIndex(zIndex).fillMaxSize()) {}
                } else if (editMode == EditMode.Relocate) {
                    Box(
                        Modifier
                            .zIndex(zIndex)
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectDragGestures(
                                    onDragStart = { offset: Offset ->
                                        changingAllowed = false
                                        isOnCorner = listOf()
                                        isOnCorner = someOfTheCornerIsTapped(offset, relocateCornerOffsets)
                                    },
                                    onDrag = { change: PointerInputChange, dragAmount: Offset ->
                                        change.consume()
                                        globalStore.update { it.copy(touchPoint = converter.toPoint(change.position)) }
                                        if (isOnCorner.isNotEmpty()) {
                                            val indexFound = relocateCornerOffsets.indexOf(isOnCorner[0])
                                            if (indexFound > -1) {
                                                indexToChange = indexFound
                                                changingAllowed = true
                                            }
                                            if (indexToChange != -1) changingAllowed = true
                                            if (changingAllowed && isOnCorner.isNotEmpty()) {
                                                val newOffsets = relocateCornerOffsets.toMutableList().apply {
                                                    set(indexToChange, change.position)
                                                }
                                                relocateCornerOffsets = newOffsets
                                            }
                                        } else if (isOnCorner.isEmpty()) { // to move entire polygon
                                            val newOffsets = getShelveByUuid(selectedShelveUuid).polygon.points.map { converter.toOffset(it) + dragAmount }
                                            if (newOffsets.isNotEmpty()) {
                                                val newPath = Path().apply {
                                                    moveTo(newOffsets.first().x, newOffsets.first().y)
                                                    newOffsets.drop(1).forEach { offset ->
                                                        lineTo(offset.x, offset.y)
                                                    }
                                                    close()
                                                }
                                                val touchPath = Path().apply {
                                                    addOval(Rect(
                                                        center = change.position,
                                                        radius = .5f
                                                    ))
                                                }
                                                val differencePath = Path.combine(
                                                    operation = PathOperation.Difference,
                                                    touchPath,
                                                    newPath
                                                )
                                                if (differencePath.isEmpty) {
                                                    relocateCornerOffsets = getShelveByUuid(selectedShelveUuid).polygon.points.map { converter.toOffset(it) + dragAmount }
                                                }
                                            }
                                        }
//                                        else pln("Something went wrong! TouchLayer onDrag", ansi.RED)
                                    },
                                    onDragEnd = {
                                        changingAllowed = false
                                        isOnCorner = listOf<Offset>()
                                        dragStart = Offset(0f, 0f)
                                    },
                                )
                            }
                    )
                }
            }

            @Composable fun AZTouchLayer(zIndex: Float) {

                Box(
                    modifier = Modifier
                        .zIndex(zIndex)
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onTap = { offset ->
                                    globalStore.update { it.copy(
                                        touchPoint = converter.toPoint(offset)
                                    ) }
                                    if (currentSubject == Subject.A_Z) {
                                        if (selectedPosition == AZPosition.A_letter) { startPoint = converter.toPoint(offset) }
                                        if (selectedPosition == AZPosition.Z_letter) { endPoint = converter.toPoint(offset) }
                                    }
                                }
                            )
                        },
                    contentAlignment = Alignment.CenterStart
                ) { Text("AZTouchLayer") }
            }

                // bottom navigation action bars

            @Composable fun SupermarketActionBar() {
                Row(
                    modifier = Modifier.fillMaxSize().background(ProjectColor.blue),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceAround
                ) {
                    supermarketActionButtons.forEach { button ->
                        NavButtonImgVec(
                            when (button) {
                                ActionButton.Save -> SaveIcon
                                ActionButton.Next -> MaterialSymbolsNavigateNext
                                ActionButton.Reset -> RadixReset
                                ActionButton.Add -> LucidePlus
                                ActionButton.Cancel -> MaterialIconsClose
                                else -> SquareF
                            },
                            when (button) {
                                ActionButton.Save -> ActionButton.Save.toString()
                                ActionButton.Next -> ActionButton.Next.toString()
                                ActionButton.Reset -> ActionButton.Reset.toString()
                                ActionButton.Add -> ActionButton.Add.toString()
                                ActionButton.Cancel -> ActionButton.Cancel.toString()
                                else -> "error"
                            },
                            {
                                when (button) {
                                    ActionButton.Save -> {
                                        val saveResult = saveSupermarketPolygon(
                                            globalState.user,
                                            globalState.supermarket,
                                            globalState.supermarket.polygon
                                        )
                                        corners = listOf()
                                        supermarketActionButtons = listOf()
                                        editMode = EditMode.Off
                                        connectLastAndFirst = false
                                        supermarketColor = ProjectColor.blue
                                        availableSubjects = listOf(Subject.Supermarket, Subject.Shelves, Subject.A_Z)
                                        currentSubject = Subject.None
                                    }
                                    ActionButton.Next -> {
                                        supermarketOffsets = globalState.supermarket.polygon.points
                                            .map { converter.toOffset(it) }
                                        supermarketActionButtons = listOf(ActionButton.Reset, ActionButton.Save)
                                        editMode = EditMode.Relocate
                                        connectLastAndFirst = true
                                        supermarketColor = ProjectColor.silver
                                    }
                                    ActionButton.Reset -> {
                                        globalStore.update { it.copy(
                                            supermarket = globalState.supermarket
                                                .withNewPoints(listOf())
                                        ) }
                                        corners = listOf()
                                        supermarketActionButtons = listOf(ActionButton.Reset, ActionButton.Next)
                                        editMode = EditMode.Tap_corner_points
                                        connectLastAndFirst = false
                                        supermarketColor = Color.Transparent
                                    }
                                    else -> {}
                                }
                            }
                        )
                    }
                }
            }

            @Composable fun ShelvesActionBar() {
                Row(
                    modifier = Modifier.fillMaxSize().background(ProjectColor.blue),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceAround
                ) {
                    shelvesActionButtons.forEach { button ->
                        NavButtonImgVec(
                            when (button) {
                                ActionButton.Save -> SaveIcon
                                ActionButton.Next -> MaterialSymbolsNavigateNext
                                ActionButton.Reset -> RadixReset
                                ActionButton.Add -> LucidePlus
                                else -> SquareF
                            },
                            when (button) {
                                ActionButton.Save -> ActionButton.Save.toString()
                                ActionButton.Next -> ActionButton.Next.toString()
                                ActionButton.Reset -> ActionButton.Reset.toString()
                                ActionButton.Add -> ActionButton.Add.toString()
                                else -> "error"
                            },
                            {
                                when (button) {
                                    ActionButton.Save -> {
                                        val newShelveForDataStorage = getShelveByUuid(selectedShelveUuid)
                                        newShelveForDataStorage.copy(color = ProjectColor.darkBlue)
                                        globalStore.update { it.copy( shelves = globalState.shelves.toMutableList()
                                            .apply { set((globalState.shelves.size - 1),
                                                globalState.shelves[globalState.shelves.size - 1]
                                                    .copy(color = ProjectColor.blue)) }) }
                                        addShelveToDataStorage(
                                            globalState.user, globalState.supermarket, newShelveForDataStorage)
                                        val newShelves = getAllShelvesFromDataStorage(
                                            globalState.user, globalState.supermarket)
                                        globalStore.update { it.copy(shelves = newShelves) }
                                        editMode = EditMode.Active
                                        shelvesActionButtons = listOf(ActionButton.Add)
                                        connectLastAndFirst = false
                                        corners = listOf()
                                        selectedShelveUuid = getEmptyUuidValue()
                                    }
                                    ActionButton.Next -> {
                                        val newShelve = Shelve(Uuid.random(),
                                            Polygon(Uuid.random(), corners), ProjectColor.silver)
                                        globalStore.update { it.copy(shelves = globalState.shelves.toMutableList()
                                            .apply { add(newShelve) }) }
                                        selectedShelveUuid = newShelve.id
                                        editMode = EditMode.Relocate
                                        shelvesActionButtons = listOf(ActionButton.Reset, ActionButton.Save)
                                        connectLastAndFirst = true
                                    }
                                    ActionButton.Reset -> {
                                        editMode = EditMode.Tap_corner_points
                                        shelvesActionButtons = listOf(ActionButton.Reset, ActionButton.Next)
                                        val allShelves = getAllShelvesFromDataStorage(globalState.user, globalState.supermarket)
                                        globalStore.update { it.copy(shelves = allShelves) }
                                        selectedShelveUuid = getEmptyUuidValue()
                                    }
                                    ActionButton.Add -> {
                                        editMode = EditMode.Tap_corner_points
                                        shelvesActionButtons = listOf(ActionButton.Reset, ActionButton.Next)
                                        connectLastAndFirst = false
                                    }
                                    else -> {}
                                }
                            }
                        )
                    }
                }
            }

            @Composable fun A_ZActionBar() {
                Row(
                    modifier = Modifier.fillMaxSize().background(ProjectColor.blue),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceAround
                ) {
                    shelvesActionButtons.forEach { button ->
                        NavButtonImgVec(
                            when (button) {
                                ActionButton.A_letter -> CircleA
                                ActionButton.Z_letter -> CircleZ
                                ActionButton.Save -> SaveIcon
                                else -> SquareF
                            },
                            when (button) {
                                ActionButton.A_letter -> "Start"
                                ActionButton.Z_letter -> "End"
                                ActionButton.Save -> ActionButton.Save.toString()
                                else -> "error"
                            },
                            {
                                when (button) {
                                    ActionButton.A_letter -> {
                                        selectedPosition = AZPosition.A_letter
                                    }
                                    ActionButton.Z_letter -> {
                                        selectedPosition = AZPosition.Z_letter
                                    }
                                    ActionButton.Save -> {
                                        saveStartAndEndPosition(startPoint, endPoint)
                                        selectedPosition = AZPosition.None
                                        currentSubject = Subject.None
                                    }
                                    else -> {}
                                }
                            }
                        )
                    }
                }
            }

                // drawing main

            @Composable fun displayLayers(layerOrder: List<Layer>) {
                var i = 20_000_000f
                fun countDown() { i -= 1_000_000f }
                layerOrder.forEach { layer ->
                    when (layer) {
                        Layer.Touch -> { SupermarketTouchLayer(i) }
                        Layer.SupermarketTouch -> { SupermarketTouchLayer(i) }
                        Layer.ShelvesTouch -> { ShelvesTouchLayer(i) }
                        Layer.A_Z_Touch -> { AZTouchLayer(i) }

                        Layer.Information -> { InformationLayer(i); countDown() }
                        Layer.Corners -> { CornersLayer(i); countDown() }
                        Layer.Supermarket -> { SupermarketLayer(i); countDown() }
                        Layer.Shelves -> { ShelvesLayer(i); countDown() }
                        Layer.A_Z -> { A_ZLayer(i); countDown() }
                        Layer.Foods -> { FoodsLayer(i); countDown() }
                        Layer.DrawGraph -> { DrawGraph(i); countDown() }
                    }
                }
            }

    var slideDownNavigationHeight by remember { mutableStateOf(0.dp) }

            @Composable fun GraphBtn() {
                Box(Modifier
                    .fillMaxWidth()
                    .height(30.dp)
                    .zIndex(21_000_000f)
                    .background(ProjectColor.blue),
                    contentAlignment = Alignment.Center
                ) { NavButtonStr("Create path", {
                        slideDownNavigationHeight = 0.dp
                        createGraph()
                                                }, Color.White) }
            }

    @Composable fun Menu() {
        Column() {
            Row(
                modifier = Modifier
                    .zIndex(40_000_000_000F)
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(ProjectColor.blue),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavButtonImgVec(HamburgerIcon, "Menu", {
                    slideDownNavigationHeight = if (slideDownNavigationHeight == 0.dp) 120.dp else 0.dp
                })
                NavButtonImgVec(StoreIcon, "Stores", {
                    rootComponent.navigate(MainScreen.supermarketList)
                })
            }
            Column(
                modifier = Modifier
                    .zIndex(30_000_000_000F)
                    .height(slideDownNavigationHeight)
            ) {
//                SelectAndPrimaryMode()
                SelectSubject()
                GraphBtn()
                Box(Modifier.height(0.dp).fillMaxWidth().background(ProjectColor.blue)) // as SelectShape
            }
        }

    }

            @Composable fun DrawBody() {

                Column(Modifier.fillMaxWidth()) {
                    // TopNav --------------------------------------------------------
                    Menu()

                    // Body ----------------------------------------------------------
                    Box(Modifier.weight(1f)) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            displayLayers(layerOrder)
                        }
                    }

                    // SubBottomNav --------------------------------------------------
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(30.dp)
                            .background(ProjectColor.blue),
                        contentAlignment = Alignment.Center
                    ) { Text(bottomNote, color = Color.White, fontWeight = FontWeight.SemiBold) }

                    if (editMode == EditMode.Off) {
                        Box(Modifier.fillMaxWidth().height(0.dp).background(ProjectColor.blue)) {}
                    } else {
                        Box(Modifier.fillMaxWidth().height(60.dp)) {
                            when (currentSubject) {
                                Subject.Supermarket -> SupermarketActionBar()
                                Subject.Shelves -> ShelvesActionBar()
                                Subject.A_Z -> A_ZActionBar()
                                else -> Box(Modifier.fillMaxWidth().height(60.dp).background(ProjectColor.blue)) {}
                            }
                        }
                    }
                }
            }

//    ---- drawing end ----------------------------------------------------------------------

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        if (showSupermarketList) SupermarketList(2_000_000_000f) else DrawBody() }

}

data class StartAndEndPosition(val start: Point, val end: Point)

enum class AZPosition { A_letter, Z_letter, None }

enum class PrimaryMode { View, Edit }

enum class Subject { None, Supermarket, Shelves, A_Z, Dummy }

enum class Shape { None, Polygon, Square }

enum class EditMode { Off, Active, Tap_corner_points, Relocate }

enum class ActionButton { Save, Next, Reset, Add, Cancel, A_letter, Z_letter }

enum class Layer { SupermarketTouch, ShelvesTouch, A_Z_Touch, Touch, Information, Corners, Supermarket, Shelves, A_Z, Foods, DrawGraph }

enum class SelectedPolygon { None, Supermarket, Shelve }

class WalkWayPoint(val point: Point) { // makes nested point lists possible
    var children: MutableList<WalkWayPoint> = mutableListOf()
}

data class TwoPointDistance(var points: Pair<Point, Point>, var distance: Float)

