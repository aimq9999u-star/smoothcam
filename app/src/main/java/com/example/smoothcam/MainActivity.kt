package com.example.smoothcam

import android.Manifest
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Root() } }
    }
}

@Composable
fun Root() {
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        RecordScreen()
    }
}

/** Modul B: preview + tombol rekam dengan stabilisasi bawaan CameraX. */
@Composable
fun RecordScreen() {
    val context = LocalContext.current
    val owner = LocalLifecycleOwner.current
    val recorder = remember { CameraRecorder(context) }
    var granted by remember { mutableStateOf(false) }
    var recording by remember { mutableStateOf(false) }

    val permissions = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        granted = it.values.all { ok -> ok }
        if (!granted) Toast.makeText(context, "Izin kamera & mikrofon dibutuhkan", Toast.LENGTH_SHORT).show()
    }
    LaunchedEffect(Unit) {
        permissions.launch(arrayOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO))
    }

    if (granted) {
        Box(Modifier.fillMaxSize()) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx -> PreviewView(ctx).also { recorder.bind(owner, it) } }
            )
            Button(
                onClick = { recorder.toggle { recording = it } },
                modifier = Modifier.align(androidx.compose.ui.Alignment.BottomCenter).padding(32.dp)
            ) { Text(if (recording) "Stop" else "Rekam") }
        }
    }
}
