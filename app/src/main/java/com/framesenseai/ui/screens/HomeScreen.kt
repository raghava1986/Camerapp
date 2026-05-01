package com.framesenseai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.framesenseai.model.CoachMode

@Composable
fun HomeScreen(onStart: (CoachMode) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("FrameSense AI", fontSize = 32.sp)
        Text("Your AI photographer before you click.", modifier = Modifier.padding(top = 8.dp, bottom = 24.dp))
        Button(onClick = { onStart(CoachMode.NORMAL) }) { Text("Start Photo Coach") }
        Button(onClick = { onStart(CoachMode.TRICK) }, modifier = Modifier.padding(top = 12.dp)) { Text("Try Trick Shot") }
    }
}
