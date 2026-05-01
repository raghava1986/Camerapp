package com.framesenseai.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.framesenseai.analyzer.MockTipEngine
import com.framesenseai.camera.CameraController
import com.framesenseai.model.CoachMode
import com.framesenseai.ui.components.GridOverlay
import com.framesenseai.ui.components.TipCard
import kotlinx.coroutines.delay

@Composable
fun CameraCoachScreen(mode: CoachMode, onBack: () -> Unit, onCaptured: (String) -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val tipEngine = remember { MockTipEngine() }
    var tipText by remember { mutableStateOf("Center your subject") }
    var hasPermission by remember { mutableStateOf(false) }
    var permissionAsked by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        permissionAsked = true
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    LaunchedEffect(mode, hasPermission) {
        if (hasPermission) {
            while (true) {
                tipText = tipEngine.getNextTip(mode).message
                delay(1000)
            }
        }
    }

    if (!hasPermission) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Camera permission is required for live coaching.")
            if (permissionAsked) {
                Button(onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) }, modifier = Modifier.padding(top = 12.dp)) {
                    Text("Grant permission")
                }
            }
            Button(onClick = onBack, modifier = Modifier.padding(top = 12.dp)) { Text("Back") }
        }
        return
    }

    val previewView = remember { PreviewView(context) }
    val cameraController = remember { CameraController(context, lifecycleOwner, previewView) }
    LaunchedEffect(Unit) { cameraController.startCamera() }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(factory = { previewView }, modifier = Modifier.fillMaxSize())
        GridOverlay(modifier = Modifier.fillMaxSize())

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Text(
                    text = if (mode == CoachMode.NORMAL) "Mode: Normal" else "Mode: Trick Shot",
                    color = Color.White,
                    modifier = Modifier
                        .background(Color.Black.copy(alpha = 0.5f))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))
            TipCard(message = tipText, modifier = Modifier.padding(bottom = 12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { cameraController.switchCamera() }) {
                    Icon(Icons.Default.Cameraswitch, contentDescription = "Switch camera", tint = Color.White)
                }
                IconButton(
                    onClick = {
                        cameraController.capturePhoto(
                            executor = ContextCompat.getMainExecutor(context),
                            onImageCaptured = { onCaptured(it.toString()) },
                            onError = {}
                        )
                    },
                    modifier = Modifier.size(74.dp)
                ) {
                    Icon(Icons.Default.RadioButtonUnchecked, contentDescription = "Capture", tint = Color.White, modifier = Modifier.size(72.dp))
                }
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.size(48.dp))
            }
        }
    }
}
