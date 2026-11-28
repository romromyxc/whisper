package com.whisper.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whisper.app.ui.theme.*
import kotlinx.coroutines.delay

private data class IntroWishBubble(
    val text: String,
    val alignRight: Boolean,
    val cardColor: Color
)

@Composable
fun ZigZagIntroScreen(onFinish: () -> Unit) {
    val wishes = remember {
        listOf(
            IntroWishBubble(
                "“I wish to find a job as a Flight Attendant...”",
                alignRight = false,
                cardColor = Color(0xFFE9EFE6)
            ),
            IntroWishBubble(
                "“I am feeling lonely, I want to talk to someone...”",
                alignRight = true,
                cardColor = Color(0xFFF6E7DC)
            ),
            IntroWishBubble(
                "“I wish to hire a reliable Driver...”",
                alignRight = false,
                cardColor = WarmSandCard
            ),
            IntroWishBubble(
                "“I am in depression, I want to meet for a coffee...”",
                alignRight = true,
                cardColor = Color(0xFFF3E2E4)
            ),
            IntroWishBubble(
                "“I wish to be an Actor...”",
                alignRight = false,
                cardColor = Color(0xFFE9EFE6)
            ),
            IntroWishBubble(
                "“I wish to find a Life Partner or Business Partner...”",
                alignRight = true,
                cardColor = Color(0xFFF5ECD8)
            )
        )
    }

    var visibleCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        for (i in 1..wishes.size) {
            delay(1150L)
            visibleCount = i
        }
        delay(2600L)
        onFinish()
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = WarmCreamBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top bar with logo and Skip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    WhisperGalaxyStarLogo(size = 38.dp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "This is a Wish",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = EspressoInk
                        )
                        Text(
                            text = "Private • No public profiles • Personal care",
                            fontSize = 12.sp,
                            color = TaupeMuted
                        )
                    }
                }
                TextButton(onClick = onFinish) {
                    Text("Skip", color = TerracottaPrimary, fontWeight = FontWeight.SemiBold)
                }
            }

            // Easy-to-read Zig-Zag Wish Flow
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
            ) {
                wishes.forEachIndexed { index, item ->
                    AnimatedVisibility(
                        visible = index < visibleCount,
                        enter = fadeIn(tween(550)) + slideInHorizontally(
                            animationSpec = tween(550),
                            initialOffsetX = { if (item.alignRight) it / 3 else -it / 3 }
                        )
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = if (item.alignRight) Alignment.CenterEnd else Alignment.CenterStart
                        ) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(0.84f),
                                shape = RoundedCornerShape(
                                    topStart = 20.dp,
                                    topEnd = 20.dp,
                                    bottomStart = if (item.alignRight) 20.dp else 6.dp,
                                    bottomEnd = if (item.alignRight) 6.dp else 20.dp
                                ),
                                color = item.cardColor,
                                shadowElevation = 1.dp
                            ) {
                                Text(
                                    text = item.text,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                    fontSize = 15.sp,
                                    lineHeight = 21.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = EspressoInk
                                )
                            }
                        }
                    }
                }
            }

            // Bottom CTA
            Button(
                onClick = onFinish,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
                Text(
                    text = "Enter Whisper",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
