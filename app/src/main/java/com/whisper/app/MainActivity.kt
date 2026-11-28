package com.whisper.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.whisper.app.data.WishStorage
import com.whisper.app.model.SavedWish
import com.whisper.app.ui.screens.*
import com.whisper.app.ui.theme.WhisperTheme

private enum class Screen {
    INTRO, HOME, PORTAL, SEALED
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val storage = WishStorage(this)

        setContent {
            WhisperTheme {
                var currentScreen by remember {
                    mutableStateOf(if (storage.hasSeenIntro()) Screen.HOME else Screen.INTRO)
                }
                var prefillWish by remember { mutableStateOf("") }
                var savedWishes by remember { mutableStateOf(storage.getSavedWishes()) }
                var lastSubmittedWish by remember { mutableStateOf<SavedWish?>(null) }

                when (currentScreen) {
                    Screen.INTRO -> ZigZagIntroScreen(
                        onFinish = {
                            storage.setIntroSeen()
                            currentScreen = Screen.HOME
                        }
                    )
                    Screen.HOME -> HomeScreen(
                        savedWishes = savedWishes,
                        onCreateWish = { prefill ->
                            prefillWish = prefill
                            currentScreen = Screen.PORTAL
                        },
                        onReplayIntro = {
                            currentScreen = Screen.INTRO
                        }
                    )
                    Screen.PORTAL -> WishPortalScreen(
                        initialWishText = prefillWish,
                        onBack = { currentScreen = Screen.HOME },
                        onWishSubmitted = { wish ->
                            storage.saveWish(wish)
                            savedWishes = storage.getSavedWishes()
                            lastSubmittedWish = wish
                            currentScreen = Screen.SEALED
                        }
                    )
                    Screen.SEALED -> {
                        val wish = lastSubmittedWish
                        if (wish != null) {
                            WishSealedScreen(
                                wish = wish,
                                onDone = { currentScreen = Screen.HOME }
                            )
                        } else {
                            currentScreen = Screen.HOME
                        }
                    }
                }
            }
        }
    }
}
