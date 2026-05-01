package com.framesenseai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun GridOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val oneThirdW = size.width / 3f
        val twoThirdW = oneThirdW * 2f
        val oneThirdH = size.height / 3f
        val twoThirdH = oneThirdH * 2f
        val lineColor = Color.White.copy(alpha = 0.45f)

        drawLine(lineColor, start = androidx.compose.ui.geometry.Offset(oneThirdW, 0f), end = androidx.compose.ui.geometry.Offset(oneThirdW, size.height))
        drawLine(lineColor, start = androidx.compose.ui.geometry.Offset(twoThirdW, 0f), end = androidx.compose.ui.geometry.Offset(twoThirdW, size.height))
        drawLine(lineColor, start = androidx.compose.ui.geometry.Offset(0f, oneThirdH), end = androidx.compose.ui.geometry.Offset(size.width, oneThirdH))
        drawLine(lineColor, start = androidx.compose.ui.geometry.Offset(0f, twoThirdH), end = androidx.compose.ui.geometry.Offset(size.width, twoThirdH))
    }
}
