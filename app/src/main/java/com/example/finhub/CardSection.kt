package com.example.finhub

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.finhub.ui.theme.BlueStart
import com.example.finhub.ui.theme.GreenEnd
import com.example.finhub.ui.theme.GreenStart
import com.example.finhub.ui.theme.OrangeStart
import com.example.finhub.ui.theme.PurpleGrey40
import com.example.finhub.ui.theme.PurpleStart


val cards = listOf(
    Card(
        cardType = "Visa",
        cardName = "Sudhir Kumar",
        cardNumber = "1234567890",
        balance = 34.65,
        color = getGradient(PurpleStart, PurpleGrey40)
    ),
    Card(
        cardType = "Rupey",
        cardName = "Sudhir Kumar",
        cardNumber = "1234567890",
        balance = 34.65,
        color = getGradient(GreenStart, GreenEnd)
    ),
    Card(
        cardType = "Mater Card",
        cardName = "Sudhir Kumar",
        cardNumber = "1234567890",
        balance = 34.65,
        color = getGradient(GreenStart, GreenEnd)
    ),
    Card(
        cardType = "Visa",
        cardName = "Sudhir Kumar",
        cardNumber = "1234567890",
        balance = 34.65,
        color = getGradient(PurpleStart, PurpleGrey40)
    ),
)

fun getGradient(
    startColor: Color,
    endColor: Color,
): Brush{
    return Brush.horizontalGradient(
        colors = listOf(startColor, endColor)
    )
}

@Composable
fun CardSection(){
    LazyRow() {
        items(cards.size){ index ->
            CardItems(index, card = cards)
        }
    }
}

@Composable
fun CardItems(index: Int){
    val card = cards[index]
}