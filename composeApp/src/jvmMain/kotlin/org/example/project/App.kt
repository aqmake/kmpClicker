package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.concurrent.thread

val initTime = 600

@Composable
@Preview
fun App() {

    var isGameRunning by remember { mutableStateOf(false) }

    var time by remember { mutableStateOf(initTime) }

    var currentButtonActive by remember { mutableStateOf((0..1).random()) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = if(isGameRunning == false){
                "Start"
            }else{
                "0,$time"
            },
            fontSize = 30.sp,
            fontWeight = FontWeight.W500,
            modifier = Modifier.clickable{
                isGameRunning = true

                thread {
                    while (time > 0){
                        Thread.sleep(1)
                        time--
                    }
                }
            }
        )
        Row {
            Button(
                onClick = {
                    if (currentButtonActive == 1){
                        time = initTime
                        currentButtonActive = (0..1).random()
                    }
                },
                modifier = Modifier
                    .size(300.dp)
                    .background(
                        color = if(currentButtonActive == 1 && isGameRunning)
                        Color.Red else Color.White
                    )
            ) {

            }
            Button(
                onClick = {
                    if (currentButtonActive == 0){
                        time = initTime
                        currentButtonActive = (0..1).random()
                    }
                },
                modifier = Modifier
                    .size(300.dp)
                    .background(
                        color = if(currentButtonActive == 0 && isGameRunning)
                            Color.Red else Color.White
                    )
            ) {

            }
        }
    }
}
