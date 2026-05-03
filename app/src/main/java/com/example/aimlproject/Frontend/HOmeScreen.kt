package com.example.aimlproject.Frontend


import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf

import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aimlproject.Viewmodell.MyViewModel

@Composable
fun Homescreen() {
    var temperature by remember { mutableFloatStateOf(0f) }
    var humidity by remember { mutableFloatStateOf(0f) }
    var hoour by remember { mutableFloatStateOf(0f) }
    val context = LocalContext.current
    val view: MyViewModel = viewModel()

    val result = view.result.collectAsState()



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF7B1FA2),
                        Color(0xFFE91E63)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(30.dp))
            Text(
                "POWER USAGE PREDICTOR",
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
            Spacer(Modifier.height(30.dp))
            val item = listOf(
                "🌡️ Temperature", "💧 Humidity", "⏰ Hour"
            )
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items(item){data->
                    Card(
                        modifier = Modifier
                            .width(160.dp)
                            .fillMaxHeight(0.12f),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFFFFF).copy(alpha = 0.16f)
                        ),
                        shape = RoundedCornerShape(8)
                    ){
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                            Text(
                                "$data  ",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color =   Color.White
                            )

                        }

                    }
                    Spacer(Modifier.width(10.dp))
                }


            }
            Spacer(Modifier.height(30.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.7f),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFFFF)
                ),
                shape = RoundedCornerShape(8)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(5.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Center
                ) {
                    Spacer(Modifier.height(15.dp))
                    Text(
                        "     Temperature: $temperature",
                        fontSize = 18.sp,
                        color = Color(0xFF7B1FA2)
                    )
                    CustomSlider(
                        max = 100f,
                        value = temperature,
                        onValueChange = { temperature = it })
                    Text("     Humidity: $humidity", fontSize = 18.sp, color = Color(0xFF7B1FA2))
                    CustomSlider(
                        max = 100f,
                        value = humidity,
                        onValueChange = { humidity = it })
                    Text("      Hour: $hoour", fontSize = 18.sp, color = Color(0xFF7B1FA2))
                    CustomSlider(
                        max = 24f,
                        value = hoour,
                        onValueChange = { hoour = it })

                    Button(
                        modifier = Modifier
                            .padding(10.dp)
                            .fillMaxWidth(),
                        onClick = {
                            if (temperature == 0f && humidity == 0f) {
                                Toast.makeText(
                                    context,
                                    "Enter Temperature and Humidity",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                view.senddataa(
                                    temp = temperature.toDouble(),
                                    humidity.toDouble(),
                                    hoour.toInt()
                                )
                                Toast.makeText(context, "Value Predicted", Toast.LENGTH_SHORT)
                                    .show()
                            }

                        },
                        shape = RoundedCornerShape(20),
                        colors = ButtonDefaults.textButtonColors(
                            containerColor = Color(0xFF7B1FA2),
                            contentColor = Color.White
                        )
                    ) {
                        Text(" Predict ", fontSize = 15.sp)
                    }
                }


            }
            Spacer(Modifier.height(10.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(12.dp),

                shape = RoundedCornerShape(20.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.15f) // Transparent white
                ),


                ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "⚡ PREDICTED WATTS ",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(30.dp))


                    Text(
                        text = String.format("%.2f W", result.value), fontSize = 30.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )


                }

            }


        }

    }
}


@Composable
fun CustomSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    max: Float
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically
    ) {

        Slider(
            value = value,
            onValueChange = onValueChange,

            valueRange = 0f..max,

            colors = androidx.compose.material3.SliderDefaults.colors(
                thumbColor = Color(0xFFE91E63),
                activeTrackColor = Color(0xFF7B1FA2),
                inactiveTrackColor = Color.LightGray
            ),
            modifier = Modifier.fillMaxWidth(0.75f)
        )
        Spacer(Modifier.width(14.dp))
        TextField(
            value = value.toInt().toString(),
            onValueChange = { text ->

                val number = text.toFloatOrNull()

                if (number != null) {
                    onValueChange(
                        number.coerceIn(0f, max)
                    )
                }
//                 else {
//                    onValueChange(value)
//                }

            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            shape = RoundedCornerShape(20),
            singleLine = true,
            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color(0xFF8B23B7),
                unfocusedContainerColor = Color.LightGray,
                focusedIndicatorColor = Color.White, // Pink
                unfocusedIndicatorColor = Color.White,
                cursorColor = Color(0xFFE91E63),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.Black

            )

        )
    }
}