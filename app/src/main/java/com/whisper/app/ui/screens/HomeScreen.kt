package com.whisper.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whisper.app.model.SavedWish
import com.whisper.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    savedWishes: List<SavedWish>,
    onCreateWish: (prefill: String) -> Unit,
    onReplayIntro: () -> Unit
) {
    var showMyWishes by remember { mutableStateOf(false) }

    val prompts = remember {
        listOf(
            "“I wish to find a job as a Flight Attendant...”",
            "“I am feeling lonely, I want to talk to someone...”",
            "“I wish to hire a reliable Driver...”",
            "“I am in depression, I want to meet for a coffee...”",
            "“I wish to find a Groom / Bride...”",
            "“I wish to find a Business Partner...”"
        )
    }
    var promptIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(3200L)
            promptIndex = (promptIndex + 1) % prompts.size
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.98f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = WarmCreamBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 22.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    WhisperGalaxyStarLogo(size = 42.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Whisper",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold,
                            color = EspressoInk
                        )
                        Text(
                            text = "Quietly connecting wishes",
                            fontSize = 12.sp,
                            color = TaupeMuted
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (savedWishes.isNotEmpty()) {
                        FilledTonalButton(
                            onClick = { showMyWishes = true },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = WarmSandCard,
                                contentColor = EspressoInk
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                Icons.Outlined.History,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("My Wishes (${savedWishes.size})", fontSize = 12.sp)
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                    IconButton(onClick = onReplayIntro) {
                        Icon(
                            imageVector = Icons.Outlined.HelpOutline,
                            contentDescription = "How Whisper Works",
                            tint = TaupeMuted
                        )
                    }
                }
            }

            // Centerpiece: "What is your wish?"
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .scale(pulseScale)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    TerracottaPrimary.copy(alpha = 0.14f),
                                    HoneyGold.copy(alpha = 0.08f),
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    WhisperGalaxyStarLogo(size = 96.dp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "What is your wish?",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = EspressoInk,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Job, staff, life partner, business partner, or simply someone to talk to over coffee—share it privately.",
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = TaupeMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(28.dp))

                Button(
                    onClick = { onCreateWish("") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Tap to Create My Wish",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // Bottom Rotating Whisper Inspiration Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val clean = prompts[promptIndex]
                            .removePrefix("“")
                            .removeSuffix("...”")
                        onCreateWish(clean)
                    },
                shape = RoundedCornerShape(16.dp),
                color = WarmSandCard
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TAP TO START WITH AN EXAMPLE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = TerracottaPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = prompts[promptIndex],
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = EspressoInk,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    if (showMyWishes) {
        AlertDialog(
            onDismissRequest = { showMyWishes = false },
            containerColor = WarmCreamBg,
            title = { Text("My Sealed Wishes", color = EspressoInk, fontWeight = FontWeight.Bold) },
            text = {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(savedWishes) { item ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = WarmSandCard
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = item.id,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = TerracottaPrimary
                                    )
                                    Text(
                                        text = item.timestamp,
                                        fontSize = 11.sp,
                                        color = TaupeMuted
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.wishStatement,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = EspressoInk
                                )
                                Text(
                                    text = "Updates sent to WhatsApp: ${item.senderPhone}",
                                    fontSize = 11.sp,
                                    color = SageSecondary
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showMyWishes = false }) {
                    Text("Close", color = TerracottaPrimary)
                }
            }
        )
    }
}
