package com.example.diceroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.diceroller.ui.theme.DiceRollerTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            DiceRollerTheme {
                DiceRollerApp()
//            }
        }
    }
}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier= Modifier
    .fillMaxSize()
    .wrapContentSize(align = Alignment.Center)){

    Column(modifier=modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        var res by remember { mutableStateOf(1) }
        println(res);
        val imageResource = when (res) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
        Image(
            painter = painterResource(imageResource),
            contentDescription = "1"
        )
        Button(onClick = { res=(1..6).random()}) {
            Text(
                text= stringResource(R.string.roll)
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun DiceRollerApp() {
   DiceWithButtonAndImage()
}