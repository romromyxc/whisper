package com.whisper.app.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import com.whisper.app.ui.theme.*
import java.io.File
import java.io.FileOutputStream

@Composable
fun AadhaarMaskerDialog(
    imageUri: Uri,
    onDismiss: () -> Unit,
    onMaskedSaved: (Uri) -> Unit
) {
    val context = LocalContext.current
    val originalBitmap = remember(imageUri) {
        context.contentResolver.openInputStream(imageUri)?.use {
            BitmapFactory.decodeStream(it)
        }
    }

    // Normalized box coordinates (0f..1f) defaulted to bottom-center where 12-digit Aadhaar number sits
    var boxLeft by remember { mutableFloatStateOf(0.22f) }
    var boxTop by remember { mutableFloatStateOf(0.72f) }
    var boxWidth by remember { mutableFloatStateOf(0.56f) }
    var boxHeight by remember { mutableFloatStateOf(0.14f) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = WarmCreamBg,
        title = {
            Column {
                Text(
                    "Hide Aadhaar ID Number",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = EspressoInk
                )
                Text(
                    "Drag the dark shield over your 12-digit Aadhaar number. Keep Name, Photo, DOB & Address visible.",
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = TaupeMuted
                )
            }
        },
        text = {
            if (originalBitmap != null) {
                val imgBmp = remember(originalBitmap) { originalBitmap.asImageBitmap() }
                val aspect = originalBitmap.width.toFloat() / originalBitmap.height.toFloat().coerceAtLeast(1f)

                Column {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(aspect.coerceIn(0.6f, 1.8f))
                            .pointerInput(Unit) {
                                detectDragGestures { change, dragAmount ->
                                    change.consume()
                                    val dx = dragAmount.x / size.width
                                    val dy = dragAmount.y / size.height
                                    boxLeft = (boxLeft + dx).coerceIn(0f, 1f - boxWidth)
                                    boxTop = (boxTop + dy).coerceIn(0f, 1f - boxHeight)
                                }
                            }
                    ) {
                        drawImage(
                            image = imgBmp,
                            dstOffset = IntOffset.Zero,
                            dstSize = IntSize(size.width.toInt(), size.height.toInt())
                        )

                        // Privacy shield rectangle
                        drawRect(
                            color = Color(0xFF1E2133),
                            topLeft = Offset(size.width * boxLeft, size.height * boxTop),
                            size = Size(size.width * boxWidth, size.height * boxHeight)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Adjust Shield Width", fontSize = 12.sp, color = TaupeMuted)
                    Slider(
                        value = boxWidth,
                        onValueChange = {
                            boxWidth = it
                            if (boxLeft + boxWidth > 1f) boxLeft = 1f - boxWidth
                        },
                        valueRange = 0.25f..0.90f,
                        colors = SliderDefaults.colors(thumbColor = TerracottaPrimary, activeTrackColor = TerracottaPrimary)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (originalBitmap != null) {
                        val savedUri = saveMaskedBitmap(
                            context,
                            originalBitmap,
                            boxLeft,
                            boxTop,
                            boxWidth,
                            boxHeight
                        )
                        if (savedUri != null) onMaskedSaved(savedUri)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save Masked ID")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = TaupeMuted)
            }
        }
    )
}

private fun saveMaskedBitmap(
    context: Context,
    src: Bitmap,
    left: Float,
    top: Float,
    width: Float,
    height: Float
): Uri? {
    return try {
        val mutable = src.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(mutable)
        val paint = Paint().apply {
            color = android.graphics.Color.parseColor("#1E2133")
            style = Paint.Style.FILL
        }
        val rect = RectF(
            mutable.width * left,
            mutable.height * top,
            mutable.width * (left + width),
            mutable.height * (top + height)
        )
        canvas.drawRoundRect(rect, 12f, 12f, paint)

        val outFile = File(context.cacheDir, "masked_id_${System.currentTimeMillis()}.jpg")
        FileOutputStream(outFile).use { out ->
            mutable.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
    } catch (e: Exception) {
        null
    }
}
