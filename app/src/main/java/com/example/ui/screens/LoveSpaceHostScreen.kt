package com.example.ui.screens

import android.widget.Space
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.data.MediaEntity
import com.example.data.MessageEntity
import com.example.ui.MainViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Constant romantic palette
val LightRose = Color(0xFFFFECEF)
val WarmRose = Color(0xFFFCE4EC)
val SoftPinkAccent = Color(0xFFFF6B81)
val DeepLoveRed = Color(0xFFE91E63)
val RomanticBurgundy = Color(0xFF880E4F)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoveSpaceHostScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier,
    onLockBackToNotes: () -> Unit
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val nameHe by viewModel.nameHe.collectAsState()
    val nameShe by viewModel.nameShe.collectAsState()
    
    var currentTab by remember { mutableStateOf(0) } // 0: Home, 1: Chat, 2: Gallery
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "فضاء المحبة الخاص 💖",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = RomanticBurgundy
                        )
                        Text(
                            text = "أنت تتصفح باسم: ${if (currentUser == "HE") nameHe else nameShe}",
                            fontSize = 11.sp,
                            color = DeepLoveRed,
                            fontWeight = FontWeight.Medium
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onLockBackToNotes,
                        modifier = Modifier.testTag("exit_couple_space_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "الخروج للملاحظات",
                            tint = RomanticBurgundy
                        )
                    }
                },
                actions = {
                    // Profile quick switcher in top-bar
                    IconButton(
                        onClick = {
                            val target = if (currentUser == "HE") "SHE" else "HE"
                            viewModel.switchUser(target)
                            scope.launch {
                                snackbarHostState.showSnackbar("مرحباً بك! تم التبديل إلى ملف ${if (target == "HE") nameHe else nameShe} ✨")
                            }
                        },
                        modifier = Modifier.testTag("switch_user_nav_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Sync,
                            contentDescription = "تبديل الملف الشخصي",
                            tint = RomanticBurgundy
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = LightRose
                )
            )
        },
        bottomBar = {
            // Respecting Notch & Navigation Bar Safe Areas (Navigation Insets)
            NavigationBar(
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                containerColor = LightRose
            ) {
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "الرئيسية") },
                    label = { Text("واحة الحب") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = RomanticBurgundy,
                        indicatorColor = DeepLoveRed,
                        unselectedIconColor = RomanticBurgundy.copy(alpha = 0.6f),
                        unselectedTextColor = RomanticBurgundy.copy(alpha = 0.6f)
                    ),
                    modifier = Modifier.testTag("tab_home")
                )
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    icon = { Icon(Icons.Default.ChatBubble, contentDescription = "الدردشة") },
                    label = { Text("دردشتنا") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = RomanticBurgundy,
                        indicatorColor = DeepLoveRed,
                        unselectedIconColor = RomanticBurgundy.copy(alpha = 0.6f),
                        unselectedTextColor = RomanticBurgundy.copy(alpha = 0.6f)
                    ),
                    modifier = Modifier.testTag("tab_chat")
                )
                NavigationBarItem(
                    selected = currentTab == 2,
                    onClick = { currentTab = 2 },
                    icon = { Icon(Icons.Default.PhotoLibrary, contentDescription = "معرض الذكريات") },
                    label = { Text("الذكريات") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = RomanticBurgundy,
                        indicatorColor = DeepLoveRed,
                        unselectedIconColor = RomanticBurgundy.copy(alpha = 0.6f),
                        unselectedTextColor = RomanticBurgundy.copy(alpha = 0.6f)
                    ),
                    modifier = Modifier.testTag("tab_gallery")
                )
            }
        },
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFFFF6F7))
        ) {
            when (currentTab) {
                0 -> LoveOasisScreen(viewModel)
                1 -> CoupleChatRoomScreen(viewModel, snackbarHostState)
                2 -> MemoriesGalleryScreen(viewModel, snackbarHostState)
            }
        }
    }
}

// -------------------------------------------------------------
// SCREEN 1: Love Oasis (Home & Settings)
// -------------------------------------------------------------
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun LoveOasisScreen(viewModel: MainViewModel) {
    val nameHe by viewModel.nameHe.collectAsState()
    val nameShe by viewModel.nameShe.collectAsState()
    val anniversary by viewModel.anniversaryDate.collectAsState()
    
    val daysCount = viewModel.getDaysTogetherCount()

    var showConfigDialog by remember { mutableStateOf(false) }
    var inputHe by remember { mutableStateOf(nameHe) }
    var inputShe by remember { mutableStateOf(nameShe) }
    var inputAnniversary by remember { mutableStateOf(anniversary) }

    // Heart pulsing scale spring animations
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // Couple profiles header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Text("🤵", fontSize = 40.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(nameHe, fontWeight = FontWeight.Bold, color = Color.DarkGray, fontSize = 16.sp)
                }

                // Center animated beating couple icon
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .scale(pulseScale),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = DeepLoveRed,
                        modifier = Modifier.size(54.dp)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Text("👰", fontSize = 40.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(nameShe, fontWeight = FontWeight.Bold, color = Color.DarkGray, fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Large Days together showcase
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "مضى على حكايتنا المشتركة معاً:",
                    fontSize = 15.sp,
                    color = RomanticBurgundy.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(170.dp)
                        .background(
                            Brush.sweepGradient(listOf(Color(0xFFFFEAED), Color(0xFFFFB2BC), Color(0xFFFFEAED))),
                            CircleShape
                        )
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$daysCount",
                            fontSize = 44.sp,
                            fontWeight = FontWeight.Black,
                            color = DeepLoveRed
                        )
                        Text(
                            text = "يوماً",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = RomanticBurgundy
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "تاريخ البداية السعيد: $anniversary",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Romantic Quote of day
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F2)),
            border = BorderStroke(1.dp, SoftPinkAccent.copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ThumbUp, // Replaced with a thumbs-up or heart
                    contentDescription = null,
                    tint = DeepLoveRed,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "\"الحب ليس أن ننظر إلى بعضنا البعض، بل أن ننظر معاً في نفس الاتجاه.\" - مكان عشنا فيه أحلى حكايات العمر.",
                    fontSize = 13.sp,
                    color = RomanticBurgundy,
                    lineHeight = 20.sp,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Settings Button to Configure Couple info
        Button(
            onClick = {
                inputHe = nameHe
                inputShe = nameShe
                inputAnniversary = anniversary
                showConfigDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("configure_anniversary_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = DeepLoveRed,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.Settings, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("تحديث تفاصيل حكايتنا ⚙", fontWeight = FontWeight.Bold)
        }
    }

    // --- DIALOG: Configure names & Anniversary Starting date ---
    if (showConfigDialog) {
        Dialog(onDismissRequest = { showConfigDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .testTag("config_dialog"),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "تعديل تفاصيل حكايتنا المشتركة ⚙",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = RomanticBurgundy,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = inputHe,
                        onValueChange = { inputHe = it },
                        label = { Text("اسم الحبيب 🤵") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = inputShe,
                        onValueChange = { inputShe = it },
                        label = { Text("اسم الحبيبة 👰") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = inputAnniversary,
                        onValueChange = { inputAnniversary = it },
                        label = { Text("تاريخ الذكرى السنوية (yyyy-MM-dd)") },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("مثال: 2024-10-14") }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showConfigDialog = false },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("إلغاء")
                        }
                        Button(
                            onClick = {
                                viewModel.updateNames(inputHe, inputShe)
                                viewModel.updateAnniversaryDate(inputAnniversary)
                                showConfigDialog = false
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("save_config_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = DeepLoveRed)
                        ) {
                            Text("حفظ")
                        }
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// SCREEN 2: Cozy Chat (Couple Chat with Reactions)
// -------------------------------------------------------------
@Composable
fun CoupleChatRoomScreen(viewModel: MainViewModel, snackbarHostState: SnackbarHostState) {
    val messages by viewModel.allMessages.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()

    var keyboardText by remember { mutableStateOf("") }
    var showAttachmentDialog by remember { mutableStateOf(false) }

    // Scroll to bottom dynamically
    val listState = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Messages Scroller Feed
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                val isMe = msg.sender == currentUser
                MessageRow(
                    message = msg,
                    isMe = isMe,
                    onReact = { reaction ->
                        viewModel.addChatReaction(msg.id, reaction)
                    },
                    onDelete = {
                        viewModel.deleteMessage(msg.id)
                        scope.launch {
                            snackbarHostState.showSnackbar("تم حذف الرسالة بنجاح.")
                        }
                    }
                )
            }
        }

        // Bottom Input Toolbar row
        Surface(
            tonalElevation = 8.dp,
            modifier = Modifier.fillMaxWidth(),
            color = LightRose
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Attach pictures/simulated videos
                IconButton(
                    onClick = { showAttachmentDialog = true },
                    modifier = Modifier.testTag("attach_media_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.AddPhotoAlternate,
                        contentDescription = "مشاركة صورة/فيديو",
                        tint = DeepLoveRed
                    )
                }

                // Chat Input Field
                OutlinedTextField(
                    value = keyboardText,
                    onValueChange = { keyboardText = it },
                    placeholder = { Text("اكتب رسالة دافئة هنا...") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_input_text_field"),
                    maxLines = 4,
                    shape = RoundedCornerShape(24.dp),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Send
                    ),
                    keyboardActions = KeyboardActions(
                        onSend = {
                            if (keyboardText.isNotBlank()) {
                                viewModel.sendChatMessage(keyboardText.trim())
                                keyboardText = ""
                            }
                        }
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = SoftPinkAccent,
                        unfocusedBorderColor = Color.LightGray
                    )
                )

                Spacer(modifier = Modifier.width(4.dp))

                // Send Button
                IconButton(
                    onClick = {
                        if (keyboardText.isNotBlank()) {
                            viewModel.sendChatMessage(keyboardText.trim())
                            keyboardText = ""
                            focusManager.clearFocus()
                        }
                    },
                    enabled = keyboardText.isNotBlank(),
                    modifier = Modifier
                        .background(
                            if (keyboardText.isNotBlank()) DeepLoveRed else Color.LightGray,
                            CircleShape
                        )
                        .size(44.dp)
                        .testTag("chat_send_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "إرسال",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }

    // --- DIALOG: Select Image/Video Attachment ---
    if (showAttachmentDialog) {
        Dialog(onDismissRequest = { showAttachmentDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .testTag("attachment_dialog"),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "إرسال ملف في الدردشة 📸🎥",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = RomanticBurgundy
                    )
                    Text(
                        text = "اختر أحد اللحظات الدافئة الجاهزة لإرسالها بالدردشة:",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )

                    val visualOptions = listOf(
                        Triple("صورة باقة ورد حمراء 🌹", "https://images.unsplash.com/photo-1561181286-d3fee7d55364?auto=format&fit=crop&w=600&q=80", "IMAGE"),
                        Triple("مقطع حفل الزفاف الرائع 👰🤵", "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?auto=format&fit=crop&w=600&q=80", "VIDEO"),
                        Triple("صورة الشاطئ الجميل 🌅", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=600&q=80", "IMAGE"),
                        Triple("صور شوكولاتة وشموع دافئة 🍫", "https://images.unsplash.com/photo-1511381939415-e44015466834?auto=format&fit=crop&w=600&q=80", "IMAGE")
                    )

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        visualOptions.forEach { (title, url, type) ->
                            OutlinedButton(
                                onClick = {
                                    viewModel.sendChatMessage(
                                        text = "لقد شاركت معكم $title ✨",
                                        mediaUrl = url,
                                        mediaType = type
                                    )
                                    showAttachmentDialog = false
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(title, color = RomanticBurgundy)
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { showAttachmentDialog = false },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("إلغاء")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MessageRow(
    message: MessageEntity,
    isMe: Boolean,
    onReact: (String) -> Unit,
    onDelete: () -> Unit
) {
    var showReactionMenu by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
    ) {
        Column(
            horizontalAlignment = if (isMe) Alignment.End else Alignment.Start,
            modifier = Modifier.fillMaxWidth(0.85f)
        ) {
            // Sender Tag
            Text(
                text = "${message.senderName} • " + android.text.format.DateFormat.format("hh:mm a", message.timestamp),
                fontSize = 10.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
            )

            // Speech Bubble Card
            Card(
                modifier = Modifier
                    .clip(
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isMe) 16.dp else 4.dp,
                            bottomEnd = if (isMe) 4.dp else 16.dp
                        )
                    )
                    .combinedClickable(
                        onClick = { showReactionMenu = !showReactionMenu },
                        onLongClick = onDelete
                    ),
                colors = CardDefaults.cardColors(
                    containerColor = if (isMe) DeepLoveRed else Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp)
                ) {
                    // Media attachments
                    if (message.mediaUrl != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            AsyncImage(
                                model = message.mediaUrl,
                                contentDescription = "مرفق ذكريات",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            if (message.mediaType == "VIDEO") {
                                // Overlay media items with a lovely simulated video play badge
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(Color.Black.copy(alpha = 0.5f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PlayArrow,
                                        contentDescription = "تشغيل مقطع",
                                        tint = Color.White,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Text(
                        text = message.text,
                        fontSize = 14.sp,
                        color = if (isMe) Color.White else Color.DarkGray,
                        lineHeight = 20.sp,
                        textAlign = TextAlign.Start
                    )
                }
            }

            // Reactions Showcase Panel Attached to Speech bubble
            if (message.reactionHe != null || message.reactionShe != null) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .offset(y = (-6).dp)
                        .padding(horizontal = 12.dp)
                ) {
                    if (message.reactionHe != null) {
                        ReactionChip(reaction = message.reactionHe, label = "He")
                    }
                    if (message.reactionShe != null) {
                        ReactionChip(reaction = message.reactionShe, label = "She")
                    }
                }
            }

            // Reaction Picker overlay slide in
            AnimatedVisibility(
                visible = showReactionMenu,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(6.dp),
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .border(1.dp, SoftPinkAccent.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val emojiReactions = listOf("❤️", "😍", "😘", "🤣", "😢")
                        emojiReactions.forEach { emoji ->
                            Text(
                                text = emoji,
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .clickable {
                                        onReact(emoji)
                                        showReactionMenu = false
                                    }
                                    .padding(4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReactionChip(reaction: String, label: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFFFF0F2),
        border = BorderStroke(0.5.dp, SoftPinkAccent.copy(alpha = 0.4f)),
        modifier = Modifier.height(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            Text(text = reaction, fontSize = 11.sp)
        }
    }
}


// -------------------------------------------------------------
// SCREEN 3: Memories Gallery Screen (Selective / Batch Download & Upload)
// -------------------------------------------------------------
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MemoriesGalleryScreen(viewModel: MainViewModel, snackbarHostState: SnackbarHostState) {
    val mediaItems by viewModel.allMedia.collectAsState()
    val scope = rememberCoroutineScope()

    var isSelectionMode by remember { mutableStateOf(false) }
    val selectedMediaIds = remember { mutableStateListOf<Int>() }

    var showAddMediaDialog by remember { mutableStateOf(false) }
    var mediaTitle by remember { mutableStateOf("") }
    var mediaDescription by remember { mutableStateOf("") }
    var mediaUrlInput by remember { mutableStateOf("") }
    var mediaTypeInput by remember { mutableStateOf("IMAGE") } // IMAGE or VIDEO

    // Simulated downloads overlays
    var isDownloading by remember { mutableStateOf(false) }
    var downloadingPercent by remember { mutableStateOf(0f) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Toolbar Control Buttons for Selection Mode
        Surface(
            tonalElevation = 2.dp,
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Header details
                Text(
                    text = if (isSelectionMode) "تم تحديد ${selectedMediaIds.size} ذكريات" else "معرض ذكرياتنا المشترك 📸",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = RomanticBurgundy
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Selective Switch Trigger button
                    OutlinedButton(
                        onClick = {
                            isSelectionMode = !isSelectionMode
                            selectedMediaIds.clear()
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepLoveRed)
                    ) {
                        Text(if (isSelectionMode) "إلغاء التحديد" else "تحديد متعدد")
                    }

                    // Floating add media action
                    Button(
                        onClick = { showAddMediaDialog = true },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepLoveRed)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("إرفاق ذكرى")
                    }
                }
            }
        }

        // Batch / Selective Download Bar visible if needed
        AnimatedVisibility(
            visible = isSelectionMode || mediaItems.isNotEmpty(),
            enter = expandVertically(),
            exit = shrinkVertically()
        ) {
            Surface(
                color = WarmRose,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isSelectionMode) {
                        // Download selected checked files
                        Button(
                            onClick = {
                                if (selectedMediaIds.isNotEmpty()) {
                                    scope.launch {
                                        isDownloading = true
                                        downloadingPercent = 0.0f
                                        while (downloadingPercent < 1.0f) {
                                            delay(150)
                                            downloadingPercent += 0.1f
                                        }
                                        isDownloading = false
                                        isSelectionMode = false
                                        val count = selectedMediaIds.size
                                        selectedMediaIds.clear()
                                        snackbarHostState.showSnackbar("تم تحميل $count ذكريات بنجاح إلى هاتفكما المحمول! 📸✨")
                                    }
                                }
                            },
                            enabled = selectedMediaIds.isNotEmpty(),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("download_selected_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = DeepLoveRed)
                        ) {
                            Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("محمل المحدد (${selectedMediaIds.size})")
                        }
                    }

                    // Download All batch at once
                    Button(
                        onClick = {
                            scope.launch {
                                isDownloading = true
                                downloadingPercent = 0.0f
                                while (downloadingPercent < 1.0f) {
                                    delay(100)
                                    downloadingPercent += 0.08f
                                }
                                isDownloading = false
                                isSelectionMode = false
                                selectedMediaIds.clear()
                                snackbarHostState.showSnackbar("تم تحميل الألبوم المشترك بالكامل (${mediaItems.size} ملف) دفعة واحدة للألبوم بنجاح! 📦💖")
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("download_all_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = RomanticBurgundy)
                    ) {
                        Icon(Icons.Default.DownloadForOffline, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("تحميل الألبوم كاملاً (دفعة واحدة)")
                    }
                }
            }
        }

        if (mediaItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.PhotoLibrary,
                        contentDescription = null,
                        tint = RomanticBurgundy.copy(alpha = 0.3f),
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "معرض الصور فارغ حالياً",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "قوما برفع أغلى الذكريات والوثائق معاً بمساحتكما الخاصة.",
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
            }
        } else {
            // Memory polaroid grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                contentPadding = PaddingValues(bottom = 80.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(mediaItems, key = { it.id }) { item ->
                    val isChecked = selectedMediaIds.contains(item.id)
                    PolaroidMemoryCard(
                        media = item,
                        isSelectionMode = isSelectionMode,
                        isChecked = isChecked,
                        onCheckedChange = { checked ->
                            if (checked) {
                                selectedMediaIds.add(item.id)
                            } else {
                                selectedMediaIds.remove(item.id)
                            }
                        },
                        onDelete = {
                            viewModel.deleteMediaItem(item.id)
                            scope.launch {
                                snackbarHostState.showSnackbar("تم إزالة الصورة من ألبوم ذكرياتكما.")
                            }
                        }
                    )
                }
            }
        }
    }

    // --- DIALOG: Add Memory ---
    if (showAddMediaDialog) {
        Dialog(onDismissRequest = { showAddMediaDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .testTag("add_media_dialog"),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "إضافة ذكرى جديدة لفضائنا 📸💖",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = RomanticBurgundy,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = mediaTitle,
                        onValueChange = { mediaTitle = it },
                        label = { Text("عنوان الذكرى") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = mediaDescription,
                        onValueChange = { mediaDescription = it },
                        label = { Text("تعليق أو وصف دافئ...") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    // simulated source chooser
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("نوع الملف:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = RomanticBurgundy)
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = mediaTypeInput == "IMAGE", onClick = { mediaTypeInput = "IMAGE" })
                                Text("صورة 📸", fontSize = 14.sp)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = mediaTypeInput == "VIDEO", onClick = { mediaTypeInput = "VIDEO" })
                                Text("فيديو قصير 🎥", fontSize = 14.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text("اختر خلفية الصورة الذابلة للذكرى أو اكتب رابط:", fontSize = 12.sp, color = Color.Gray)
                    val choicesPics = listOf(
                        "https://images.unsplash.com/photo-1518199266791-5375a83190b7?auto=format&fit=crop&w=600&q=80",
                        "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?auto=format&fit=crop&w=600&q=80",
                        "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?auto=format&fit=crop&w=600&q=80",
                        "https://images.unsplash.com/photo-1494972308805-463bc619b34e?auto=format&fit=crop&w=600&q=80"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        choicesPics.forEach { rawUrl ->
                            val isSelected = mediaUrlInput == rawUrl
                            Card(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clickable { mediaUrlInput = rawUrl }
                                    .border(
                                        if (isSelected) 3.dp else 0.dp,
                                        DeepLoveRed,
                                        RoundedCornerShape(8.dp)
                                    ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                AsyncImage(
                                    model = rawUrl,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }

                    // Direct link fallback
                    OutlinedTextField(
                        value = mediaUrlInput,
                        onValueChange = { mediaUrlInput = it },
                        label = { Text("أو أدخل رابط مخصص مباشر:") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showAddMediaDialog = false },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("إلغاء")
                        }
                        Button(
                            onClick = {
                                if (mediaTitle.isNotBlank() && mediaUrlInput.isNotBlank()) {
                                    viewModel.addMediaItem(
                                        title = mediaTitle,
                                        description = mediaDescription,
                                        mediaUrl = mediaUrlInput,
                                        mediaType = mediaTypeInput
                                    )
                                    showAddMediaDialog = false
                                    mediaTitle = ""
                                    mediaDescription = ""
                                    mediaUrlInput = ""
                                }
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = DeepLoveRed),
                            enabled = mediaTitle.isNotBlank() && mediaUrlInput.isNotBlank()
                        ) {
                            Text("إرسال للرف")
                        }
                    }
                }
            }
        }
    }

    // --- DIALOG: Download animations overlay ---
    if (isDownloading) {
        Dialog(onDismissRequest = {}) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                shape = RoundedCornerShape(28.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        progress = downloadingPercent,
                        color = DeepLoveRed,
                        trackColor = WarmRose,
                        modifier = Modifier.size(72.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "جاري تحميل أحلى الذكريات... 💖",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = RomanticBurgundy
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "تم تحميل ${(downloadingPercent * 100).toInt()}% من صور الألبوم",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "يتم التخزين بأعلى جودة لتظل حكايتنا خالدة معاً للأبد.",
                        fontSize = 10.sp,
                        color = Color.LightGray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun PolaroidMemoryCard(
    media: MediaEntity,
    isSelectionMode: Boolean,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(2.dp, Color.White, RoundedCornerShape(12.dp)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillQueryHeight()
                    .aspectRatio(1f)
                    .background(Color.LightGray)
            ) {
                AsyncImage(
                    model = media.mediaUrl,
                    contentDescription = media.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Render video camera icon overlays
                if (media.mediaType == "VIDEO") {
                    Box(
                        modifier = Modifier
                            .padding(8.dp)
                            .align(Alignment.TopStart)
                            .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text("فيديو", color = Color.White, fontSize = 10.sp)
                        }
                    }
                }

                // Checkbox for selection overlay
                if (isSelectionMode) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                if (isChecked) Color.Black.copy(alpha = 0.2f) else SoftPinkAccent.copy(alpha = 0.1f)
                            )
                            .clickable { onCheckedChange(!isChecked) }
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = onCheckedChange,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(4.dp),
                            colors = CheckboxDefaults.colors(
                                checkedColor = DeepLoveRed,
                                uncheckedColor = Color.White
                            )
                        )
                    }
                }

                // Options Button (Delete)
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(4.dp)
                        .background(Color.Black.copy(alpha = 0.4f), CircleShape)
                        .size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "حذف الذكرى",
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            // Text section simulating Polaroid writing margin
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = media.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = RomanticBurgundy
                )
                Text(
                    text = media.description,
                    fontSize = 11.sp,
                    color = Color.DarkGray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 14.sp
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "بواسطة: ${if (media.sender == "HE") "🤵" else "👰"}",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                    Text(
                        text = android.text.format.DateFormat.format("yyyy-MM-dd", media.timestamp).toString(),
                        fontSize = 9.sp,
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}

// custom modifier help helper
fun Modifier.fillQueryHeight() = this.fillMaxWidth()
