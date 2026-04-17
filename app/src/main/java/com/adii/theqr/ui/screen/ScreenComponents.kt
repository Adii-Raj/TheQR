package com.adii.theqr.ui.screen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashlightOff
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.adii.theqr.ML.QrAnalyzer
import com.adii.theqr.Permissions.RequestCameraPermission
import com.adii.theqr.viewmodel.qrScannerViewModel
import com.adii.theqr.viewmodel.qrViewModel

@Composable
fun BottomNavigation(
    viewModel: qrViewModel = viewModel()
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clickable { viewModel.selectedItem = 1 },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.QrCode,
                contentDescription = "Qr Code"
            )

            Text("Generator")
            Spacer(Modifier.height(10.dp))
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clickable{viewModel.selectedItem = 2},
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.QrCodeScanner,
                contentDescription = "Qr Code Scanner"
            )
            Text("Scanner")
            Spacer(Modifier.height(10.dp))
        }
    }
}


@Composable
fun QrScreen(
    modifier: Modifier = Modifier,
    viewModel: qrViewModel = viewModel()
) {
    var text by remember { mutableStateOf("") }
    val qrBitmap = viewModel.qrBitmap.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        qrBitmap?.let { bitmap ->
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "QR Code",
                modifier = Modifier.size(250.dp)
            )
        }

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter text") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                viewModel.generateQr(text)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Qr")
        }

    }
}

//Qr Scanner code(main scanner code)
@Composable
fun CameraScanner(
    viewModel: qrScannerViewModel
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    var camera: Camera? by remember { mutableStateOf(null) }
    //Torch enabled or not
    var torchEnabled by remember { mutableStateOf(false) }
    //Zoom ratio value stored here
    var zoomRatio by remember { mutableFloatStateOf(1f) }

    //Add this for Zoom Ratio (if not needed then remove it)
    LaunchedEffect(zoomRatio, camera) {
        camera?.let { cam ->
            val zoomState = cam.cameraInfo.zoomState.value
            val minZoom = zoomState?.minZoomRatio ?: 1f
            val maxZoon = zoomState?.maxZoomRatio ?: 1f
            val safeZoom = zoomRatio.coerceIn(minZoom, maxZoon)
            cam.cameraControl.setZoomRatio(safeZoom)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            //First of all we won't need this modifier but we are going to add pointInput which detects pointer change in modifier
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTransformGestures { _, _, zoomchange, _ ->
                        zoomRatio *= zoomchange
                    }
                },

            factory = { ctx ->
                val previewView = PreviewView(ctx)

                val cameraProviderFuture =
                    ProcessCameraProvider.getInstance(ctx)

                cameraProviderFuture.addListener({
                    val cameraProvider = cameraProviderFuture.get()

                    val preview = Preview.Builder().build()
                    preview.setSurfaceProvider(previewView.surfaceProvider)

                    val analyzer = ImageAnalysis.Builder().build()
                    analyzer.setAnalyzer(
                        ContextCompat.getMainExecutor(ctx),
                        QrAnalyzer { result ->
                            viewModel.onQrScanned(result)
                        }
                    )

                    val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA


                    cameraProvider.unbindAll()
                    //Doing this so will help store camera as object
                    camera = cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview,
                        analyzer
                    )
                }, ContextCompat.getMainExecutor(ctx))

                previewView
            }
        )

        //Checking that the device have torch or not
        if (camera?.cameraInfo?.hasFlashUnit() ?: false) {
            //For flash this logic exists
            IconButton(
                onClick = {
                    torchEnabled = !torchEnabled
                    camera?.cameraControl?.enableTorch(torchEnabled)
                },
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopEnd)
            ) {
                Icon(
                    imageVector = if (torchEnabled) {
                        Icons.Filled.FlashlightOn
                    } else {
                        Icons.Filled.FlashlightOff
                    },
                    contentDescription = "Flashlight",
                    tint = Color.White
                )
            }

        }

    }
}

    @Composable
    fun QrScannerScreen(
        modifier: Modifier = Modifier,
        viewModel: qrScannerViewModel = viewModel()
    ) {
        val context = LocalContext.current
        val scannedText = viewModel.ScannedText

        val text = viewModel.ScannedText
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            RequestCameraPermission {
                Box(
                    modifier = Modifier
                        .size(300.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .border(
                            width = 4.dp,
                            color = Color.Blue,
                            shape = RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (viewModel.isScanning) {
                        CameraScanner(viewModel)
                    } else {
                        Button(
                            onClick = {
                                viewModel.restartScan()
                            },
                            modifier = Modifier.clip(RoundedCornerShape(8.dp))
                        ) {
                            Text("Scan Again")
                        }
                    }
                }
            }
            Text(
                text = "Scanned Result: ",
                fontWeight = FontWeight.Bold
            )
            Text(text = text)

            //Copy to clipboard button
            if (scannedText.isNotBlank() ) {
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    val clipboard = context.getSystemService(
                        Context.CLIPBOARD_SERVICE
                    ) as ClipboardManager

                    val clip = ClipData.newPlainText(
                        "Qr Code: ",
                        scannedText
                    )
                    clipboard.setPrimaryClip(clip)

                    Toast.makeText(
                        context,
                        "Copied to clipboard",
                        Toast.LENGTH_SHORT
                    ).show()
                }) {
                    Text("Copy to Clipboardz")
                }
            }
        }
    }