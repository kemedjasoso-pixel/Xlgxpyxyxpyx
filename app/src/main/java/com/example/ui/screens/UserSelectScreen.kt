package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.MainViewModel

@Composable
fun UserSelectScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier,
    onUserSelected: () -> Unit
) {
    val nameHe by viewModel.nameHe.collectAsState()
    val nameShe by viewModel.nameShe.collectAsState()

    // Infinite heart scale animation for romantic vibe
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    // Vibrant romantic gradient background
    val gradientBg = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFEEF0), // Soft rose pink
            Color(0xFFFFD4D9),
            Color(0xFFFFB3BC)  // Warm coral pink
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(gradientBg)
            .padding(24.dp)
            .navigationBarsPadding()
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Pulsing main heart
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = null,
            tint = Color(0xFFFF5252),
            modifier = Modifier
                .size(100.dp)
                .scale(pulseScale)
                .testTag("auth_pulsing_heart")
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "مساحتنا الدافئة 💖",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6D1B24),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "أهلاً بكما في فضائكما الآمن! لتخصيص الدردشة، يرجى اختيار الشخص الذي يدخل الآن:",
            fontSize = 15.sp,
            color = Color(0xFF8C3E46),
            textAlign = TextAlign.Center,
            lineHeight = 22.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Profiles selector Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Husband 🤵 Card
            Card(
                onClick = {
                    viewModel.switchUser("HE")
                    viewModel.isCoupleSpaceUnlocked.value = true
                    onUserSelected()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp)
                    .testTag("select_husband_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(Color(0xFFE3F2FD), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Male,
                            contentDescription = null,
                            tint = Color(0xFF1E88E5),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = nameHe,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF1E88E5)
                    )
                    Text(
                        text = "الحبيب",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            // Wife 👰 Card
            Card(
                onClick = {
                    viewModel.switchUser("SHE")
                    viewModel.isCoupleSpaceUnlocked.value = true
                    onUserSelected()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp)
                    .testTag("select_wife_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(Color(0xFFFCE4EC), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Female,
                            contentDescription = null,
                            tint = Color(0xFFEC407A),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = nameShe,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFFEC407A)
                    )
                    Text(
                        text = "الحبيبة",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Back to notes button disguise
        TextButton(
            onClick = {
                // Clear state and exit back to World A
                onUserSelected() // Will let navigation decide, but actually we can mock custom screen
            },
            colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFF8C3E46))
        ) {
            Text("الرجوع إلى المفكرة 📝", fontWeight = FontWeight.Bold)
        }
    }
}
