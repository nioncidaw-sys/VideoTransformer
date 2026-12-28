
package com.videotransformer.app

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.Effects
import androidx.media3.transformer.Transformer
import androidx.media3.effect.ScaleAndRotateTransformation
import java.io.File

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VideoApp()
        }
    }

    @Composable
    fun VideoApp() {
        var videoUri by remember { mutableStateOf<Uri?>(null) }
        var status by remember { mutableStateOf("اختر فيديو للبدء") }
        var processing by remember { mutableStateOf(false) }

        val picker = rememberLauncherForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri ->
            videoUri = uri
            if (uri != null) {
                status = "تم اختيار الفيديو بنجاح"
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "مغير خصائص الفيديو",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = { picker.launch("video/*") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("اختيار فيديو")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("التكبير: 108%")
            Text("السرعة: 105%")
            Text("الصيغة: MP4")

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    val uri = videoUri
                    if (uri == null) {
                        status = "يرجى اختيار فيديو أولاً"
                    } else {
                        status = "سيتم إعداد المعالجة في الخطوة التالية"
                    }
                },
                enabled = videoUri != null && !processing,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("إنشاء النسخة الجديدة")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(status)
        }
    }
}
