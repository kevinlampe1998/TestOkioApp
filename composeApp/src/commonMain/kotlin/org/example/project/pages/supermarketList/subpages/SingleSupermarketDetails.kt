package org.example.project.pages.supermarketList.subpages

import MaterialIconsArrowBackIos
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.project.colors.ProjectColor
import org.example.project.types.supermarket.Supermarket
import org.example.project.utils.ui.BlueFullSizeWidthButtonWithImageVector
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
@Composable
fun SingleSupermarketDetails(supermarket: Supermarket, back: () -> Unit) {

    @Composable
    fun Detail(key: String, value: String) {
        Column(
            Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(2.dp)
                .border(1.dp, Color(0xFF007ca3))
        ) {
            Text(key, fontWeight = FontWeight.Bold, modifier = Modifier.padding(2.dp))
            Text(value, modifier = Modifier.padding(2.dp))
        }
    }

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.background(ProjectColor.blue).height(30.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.Center,
                modifier = Modifier.width(50.dp).height(30.dp)
            ) {
                BlueFullSizeWidthButtonWithImageVector(MaterialIconsArrowBackIos, { back() })
            }
        }
        Column() {
            Detail("id", supermarket.id.toString())
            Detail("name", supermarket.name)
            Detail("polygon", supermarket.polygon.toString())
            Detail("street", supermarket.street)
            Detail("streetNumber", supermarket.streetNumber)
            Detail("city", supermarket.city)
            Detail("postalCode", supermarket.postalCode)
            Detail("note", supermarket.note)
        }
    }


}








