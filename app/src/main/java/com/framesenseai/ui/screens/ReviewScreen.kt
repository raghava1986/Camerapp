package com.framesenseai.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.framesenseai.model.PhotoCritique

@Composable
fun ReviewScreen(imageUri: String, onRetake: () -> Unit, onSave: () -> Unit) {
    val critique = PhotoCritique(
        score = 82,
        goodPoints = listOf("Clear subject", "Nice framing"),
        corrections = listOf(
            "Increase brightness slightly",
            "Crop top empty space",
            "Reduce background distractions"
        ),
        editingSuggestions = listOf("Exposure +0.3", "Contrast +0.2", "Warmth +0.1", "Sharpness +0.2")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        AsyncImage(
            model = Uri.parse(imageUri),
            contentDescription = "Captured photo",
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Score: ${critique.score}/100")
                Text("Good:")
                critique.goodPoints.forEach { Text("- $it") }
                Text("Corrections:")
                critique.corrections.forEachIndexed { index, point -> Text("${index + 1}. $point") }
                Text("Editing suggestions:")
                critique.editingSuggestions.forEach { Text("- $it") }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Button(onClick = onRetake, modifier = Modifier.fillMaxWidth()) { Text("Retake") }
        Button(onClick = onSave, modifier = Modifier.fillMaxWidth()) { Text("Save") }
    }
}
