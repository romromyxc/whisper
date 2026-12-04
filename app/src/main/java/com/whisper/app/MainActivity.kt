package com.whisper.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.whisper.app.ui.theme.BorderSand
import com.whisper.app.ui.theme.CreamBackground
import com.whisper.app.ui.theme.GoldStarAccent
import com.whisper.app.ui.theme.InkDark
import com.whisper.app.ui.theme.InkMuted
import com.whisper.app.ui.theme.MidnightStarBg
import com.whisper.app.ui.theme.PeachCard
import com.whisper.app.ui.theme.SandSurface
import com.whisper.app.ui.theme.TerracottaPrimary
import com.whisper.app.ui.theme.TrustGreen
import com.whisper.app.ui.theme.WarmWhite
import com.whisper.app.ui.theme.WhatsAppGreen
import com.whisper.app.ui.theme.WhisperTheme
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import kotlin.math.cos
import kotlin.math.sin

private const val ADMIN_WHATSAPP_NUMBER = "919910276740"

enum class AppScreen {
    HOME, WIZARD, CONFIRMATION, MY_WISHES
}

data class WishCategory(
    val title: String,
    val icon: ImageVector
)

data class JobFieldGroup(
    val fieldName: String,
    val subRoles: List<String>
)

private val PERMANENT_JOB_FIELDS = listOf(
    JobFieldGroup(
        fieldName = "Housekeeping",
        subRoles = listOf(
            "Room Attendant",
            "Public Area Cleaner",
            "Housekeeping Supervisor",
            "Laundry & Linen Staff",
            "Deep Cleaning Specialist",
            "Pantry / Office Boy",
            "Other"
        )
    ),
    JobFieldGroup(
        fieldName = "Technician",
        subRoles = listOf(
            "Electrician",
            "Plumber",
            "AC / Refrigeration Tech",
            "Carpenter",
            "Painter",
            "Kitchen Equipment Tech",
            "CCTV / Network Tech",
            "General Maintenance",
            "Other"
        )
    ),
    JobFieldGroup(
        fieldName = "Hospitality",
        subRoles = listOf(
            "Fast Food Chef",
            "Commis Chef",
            "Kitchen Helper / Prep",
            "Tandoor / Indian Cook",
            "Continental / Chinese Cook",
            "Waiter / Steward",
            "Front Desk / Receptionist",
            "Hotel / Restaurant Manager",
            "Delivery Rider",
            "Other"
        )
    ),
    JobFieldGroup(
        fieldName = "Wellness & Beauty",
        subRoles = listOf(
            "Ayurvedic Massage",
            "Spa Therapist",
            "Manager",
            "Spa Housekeeping",
            "Hairdresser",
            "Mehndi Artist",
            "Nail Polish",
            "Pedicure & Manicure",
            "Beautician / Makeup",
            "Other"
        )
    ),
    JobFieldGroup(
        fieldName = "Other Field",
        subRoles = listOf(
            "Counter Sales / Retail",
            "Security Guard",
            "Driver",
            "Billing / Office Admin",
            "Other"
        )
    )
)

data class CustomDetail(
    val label: String,
    val value: String
)

data class SavedWish(
    val id: String,
    val category: String,
    val jobField: String,
    val jobSubRole: String,
    val fullName: String,
    val whatsapp: String,
    val cityArea: String,
    val preference: String,
    val field1Value: String,
    val field2Value: String,
    val field3Value: String,
    val customDetails: List<CustomDetail>,
    val createdAt: String
)

private data class StepThreeConfig(
    val title: String,
    val subtitle: String,
    val field1Label: String,
    val field1Hint: String,
    val field2Label: String,
    val field2Hint: String,
    val field3Label: String,
    val field3Hint: String,
    val customHint: String
)

private fun configForCategory(category: String): StepThreeConfig = when (category) {
    "Find a Job" -> StepThreeConfig(
        title = "Job Details & Expectations",
        subtitle = "Select your field & sub-role, then share your skills and salary expectations.",
        field1Label = "Additional Skills / Certifications",
        field1Hint = "e.g. Commercial kitchen prep, facial/spa therapy, wiring, billing...",
        field2Label = "Work Experience (Optional)",
        field2Hint = "e.g. 3 years experience / Fresher",
        field3Label = "Expected Salary & Shift",
        field3Hint = "e.g. ₹15k–₹20k/month, Day shift, Accommodation needed...",
        customHint = "(Notice Period, Languages, Age, etc.)"
    )
    "Hire Staff" -> StepThreeConfig(
        title = "Staff Requirement Details",
        subtitle = "Pick the field & role you're hiring for and share salary & shift details.",
        field1Label = "Openings & Role Duties",
        field1Hint = "e.g. 2 Staff needed, full-time shift, customer handling...",
        field2Label = "Required Experience (Optional)",
        field2Hint = "e.g. Minimum 1 year experience or fresher welcome",
        field3Label = "Offered Salary, Timings & Perks",
        field3Hint = "e.g. ₹14k–₹18k + food/stay, 10 AM–8 PM...",
        customHint = "(Joining Date, Weekly Off, Incentive, etc.)"
    )
    "Business Partner" -> StepThreeConfig(
        title = "Partnership & Field Details",
        subtitle = "Describe your field, what you bring, and what kind of partner you want.",
        field1Label = "Your Field / Business or Idea",
        field1Hint = "e.g. Cloud kitchen, wellness spa, housekeeping agency, retail...",
        field2Label = "What You Bring (Skills, Operations, Capital)",
        field2Hint = "e.g. Kitchen R&D, staff management, existing setup, initial funds...",
        field3Label = "Partner Requirements & Roles",
        field3Hint = "e.g. Seeking active partner for investment, sales, or operations...",
        customHint = "(Investment Range, Profit Split, City, etc.)"
    )
    "Life Partner" -> StepThreeConfig(
        title = "About You & Partner Preferences",
        subtitle = "Share a clear, respectful picture of yourself and what matters to you.",
        field1Label = "About You (Profession, Background & Lifestyle)",
        field1Hint = "e.g. Working professional, simple lifestyle, family-oriented...",
        field2Label = "Values & Family Background (Optional)",
        field2Hint = "e.g. Nuclear/joint family, community/tradition notes...",
        field3Label = "What You're Looking For in a Partner",
        field3Hint = "e.g. Age range, profession/mindset, city preference...",
        customHint = "(Height, Mother Tongue, Diet, Relocation, etc.)"
    )
    "Friendship" -> StepThreeConfig(
        title = "Friendship & Interests",
        subtitle = "Share what you enjoy and the kind of friend you'd love to meet.",
        field1Label = "Your Interests & Hobbies",
        field1Hint = "e.g. Music, movies, travel, food, gaming, books...",
        field2Label = "A Little About You (Optional)",
        field2Hint = "e.g. Introvert/extrovert, creative, easygoing...",
        field3Label = "Kind of Friend You're Looking For",
        field3Hint = "e.g. Genuine, supportive, similar interests...",
        customHint = "(Languages, Hangout Spot, Age Group, etc.)"
    )
    "Someone to Talk To" -> StepThreeConfig(
        title = "What You Want to Talk About",
        subtitle = "No pressure—share as much or as little as feels comfortable.",
        field1Label = "Topic or What's on Your Mind",
        field1Hint = "e.g. Career decision, life stress, need a patient listener...",
        field2Label = "Preferred Style of Conversation (Optional)",
        field2Hint = "e.g. Calm listener, practical advice, friendly chat...",
        field3Label = "Preferred Timing & Mode",
        field3Hint = "e.g. Evenings, WhatsApp text or call...",
        customHint = "(Language, Timezone/Hours, Boundaries, etc.)"
    )
    else -> StepThreeConfig(
        title = "Your Wish Details",
        subtitle = "Explain your wish clearly so we can understand what you need.",
        field1Label = "What Is Your Wish About?",
        field1Hint = "Describe the topic, goal, or situation clearly...",
        field2Label = "Background / Context (Optional)",
        field2Hint = "Any relevant context that helps explain your wish...",
        field3Label = "What Outcome or Help Are You Hoping For?",
        field3Hint = "Tell us what a good match or solution looks like...",
        customHint = "(Budget, Timeline, Language, etc.)"
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            WhisperTheme {
                WhisperApp()
            }
        }
    }
}

@Composable
fun WhisperApp() {
    val context = LocalContext.current
    var currentScreen by remember { mutableStateOf(AppScreen.HOME) }
    var wizardStep by remember { mutableIntStateOf(1) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAddDetailDialog by remember { mutableStateOf(false) }

    var savedWishes by remember { mutableStateOf(WishStorage.loadWishes(context)) }

    var selectedCategory by remember { mutableStateOf("Find a Job") }
    var selectedJobField by remember { mutableStateOf(PERMANENT_JOB_FIELDS.first().fieldName) }
    var selectedJobSubRole by remember { mutableStateOf(PERMANENT_JOB_FIELDS.first().subRoles.first()) }
    var fullName by remember { mutableStateOf("") }
    var whatsappNumber by remember { mutableStateOf("") }
    var cityArea by remember { mutableStateOf("") }
    var preference by remember { mutableStateOf("Local") }
    var field1Value by remember { mutableStateOf("") }
    var field2Value by remember { mutableStateOf("") }
    var field3Value by remember { mutableStateOf("") }
    var customDetails by remember { mutableStateOf<List<CustomDetail>>(emptyList()) }

    fun resetForm() {
        wizardStep = 1
        selectedCategory = "Find a Job"
        selectedJobField = PERMANENT_JOB_FIELDS.first().fieldName
        selectedJobSubRole = PERMANENT_JOB_FIELDS.first().subRoles.first()
        fullName = ""
        whatsappNumber = ""
        cityArea = ""
        preference = "Local"
        field1Value = ""
        field2Value = ""
        field3Value = ""
        customDetails = emptyList()
    }

    BackHandler(enabled = currentScreen != AppScreen.HOME) {
        when (currentScreen) {
            AppScreen.WIZARD -> {
                if (wizardStep > 1) wizardStep-- else currentScreen = AppScreen.HOME
            }
            AppScreen.CONFIRMATION, AppScreen.MY_WISHES -> currentScreen = AppScreen.HOME
            AppScreen.HOME -> Unit
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        color = CreamBackground
    ) {
        when (currentScreen) {
            AppScreen.HOME -> HomeScreen(
                wishCount = savedWishes.size,
                onOpenMyWishes = { currentScreen = AppScreen.MY_WISHES },
                onOpenPrivacy = { showPrivacyDialog = true },
                onCreateWish = {
                    resetForm()
                    currentScreen = AppScreen.WIZARD
                },
                onTryExample = {
                    resetForm()
                    selectedCategory = "Business Partner"
                    field1Value = "Food & Hospitality venture"
                    field3Value = "Looking for a business partner who shares my passion for food."
                    wizardStep = 2
                    currentScreen = AppScreen.WIZARD
                }
            )

            AppScreen.WIZARD -> WizardScreen(
                step = wizardStep,
                selectedCategory = selectedCategory,
                onSelectCategory = { selectedCategory = it },
                selectedJobField = selectedJobField,
                onSelectJobField = { newField ->
                    selectedJobField = newField
                    val group = PERMANENT_JOB_FIELDS.find { it.fieldName == newField }
                    selectedJobSubRole = group?.subRoles?.firstOrNull().orEmpty()
                },
                selectedJobSubRole = selectedJobSubRole,
                onSelectJobSubRole = { selectedJobSubRole = it },
                fullName = fullName,
                onFullNameChange = { fullName = it },
                whatsappNumber = whatsappNumber,
                onWhatsappChange = { whatsappNumber = it },
                cityArea = cityArea,
                onCityAreaChange = { cityArea = it },
                preference = preference,
                onPreferenceChange = { preference = it },
                field1Value = field1Value,
                onField1Change = { field1Value = it },
                field2Value = field2Value,
                onField2Change = { field2Value = it },
                field3Value = field3Value,
                onField3Change = { field3Value = it },
                customDetails = customDetails,
                onRemoveCustomDetail = { idx ->
                    customDetails = customDetails.filterIndexed { index, _ -> index != idx }
                },
                onOpenAddCustomDetail = { showAddDetailDialog = true },
                onOpenPrivacy = { showPrivacyDialog = true },
                onBack = {
                    if (wizardStep > 1) wizardStep-- else currentScreen = AppScreen.HOME
                },
                onNext = {
                    if (wizardStep == 2) {
                        if (fullName.isBlank() || whatsappNumber.filter { it.isDigit() }.length < 10) {
                            Toast.makeText(
                                context,
                                "Please enter your name and valid WhatsApp number",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@WizardScreen
                        }
                    }
                    if (wizardStep < 3) wizardStep++
                },
                onSubmitWhatsApp = {
                    val hasJobRole = selectedCategory == "Find a Job" || selectedCategory == "Hire Staff"
                    val newWish = SavedWish(
                        id = UUID.randomUUID().toString(),
                        category = selectedCategory,
                        jobField = if (hasJobRole) selectedJobField else "",
                        jobSubRole = if (hasJobRole) selectedJobSubRole else "",
                        fullName = fullName.trim(),
                        whatsapp = whatsappNumber.trim(),
                        cityArea = cityArea.trim(),
                        preference = preference,
                        field1Value = field1Value.trim(),
                        field2Value = field2Value.trim(),
                        field3Value = field3Value.trim(),
                        customDetails = customDetails,
                        createdAt = SimpleDateFormat(
                            "dd MMM yyyy, hh:mm a",
                            Locale.getDefault()
                        ).format(Date())
                    )
                    savedWishes = listOf(newWish) + savedWishes
                    WishStorage.saveWishes(context, savedWishes)
                    launchWhatsAppSubmission(context, newWish)
                    currentScreen = AppScreen.CONFIRMATION
                }
            )

            AppScreen.CONFIRMATION -> ConfirmationScreen(
                onViewMyWishes = { currentScreen = AppScreen.MY_WISHES },
                onCreateAnother = {
                    resetForm()
                    currentScreen = AppScreen.WIZARD
                }
            )

            AppScreen.MY_WISHES -> MyWishesScreen(
                wishes = savedWishes,
                onBack = { currentScreen = AppScreen.HOME },
                onDeleteWish = { id ->
                    savedWishes = savedWishes.filterNot { it.id == id }
                    WishStorage.saveWishes(context, savedWishes)
                },
                onResendWhatsApp = { wish ->
                    launchWhatsAppSubmission(context, wish)
                }
            )
        }

        if (showPrivacyDialog) {
            PrivacyMattersDialog(onDismiss = { showPrivacyDialog = false })
        }

        if (showAddDetailDialog) {
            AddCustomDetailDialog(
                onDismiss = { showAddDetailDialog = false },
                onAdd = { label, value ->
                    customDetails = customDetails + CustomDetail(label, value)
                    showAddDetailDialog = false
                }
            )
        }
    }
}

@Composable
fun HomeScreen(
    wishCount: Int,
    onOpenMyWishes: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onCreateWish: () -> Unit,
    onTryExample: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        SunsetHillsFooter(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(110.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    WhisperStarBadge(size = 40.dp, cornerRadius = 11.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Whisper",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = InkDark
                        )
                        Text(
                            text = "Quietly connecting wishes",
                            fontSize = 11.sp,
                            color = InkMuted
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        onClick = onOpenMyWishes,
                        shape = RoundedCornerShape(20.dp),
                        color = WarmWhite,
                        border = BorderStroke(1.dp, BorderSand)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.FavoriteBorder,
                                contentDescription = null,
                                tint = TerracottaPrimary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "My Wishes ($wishCount)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = InkDark
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        onClick = onOpenPrivacy,
                        shape = CircleShape,
                        color = WarmWhite,
                        border = BorderStroke(1.dp, BorderSand),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "?",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = InkDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(34.dp))
            WhisperStarBadge(size = 96.dp, cornerRadius = 26.dp)
            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "What is your wish?",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sometimes, all it takes is sharing\nwhat you're looking for.",
                fontSize = 14.sp,
                color = InkMuted,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onCreateWish,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Create My Wish",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Surface(
                onClick = onTryExample,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = PeachCard,
                border = BorderStroke(1.dp, BorderSand)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "A LITTLE INSPIRATION",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = TerracottaPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "“I'm looking for a business partner\nwho shares my passion for food.”",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontStyle = FontStyle.Italic,
                        color = InkDark,
                        textAlign = TextAlign.Center,
                        lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Tap to try this example",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = InkMuted
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = InkMuted,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = null,
                    tint = TerracottaPrimary,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Your wish. Your choice. Shared privately.",
                    fontSize = 12.sp,
                    color = InkMuted
                )
            }

            Spacer(modifier = Modifier.height(95.dp))
        }
    }
}

@Composable
fun WizardScreen(
    step: Int,
    selectedCategory: String,
    onSelectCategory: (String) -> Unit,
    selectedJobField: String,
    onSelectJobField: (String) -> Unit,
    selectedJobSubRole: String,
    onSelectJobSubRole: (String) -> Unit,
    fullName: String,
    onFullNameChange: (String) -> Unit,
    whatsappNumber: String,
    onWhatsappChange: (String) -> Unit,
    cityArea: String,
    onCityAreaChange: (String) -> Unit,
    preference: String,
    onPreferenceChange: (String) -> Unit,
    field1Value: String,
    onField1Change: (String) -> Unit,
    field2Value: String,
    onField2Change: (String) -> Unit,
    field3Value: String,
    onField3Change: (String) -> Unit,
    customDetails: List<CustomDetail>,
    onRemoveCustomDetail: (Int) -> Unit,
    onOpenAddCustomDetail: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onSubmitWhatsApp: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = InkDark
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Create Your Wish",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (i in 1..3) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(if (i <= step) TerracottaPrimary else BorderSand)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "$step of 3",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = InkMuted
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when (step) {
                1 -> StepOneCategoryContent(
                    selectedCategory = selectedCategory,
                    onSelectCategory = onSelectCategory
                )
                2 -> StepTwoContactContent(
                    fullName = fullName,
                    onFullNameChange = onFullNameChange,
                    whatsappNumber = whatsappNumber,
                    onWhatsappChange = onWhatsappChange,
                    cityArea = cityArea,
                    onCityAreaChange = onCityAreaChange,
                    preference = preference,
                    onPreferenceChange = onPreferenceChange
                )
                else -> StepThreeDetailsAndSubmitContent(
                    selectedCategory = selectedCategory,
                    selectedJobField = selectedJobField,
                    onSelectJobField = onSelectJobField,
                    selectedJobSubRole = selectedJobSubRole,
                    onSelectJobSubRole = onSelectJobSubRole,
                    field1Value = field1Value,
                    onField1Change = onField1Change,
                    field2Value = field2Value,
                    onField2Change = onField2Change,
                    field3Value = field3Value,
                    onField3Change = onField3Change,
                    customDetails = customDetails,
                    onRemoveCustomDetail = onRemoveCustomDetail,
                    onOpenAddCustomDetail = onOpenAddCustomDetail,
                    onOpenPrivacy = onOpenPrivacy
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (step < 3) {
            Button(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
                Text(
                    text = "Next",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(
                    onClick = onSubmitWhatsApp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Submit My Wish via WhatsApp",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.VerifiedUser,
                        contentDescription = null,
                        tint = TerracottaPrimary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Verification & follow-up happen privately on WhatsApp.",
                        fontSize = 11.sp,
                        color = InkMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun StepOneCategoryContent(
    selectedCategory: String,
    onSelectCategory: (String) -> Unit
) {
    val categories = remember {
        listOf(
            WishCategory("Find a Job", Icons.Default.Work),
            WishCategory("Hire Staff", Icons.Default.Handshake),
            WishCategory("Business Partner", Icons.Default.Groups),
            WishCategory("Life Partner", Icons.Default.Favorite),
            WishCategory("Friendship", Icons.Default.People),
            WishCategory("Someone to Talk To", Icons.AutoMirrored.Filled.Chat),
            WishCategory("Other", Icons.Default.MoreHoriz)
        )
    }

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text(
            text = "What are you looking for?",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Tell us what you're wishing for. You can add more details in the next step.",
            fontSize = 13.sp,
            color = InkMuted,
            lineHeight = 18.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        categories.forEach { item ->
            val isSelected = selectedCategory == item.title
            Surface(
                onClick = { onSelectCategory(item.title) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                shape = RoundedCornerShape(14.dp),
                color = if (isSelected) PeachCard else WarmWhite,
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) TerracottaPrimary else BorderSand
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) TerracottaPrimary else SandSurface),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = if (isSelected) WarmWhite else InkDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Text(
                        text = item.title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = InkDark,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = if (isSelected) Icons.Default.CheckCircle else Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = if (isSelected) TerracottaPrimary else InkMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun StepTwoContactContent(
    fullName: String,
    onFullNameChange: (String) -> Unit,
    whatsappNumber: String,
    onWhatsappChange: (String) -> Unit,
    cityArea: String,
    onCityAreaChange: (String) -> Unit,
    preference: String,
    onPreferenceChange: (String) -> Unit
) {
    val preferences = listOf("Local", "Remote", "Outside / Anywhere")

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text(
            text = "Contact Information",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Let us know how we can reach you on WhatsApp.",
            fontSize = 13.sp,
            color = InkMuted
        )
        Spacer(modifier = Modifier.height(18.dp))

        WarmTextField(
            value = fullName,
            onValueChange = onFullNameChange,
            placeholder = "Full Name *",
            leadingIcon = Icons.Default.Person
        )
        Spacer(modifier = Modifier.height(12.dp))

        WarmTextField(
            value = whatsappNumber,
            onValueChange = onWhatsappChange,
            placeholder = "WhatsApp Number *",
            leadingIcon = Icons.Default.Phone,
            leadingTint = WhatsAppGreen,
            keyboardType = KeyboardType.Phone
        )
        Spacer(modifier = Modifier.height(12.dp))

        WarmTextField(
            value = cityArea,
            onValueChange = onCityAreaChange,
            placeholder = "City / Area (e.g. Siliguri, Darjeeling)",
            leadingIcon = Icons.Default.LocationOn
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Preference:",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = InkDark
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            preferences.forEach { option ->
                val selected = preference == option
                Surface(
                    onClick = { onPreferenceChange(option) },
                    modifier = Modifier.weight(if (option.length > 10) 1.45f else 1f),
                    shape = RoundedCornerShape(10.dp),
                    color = if (selected) TerracottaPrimary else WarmWhite,
                    border = BorderStroke(1.dp, if (selected) TerracottaPrimary else BorderSand)
                ) {
                    Box(
                        modifier = Modifier.padding(vertical = 11.dp, horizontal = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (selected) WarmWhite else InkDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = null,
                tint = TerracottaPrimary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Your contact details are never displayed publicly.",
                fontSize = 12.sp,
                color = InkMuted
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StepThreeDetailsAndSubmitContent(
    selectedCategory: String,
    selectedJobField: String,
    onSelectJobField: (String) -> Unit,
    selectedJobSubRole: String,
    onSelectJobSubRole: (String) -> Unit,
    field1Value: String,
    onField1Change: (String) -> Unit,
    field2Value: String,
    onField2Change: (String) -> Unit,
    field3Value: String,
    onField3Change: (String) -> Unit,
    customDetails: List<CustomDetail>,
    onRemoveCustomDetail: (Int) -> Unit,
    onOpenAddCustomDetail: () -> Unit,
    onOpenPrivacy: () -> Unit
) {
    val config = remember(selectedCategory) { configForCategory(selectedCategory) }
    val showPermanentFieldPicker = selectedCategory == "Find a Job" || selectedCategory == "Hire Staff"
    val activeFieldGroup = remember(selectedJobField) {
        PERMANENT_JOB_FIELDS.find { it.fieldName == selectedJobField } ?: PERMANENT_JOB_FIELDS.first()
    }

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text(
            text = config.title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = config.subtitle,
            fontSize = 13.sp,
            color = InkMuted
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Permanent Field & Sub-Role Picker for Find a Job & Hire Staff
        if (showPermanentFieldPicker) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = PeachCard,
                border = BorderStroke(1.dp, BorderSand)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "1. Select Field *",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PERMANENT_JOB_FIELDS.forEach { group ->
                            val isFieldSelected = group.fieldName == selectedJobField
                            Surface(
                                onClick = { onSelectJobField(group.fieldName) },
                                shape = RoundedCornerShape(10.dp),
                                color = if (isFieldSelected) TerracottaPrimary else WarmWhite,
                                border = BorderStroke(
                                    1.dp,
                                    if (isFieldSelected) TerracottaPrimary else BorderSand
                                )
                            ) {
                                Text(
                                    text = group.fieldName,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isFieldSelected) WarmWhite else InkDark
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "2. Select Sub-Role (${activeFieldGroup.fieldName}) *",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        activeFieldGroup.subRoles.forEach { role ->
                            val isRoleSelected = role == selectedJobSubRole
                            Surface(
                                onClick = { onSelectJobSubRole(role) },
                                shape = RoundedCornerShape(20.dp),
                                color = if (isRoleSelected) MidnightStarBg else WarmWhite,
                                border = BorderStroke(
                                    1.dp,
                                    if (isRoleSelected) MidnightStarBg else BorderSand
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (isRoleSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = GoldStarAccent,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(
                                        text = role,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (isRoleSelected) WarmWhite else InkDark
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        DetailSectionCard(
            title = config.field1Label,
            value = field1Value,
            onValueChange = onField1Change,
            placeholder = config.field1Hint,
            minLines = 2
        )
        Spacer(modifier = Modifier.height(12.dp))

        DetailSectionCard(
            title = config.field2Label,
            value = field2Value,
            onValueChange = onField2Change,
            placeholder = config.field2Hint,
            minLines = 1
        )
        Spacer(modifier = Modifier.height(12.dp))

        DetailSectionCard(
            title = config.field3Label,
            value = field3Value,
            onValueChange = onField3Change,
            placeholder = config.field3Hint,
            minLines = 2
        )

        if (customDetails.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            customDetails.forEachIndexed { index, detail ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = PeachCard,
                    border = BorderStroke(1.dp, BorderSand)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = detail.label,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TerracottaPrimary
                            )
                            Text(
                                text = detail.value,
                                fontSize = 13.sp,
                                color = InkDark
                            )
                        }
                        IconButton(
                            onClick = { onRemoveCustomDetail(index) },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Remove",
                                tint = InkMuted,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .clickable(onClick = onOpenAddCustomDetail)
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.AddCircleOutline,
                contentDescription = null,
                tint = InkDark,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Add Custom Detail",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark
                )
                Text(
                    text = config.customHint,
                    fontSize = 11.sp,
                    color = InkMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            onClick = onOpenPrivacy,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = PeachCard,
            border = BorderStroke(1.dp, BorderSand)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Learn more about privacy",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = InkDark
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = InkDark,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun ConfirmationScreen(
    onViewMyWishes: () -> Unit,
    onCreateAnother: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        SunsetHillsFooter(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(130.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                WhisperStarBadge(size = 104.dp, cornerRadius = 52.dp)
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(TrustGreen)
                        .border(2.dp, CreamBackground, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = WarmWhite,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Your Wish is\non its way!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Thank you for sharing your wish.\nWe'll verify and connect you via WhatsApp.",
                fontSize = 14.sp,
                color = InkMuted,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onViewMyWishes,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
                Text(
                    text = "View My Wishes",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onCreateAnother,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BorderSand),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = WarmWhite,
                    contentColor = InkDark
                )
            ) {
                Text(
                    text = "Create Another Wish",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(70.dp))
        }
    }
}

@Composable
fun MyWishesScreen(
    wishes: List<SavedWish>,
    onBack: () -> Unit,
    onDeleteWish: (String) -> Unit,
    onResendWhatsApp: (SavedWish) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = InkDark
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "My Wishes (${wishes.size})",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (wishes.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "You haven't created any wishes yet.",
                    fontSize = 14.sp,
                    color = InkMuted
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(wishes, key = { it.id }) { wish ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = WarmWhite,
                        border = BorderStroke(1.dp, BorderSand)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val badgeText = if (wish.jobSubRole.isNotBlank()) {
                                    "${wish.category} • ${wish.jobSubRole}"
                                } else {
                                    wish.category
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = PeachCard
                                ) {
                                    Text(
                                        text = badgeText,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TerracottaPrimary
                                    )
                                }
                                Text(
                                    text = wish.createdAt,
                                    fontSize = 11.sp,
                                    color = InkMuted
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "${wish.fullName} • ${wish.preference}",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkDark
                            )
                            if (wish.jobField.isNotBlank()) {
                                Text(
                                    text = "Field: ${wish.jobField}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TerracottaPrimary
                                )
                            }
                            if (wish.cityArea.isNotBlank()) {
                                Text(
                                    text = wish.cityArea,
                                    fontSize = 12.sp,
                                    color = InkMuted
                                )
                            }
                            if (wish.field3Value.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = wish.field3Value,
                                    fontSize = 13.sp,
                                    color = InkDark,
                                    maxLines = 3
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = { onDeleteWish(wish.id) }) {
                                    Text("Delete", color = InkMuted, fontSize = 12.sp)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = { onResendWhatsApp(wish) },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                                ) {
                                    Text("Send on WhatsApp", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PrivacyMattersDialog(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = CreamBackground
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(30.dp)
                            .background(SandSurface, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = InkDark,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(TrustGreen.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = null,
                        tint = TrustGreen,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Your Privacy Matters",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark
                )

                Spacer(modifier = Modifier.height(18.dp))

                val points = listOf(
                    "Your personal details are kept secure and never shared publicly.",
                    "We only use your information to connect you with relevant people about your wish.",
                    "Verification is done privately via WhatsApp, and you can delete your wish anytime."
                )

                points.forEach { point ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = TrustGreen,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = point,
                            fontSize = 13.sp,
                            color = InkDark,
                            lineHeight = 18.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
                ) {
                    Text("Got it", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun AddCustomDetailDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String) -> Unit
) {
    var label by remember { mutableStateOf("") }
    var value by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = CreamBackground
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Add Custom Detail",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = label,
                    onValueChange = { label = it },
                    placeholder = { Text("Label (e.g. Languages, Budget)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = value,
                    onValueChange = { value = it },
                    placeholder = { Text("Value (e.g. Hindi, Nepali, English)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel", color = InkMuted)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (label.isNotBlank() && value.isNotBlank()) {
                                onAdd(label.trim(), value.trim())
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Add")
                    }
                }
            }
        }
    }
}

@Composable
fun WarmTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    leadingTint: Color = InkMuted,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(placeholder, fontSize = 14.sp, color = InkMuted) },
        leadingIcon = {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = leadingTint,
                modifier = Modifier.size(20.dp)
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = WarmWhite,
            unfocusedContainerColor = WarmWhite,
            focusedBorderColor = TerracottaPrimary,
            unfocusedBorderColor = BorderSand
        )
    )
}

@Composable
fun DetailSectionCard(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    minLines: Int
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = PeachCard,
        border = BorderStroke(1.dp, BorderSand)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(placeholder, fontSize = 12.sp, color = InkMuted) },
                minLines = minLines,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = WarmWhite,
                    unfocusedContainerColor = WarmWhite,
                    focusedBorderColor = TerracottaPrimary,
                    unfocusedBorderColor = BorderSand
                )
            )
        }
    }
}

@Composable
fun WhisperStarBadge(size: Dp, cornerRadius: Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1D243B), MidnightStarBg)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.62f)) {
            val cx = this.size.width / 2f
            val cy = this.size.height / 2f
            val outerR = this.size.minDimension * 0.44f
            val innerR = outerR * 0.44f

            val path = Path()
            for (i in 0 until 10) {
                val angle = Math.toRadians((i * 36.0) - 90.0)
                val r = if (i % 2 == 0) outerR else innerR
                val x = cx + (r * cos(angle)).toFloat()
                val y = cy + (r * sin(angle)).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()

            drawPath(
                path = path,
                color = GoldStarAccent,
                style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
            )
            drawCircle(
                color = GoldStarAccent,
                radius = 1.6.dp.toPx(),
                center = Offset(cx - outerR * 0.85f, cy - outerR * 0.65f)
            )
            drawCircle(
                color = GoldStarAccent,
                radius = 1.6.dp.toPx(),
                center = Offset(cx + outerR * 0.85f, cy + outerR * 0.65f)
            )
        }
    }
}

@Composable
fun SunsetHillsFooter(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color.Transparent, Color(0xFFF3D5BD).copy(alpha = 0.55f))
            )
        )

        val backHill = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.58f)
            cubicTo(w * 0.22f, h * 0.34f, w * 0.42f, h * 0.36f, w * 0.62f, h * 0.56f)
            cubicTo(w * 0.78f, h * 0.68f, w * 0.90f, h * 0.52f, w, h * 0.46f)
            lineTo(w, h)
            close()
        }
        drawPath(path = backHill, color = Color(0xFFD8A889).copy(alpha = 0.55f))

        val frontHill = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.75f)
            cubicTo(w * 0.25f, h * 0.88f, w * 0.56f, h * 0.82f, w * 0.78f, h * 0.66f)
            cubicTo(w * 0.88f, h * 0.58f, w * 0.95f, h * 0.64f, w, h * 0.70f)
            lineTo(w, h)
            close()
        }
        drawPath(path = frontHill, color = Color(0xFF8C5B46).copy(alpha = 0.65f))
    }
}

private fun launchWhatsAppSubmission(context: Context, wish: SavedWish) {
    val cfg = configForCategory(wish.category)
    val sb = StringBuilder().apply {
        appendLine("✨ *NEW WHISPER WISH*")
        appendLine("━━━━━━━━━━━━━━")
        appendLine("*Category:* ${wish.category}")
        if (wish.jobField.isNotBlank()) appendLine("*Field:* ${wish.jobField}")
        if (wish.jobSubRole.isNotBlank()) appendLine("*Sub-Role:* ${wish.jobSubRole}")
        appendLine("*Name:* ${wish.fullName}")
        appendLine("*WhatsApp:* ${wish.whatsapp}")
        if (wish.cityArea.isNotBlank()) appendLine("*City / Area:* ${wish.cityArea}")
        appendLine("*Preference:* ${wish.preference}")
        if (wish.field1Value.isNotBlank()) appendLine("*${cfg.field1Label}:* ${wish.field1Value}")
        if (wish.field2Value.isNotBlank()) appendLine("*${cfg.field2Label}:* ${wish.field2Value}")
        if (wish.field3Value.isNotBlank()) appendLine("*${cfg.field3Label}:* ${wish.field3Value}")
        wish.customDetails.forEach {
            appendLine("*${it.label}:* ${it.value}")
        }
        appendLine("━━━━━━━━━━━━━━")
        append("_Submitted via Whisper App_")
    }

    val url = "https://wa.me/$ADMIN_WHATSAPP_NUMBER?text=${Uri.encode(sb.toString())}"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "WhatsApp is not installed on this device.", Toast.LENGTH_LONG).show()
    }
}

private object WishStorage {
    private const val PREF_NAME = "whisper_wishes_prefs"
    private const val KEY_WISHES = "saved_wishes_json"

    fun saveWishes(context: Context, wishes: List<SavedWish>) {
        val arr = JSONArray()
        wishes.forEach { w ->
            val obj = JSONObject().apply {
                put("id", w.id)
                put("category", w.category)
                put("jobField", w.jobField)
                put("jobSubRole", w.jobSubRole)
                put("fullName", w.fullName)
                put("whatsapp", w.whatsapp)
                put("cityArea", w.cityArea)
                put("preference", w.preference)
                put("field1Value", w.field1Value)
                put("field2Value", w.field2Value)
                put("field3Value", w.field3Value)
                put("createdAt", w.createdAt)
                val detailsArr = JSONArray()
                w.customDetails.forEach { d ->
                    detailsArr.put(JSONObject().apply {
                        put("label", d.label)
                        put("value", d.value)
                    })
                }
                put("customDetails", detailsArr)
            }
            arr.put(obj)
        }
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_WISHES, arr.toString())
            .apply()
    }

    fun loadWishes(context: Context): List<SavedWish> {
        val raw = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_WISHES, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            List(arr.length()) { i ->
                val obj = arr.getJSONObject(i)
                val detailsArr = obj.optJSONArray("customDetails") ?: JSONArray()
                val details = List(detailsArr.length()) { j ->
                    val d = detailsArr.getJSONObject(j)
                    CustomDetail(d.optString("label"), d.optString("value"))
                }
                SavedWish(
                    id = obj.optString("id"),
                    category = obj.optString("category"),
                    jobField = obj.optString("jobField"),
                    jobSubRole = obj.optString("jobSubRole"),
                    fullName = obj.optString("fullName"),
                    whatsapp = obj.optString("whatsapp"),
                    cityArea = obj.optString("cityArea"),
                    preference = obj.optString("preference", "Local"),
                    field1Value = obj.optString("field1Value", obj.optString("qualification")),
                    field2Value = obj.optString("field2Value", obj.optString("experience")),
                    field3Value = obj.optString("field3Value", obj.optString("expectations")),
                    customDetails = details,
                    createdAt = obj.optString("createdAt")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
