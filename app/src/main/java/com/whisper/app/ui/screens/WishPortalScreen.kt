package com.whisper.app.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.whisper.app.model.CustomDetail
import com.whisper.app.model.SavedWish
import com.whisper.app.model.WishConfig
import com.whisper.app.ui.theme.*
import java.net.URLEncoder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishPortalScreen(
    initialWishText: String,
    onBack: () -> Unit,
    onWishSubmitted: (SavedWish) -> Unit
) {
    val context = LocalContext.current

    var wishStatement by remember { mutableStateOf(initialWishText) }
    var senderName by remember { mutableStateOf("") }
    var senderPhone by remember { mutableStateOf("") }
    var senderEmail by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var workMode by remember { mutableStateOf("Local") } // Local, Remote, Outside / Anywhere
    var qualification by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var expectations by remember { mutableStateOf("") }

    val customDetails = remember { mutableStateListOf<CustomDetail>() }
    val selectedPhotos = remember { mutableStateListOf<Uri>() }
    var rawAadhaarUri by remember { mutableStateOf<Uri?>(null) }
    var maskedAadhaarUri by remember { mutableStateOf<Uri?>(null) }

    // Detect if emotional/companionship wish so fields feel gentle and relevant
    val isEmotionalWish = remember(wishStatement) {
        val lower = wishStatement.lowercase()
        lower.contains("lonely") || lower.contains("depression") ||
            lower.contains("depressed") || lower.contains("talk") || lower.contains("coffee")
    }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        uris.take(4).forEach { uri ->
            if (selectedPhotos.size < 4 && !selectedPhotos.contains(uri)) {
                selectedPhotos.add(uri)
            }
        }
    }

    val aadhaarPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) rawAadhaarUri = uri
    }

    val quickChips = listOf(
        "I wish to find a job as a ",
        "I wish to hire staff for ",
        "I wish to be an Actor",
        "I wish to find a Groom / Bride",
        "I wish to find a Business Partner",
        "I am feeling lonely, I want to talk someone",
        "I am in depression, I want to meet for a coffee"
    )

    Scaffold(
        containerColor = WarmCreamBg,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Create Your Wish",
                        font
