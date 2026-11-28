package com.whisper.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.whisper.app.model.SavedWish
import com.whisper.app.ui.theme.*

@Composable
fun WishSealedScreen(
    wish: SavedWish,
    onDone: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = WarmCreamBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                WhisperGalaxyStarLogo(size = 88.dp)

                Spacer(modifier = Modifier.height(20.dp))

                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = null,
                    tint = SageSecondary,
                    modifier = Modifier.size(36.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your Wish is Sealed",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = EspressoInk
                )

                Text(
                    text = "Reference ID: ${wish.id}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TerracottaPrimary
                )

                Spacer(modifier = Modifier.height(20.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = WarmSandCard
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "“${wish.wishStatement}”",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = EspressoInk
                        )
                        HorizontalDivider(color = SoftDivider)
                        Text(
                            text = "What happens next?",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = TerracottaPrimary
                        )
                        Text(
                            text = "You will receive a private, customized confirmation on your WhatsApp (${wish.senderPhone}) letting you know we are already at work on your wish. All further updates and private match links will be sent directly there.",
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = EspressoInk
                        )
                    }
                }
            }

            Button(
                onClick = onDone,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
                Text("Back to Whisper", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
