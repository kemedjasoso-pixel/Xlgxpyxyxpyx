package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.ui.MainViewModel
import com.example.ui.screens.LoveSpaceHostScreen
import com.example.ui.screens.SafeNotesScreen
import com.example.ui.screens.UserSelectScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}

enum class ScreenState {
    NOTES_DISGUISE,
    COUPLE_LOGIN,
    COUPLE_HAVEN
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavigation(viewModel: MainViewModel) {
    var currentScreen by remember { mutableStateOf(ScreenState.NOTES_DISGUISE) }

    // Standard crossfade transitions for an immersive romantic feeling
    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            fadeIn() with fadeOut()
        },
        label = "screen_routing"
    ) { targetState ->
        when (targetState) {
            ScreenState.NOTES_DISGUISE -> {
                SafeNotesScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize(),
                    onNavigateToCoupleSpace = {
                        currentScreen = ScreenState.COUPLE_LOGIN
                    }
                )
            }
            ScreenState.COUPLE_LOGIN -> {
                UserSelectScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize(),
                    onUserSelected = {
                        val isUnlocked = viewModel.isCoupleSpaceUnlocked.value
                        if (isUnlocked) {
                            currentScreen = ScreenState.COUPLE_HAVEN
                        } else {
                            // Back button pressed inside the profile selection
                            currentScreen = ScreenState.NOTES_DISGUISE
                        }
                    }
                )
            }
            ScreenState.COUPLE_HAVEN -> {
                LoveSpaceHostScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize(),
                    onLockBackToNotes = {
                        viewModel.isCoupleSpaceUnlocked.value = false
                        viewModel.isPrivateNotesUnlocked.value = false
                        currentScreen = ScreenState.NOTES_DISGUISE
                    }
                )
            }
        }
    }
}
