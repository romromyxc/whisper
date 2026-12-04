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
                        fontWeight = FontWeight.Bold,
                        color = EspressoInk,
                        fontSize = 19.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = EspressoInk)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WarmCreamBg)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Section 1: Core Wish
            Surface(shape = RoundedCornerShape(18.dp), color = WarmSandCard) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "1. What is your wish?",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TerracottaPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = wishStatement,
                        onValueChange = { wishStatement = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        placeholder = {
                            Text(
                                "Write freely... e.g. I wish to find a job as a Flight Attendant, or hire a Driver, or meet someone for a quiet coffee.",
                                fontSize = 13.sp,
                                color = TaupeMuted
                            )
                        },
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(quickChips) { chip ->
                            SuggestionChip(
                                onClick = { wishStatement = chip },
                                label = { Text(chip, fontSize = 12.sp, color = EspressoInk) },
                                colors = SuggestionChipDefaults.suggestionChipColors(containerColor = WarmCreamBg)
                            )
                        }
                    }
                }
            }

            // Section 2: Your Contact & Location
            Surface(shape = RoundedCornerShape(18.dp), color = WarmSandCard) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "2. Where can we reach you privately?",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TerracottaPrimary
                    )
                    OutlinedTextField(
                        value = senderName,
                        onValueChange = { senderName = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Your Full Name *") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = senderPhone,
                        onValueChange = { senderPhone = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("WhatsApp Number * (Updates sent here)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = senderEmail,
                        onValueChange = { senderEmail = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Email (Optional)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = city,
                        onValueChange = { city = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("City / Area (e.g. Siliguri, Darjeeling)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Text("Preference:", fontSize = 13.sp, color = TaupeMuted)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Local", "Remote", "Outside / Anywhere").forEach { mode ->
                            FilterChip(
                                selected = workMode == mode,
                                onClick = { workMode = mode },
                                label = { Text(mode, fontSize = 12.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TerracottaPrimary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // Section 3: Adaptive Details
            Surface(shape = RoundedCornerShape(18.dp), color = WarmSandCard) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (isEmotionalWish) "3. Share what feels comfortable" else "3. Background & Expectations",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TerracottaPrimary
                    )

                    if (!isEmotionalWish) {
                        OutlinedTextField(
                            value = qualification,
                            onValueChange = { qualification = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Qualification / Skills / Business Info") },
                            shape = RoundedCornerShape(12.dp)
                        )
                        OutlinedTextField(
                            value = experience,
                            onValueChange = { experience = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Experience (e.g. 5 Years Housekeeping / Fresher)") },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }

                    OutlinedTextField(
                        value = expectations,
                        onValueChange = { expectations = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        label = {
                            Text(
                                if (isEmotionalWish)
                                    "Preferred time, coffee spot, or how we can support you"
                                else
                                    "Expectations (Salary e.g. 16k-20k, Timings, Partner/Staff criteria)"
                            )
                        },
                        shape = RoundedCornerShape(12.dp)
                    )

                    // Custom user-added fields
                    customDetails.forEachIndexed { idx, detail ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = detail.label,
                                onValueChange = { customDetails[idx] = detail.copy(label = it) },
                                modifier = Modifier.weight(0.42f),
                                label = { Text("Field") },
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp)
                            )
                            OutlinedTextField(
                                value = detail.value,
                                onValueChange = { customDetails[idx] = detail.copy(value = it) },
                                modifier = Modifier.weight(0.58f),
                                label = { Text("Detail") },
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp)
                            )
                        }
                    }

                    TextButton(
                        onClick = { customDetails.add(CustomDetail()) },
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Icon(Icons.Outlined.AddCircleOutline, contentDescription = null, tint = SageSecondary)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "Add Custom Detail (Height, Languages, Budget, etc.)",
                            color = SageSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Section 4: Photos & Masked ID Proof
            Surface(shape = RoundedCornerShape(18.dp), color = WarmSandCard) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "4. Photos & Privacy Verification",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TerracottaPrimary
                    )

                    OutlinedButton(
                        onClick = { photoPicker.launch("image/*") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Outlined.PhotoLibrary, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Add Your Photos (${selectedPhotos.size}/4)")
                    }

                    if (selectedPhotos.isNotEmpty()) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(selectedPhotos) { uri ->
                                AsyncImage(
                                    model = uri,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(72.dp)
                                        .clip(RoundedCornerShape(10.dp)),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { aadhaarPicker.launch("image/*") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Outlined.VerifiedUser, contentDescription = null, tint = SageSecondary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            if (maskedAadhaarUri != null)
                                "Masked Aadhaar Attached (ID Hidden)"
                            else
                                "Attach Aadhaar (Auto-Hide 12-Digit ID)",
                            color = EspressoInk
                        )
                    }

                    Text(
                        text = "For hiring or verification: our built-in shield covers your Aadhaar number so only Name, Photo, DOB & Address are shared.",
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                        color = TaupeMuted
                    )
                }
            }

            // Gentle 24/7 Care Note if emotional wish detected
            if (isEmotionalWish) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFFE9EFE6)
                ) {
                    Text(
                        text = "You are not alone. Alongside whispering your wish here, free 24/7 confidential support in India is also available anytime at Tele-MANAS (14416) or Kiran (1800-599-0019).",
                        modifier = Modifier.padding(14.dp),
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        color = EspressoInk
                    )
                }
            }

            // Submit Buttons
            Button(
                onClick = {
                    if (wishStatement.isBlank() || senderName.isBlank() || senderPhone.isBlank()) {
                        Toast.makeText(
                            context,
                            "Please enter your wish, name, and WhatsApp number.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }
                    val wishId = WishConfig.generateWishId()
                    val saved = SavedWish(
                        id = wishId,
                        wishStatement = wishStatement.trim(),
                        senderName = senderName.trim(),
                        senderPhone = senderPhone.trim(),
                        city = city.trim(),
                        workMode = workMode,
                        timestamp = WishConfig.currentTimestamp()
                    )
                    val message = buildFormattedWishMessage(
                        wish = saved,
                        email = senderEmail,
                        qualification = qualification,
                        experience = experience,
                        expectations = expectations,
                        customDetails = customDetails,
                        hasMaskedId = maskedAadhaarUri != null
                    )
                    val allAttachments = ArrayList<Uri>().apply {
                        addAll(selectedPhotos)
                        maskedAadhaarUri?.let { add(it) }
                    }
                    dispatchViaWhatsApp(context, message, allAttachments)
                    onWishSubmitted(saved)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
                Icon(Icons.Outlined.Send, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Whisper My Wish via WhatsApp", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            TextButton(
                onClick = {
                    if (wishStatement.isBlank() || senderName.isBlank() || senderPhone.isBlank()) {
                        Toast.makeText(
                            context,
                            "Please enter your wish, name, and WhatsApp number.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@TextButton
                    }
                    val wishId = WishConfig.generateWishId()
                    val saved = SavedWish(
                        id = wishId,
                        wishStatement = wishStatement.trim(),
                        senderName = senderName.trim(),
                        senderPhone = senderPhone.trim(),
                        city = city.trim(),
                        workMode = workMode,
                        timestamp = WishConfig.currentTimestamp()
                    )
                    val message = buildFormattedWishMessage(
                        wish = saved,
                        email = senderEmail,
                        qualification = qualification,
                        experience = experience,
                        expectations = expectations,
                        customDetails = customDetails,
                        hasMaskedId = maskedAadhaarUri != null
                    )
                    val allAttachments = ArrayList<Uri>().apply {
                        addAll(selectedPhotos)
                        maskedAadhaarUri?.let { add(it) }
                    }
                    dispatchViaEmail(context, "New Whisper Wish (${saved.id})", message, allAttachments)
                    onWishSubmitted(saved)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Or Send via Email Instead", color = TaupeMuted, fontSize = 13.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Built-In Aadhaar Privacy Masker Dialog
    if (rawAadhaarUri != null) {
        AadhaarMaskerDialog(
            imageUri = rawAadhaarUri!!,
            onDismiss = { rawAadhaarUri = null },
            onMaskedSaved = { masked ->
                maskedAadhaarUri = masked
                rawAadhaarUri = null
                Toast.makeText(context, "Aadhaar ID covered safely!", Toast.LENGTH_SHORT).show()
            }
        )
    }
}

private fun buildFormattedWishMessage(
    wish: SavedWish,
    email: String,
    qualification: String,
    experience: String,
    expectations: String,
    customDetails: List<CustomDetail>,
    hasMaskedId: Boolean
): String {
    val cleanDigits = wish.senderPhone.filter { it.isDigit() }
    val waTarget = if (cleanDigits.length == 10) "91$cleanDigits" else cleanDigits

    val customAckText = URLEncoder.encode(
        "Hello ${wish.senderName}, thank you for sharing your wish with Whisper (${wish.id}) — \"${wish.wishStatement}\". We are already at work looking for the right match for you. All further updates and private links will be shared right here on WhatsApp.",
        "UTF-8"
    )
    val oneTapReplyLink = "https://wa.me/$waTarget?text=$customAckText"

    return buildString {
        appendLine("✨ *NEW WHISPER WISH* (${wish.id})")
        appendLine("────────────────────")
        appendLine("*Wish:* ${wish.wishStatement}")
        appendLine("*Name:* ${wish.senderName}")
        appendLine("*WhatsApp:* ${wish.senderPhone}")
        if (email.isNotBlank()) appendLine("*Email:* $email")
        if (wish.city.isNotBlank()) appendLine("*City/Area:* ${wish.city} (${wish.workMode})")
        if (qualification.isNotBlank()) appendLine("*Qualification/Skills:* $qualification")
        if (experience.isNotBlank()) appendLine("*Experience:* $experience")
        if (expectations.isNotBlank()) appendLine("*Expectations/Notes:* $expectations")
        customDetails.filter { it.label.isNotBlank() && it.value.isNotBlank() }.forEach {
            appendLine("*${it.label}:* ${it.value}")
        }
        if (hasMaskedId) appendLine("*Verification:* Masked Aadhaar attached (12-digit ID hidden)")
        appendLine("────────────────────")
        appendLine("⚡ *1-Tap Private Reply to ${wish.senderName}:*")
        appendLine(oneTapReplyLink)
    }
}

private fun dispatchViaWhatsApp(context: Context, text: String, attachments: ArrayList<Uri>) {
    try {
        if (attachments.isEmpty()) {
            val encoded = URLEncoder.encode(text, "UTF-8")
            val uri = Uri.parse("https://api.whatsapp.com/send?phone=${WishConfig.COORDINATOR_WHATSAPP}&text=$encoded")
            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
        } else {
            val intent = Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                type = "image/*"
                putExtra(Intent.EXTRA_TEXT, text)
                putParcelableArrayListExtra(Intent.EXTRA_STREAM, attachments)
                putExtra("jid", "${WishConfig.COORDINATOR_WHATSAPP}@s.whatsapp.net")
                setPackage("com.whatsapp")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Send Wish via"))
        }
    } catch (e: Exception) {
        val fallback = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(fallback, "Send Wish via"))
    }
}

private fun dispatchViaEmail(context: Context, subject: String, body: String, attachments: ArrayList<Uri>) {
    val intent = if (attachments.isEmpty()) {
        Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${WishConfig.COORDINATOR_EMAIL}")).apply {
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
    } else {
        Intent(Intent.ACTION_SEND_MULTIPLE).apply {
            type = "*/*"
            putExtra(Intent.EXTRA_EMAIL, arrayOf(WishConfig.COORDINATOR_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
            putParcelableArrayListExtra(Intent.EXTRA_STREAM, attachments)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }
    context.startActivity(Intent.createChooser(intent, "Send Wish via Email"))
}
