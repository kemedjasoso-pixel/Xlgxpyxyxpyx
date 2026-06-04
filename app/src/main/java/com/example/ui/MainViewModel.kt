package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = AppRepository(database.dao)

    // --- Configurations & Names ---
    val nameHe = MutableStateFlow("أحمد 🤵")
    val nameShe = MutableStateFlow("سارة 👰")

    // The Anniversary Date (Format: yyyy-MM-dd)
    val anniversaryDate = MutableStateFlow("2024-10-14") 

    // Current logged in user in active space: "HE" or "SHE"
    private val _currentUser = MutableStateFlow("HE")
    val currentUser: StateFlow<String> = _currentUser.asStateFlow()

    // --- State Streams ---
    val allNotes: StateFlow<List<NoteEntity>> = repository.allNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allMessages: StateFlow<List<MessageEntity>> = repository.allMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allMedia: StateFlow<List<MediaEntity>> = repository.allMedia
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- UI Navigation and Authentication states ---
    val isCoupleSpaceUnlocked = MutableStateFlow(false)
    val isPrivateNotesUnlocked = MutableStateFlow(false)

    // PIN Codes
    val privateNotesPin = "1111" // Code to unlock fake secure notes
    val coupleSpacePin = "1403"  // Secret wedding/anniversary passcode to unlock the Love Space!

    init {
        // Pre-populate data if empty
        viewModelScope.launch {
            allNotes.take(1).collect { list ->
                if (list.isEmpty()) {
                    prepopulateDatabase()
                }
            }
        }
    }

    private suspend fun prepopulateDatabase() {
        // Helper notes
        repository.insertNote(
            NoteEntity(
                title = "قائمة المشتريات الأسبوعية 🛒",
                content = "1. حليب طازج\n2. قهوة عربية سريعة\n3. بيض طازج وخبز وجبن\n4. فاكهة متنوعة وموز\n5. صابون للأطباق ومناديل",
                isPrivate = false
            )
        )
        repository.insertNote(
            NoteEntity(
                title = "أفكار لهدايا عيد الميلاد 🎁",
                content = "1. شاحن لاسلكي سريع ثنائي\n2. محفظة جلدية فاخرة أو عطر كلاسيكي\n3. ساعة يد ذكية تدعم تتبع النشاط\n4. صندوق شوكولاتة فخم مع باقة ورد جميلة",
                isPrivate = true // Saved under privacy lock
            )
        )
        repository.insertNote(
            NoteEntity(
                title = "رقم الحساب البنكي للتوفير 🏦",
                content = "رقم الحساب الدولي: SA84 2000 0001 2345 6789 1011\nاسم البنك: بنك الراجحي\nالمستفيد: أحمد محمد العلي\nملاحظة: لا تشارك هذا الرقم مع أي شخص خارج فترات التحويل.",
                isPrivate = true
            )
        )
        repository.insertNote(
            NoteEntity(
                title = "أفكار سفر لوجهات الصيف ✈",
                content = "- جزر المالديف (استرخاء تام ومناظر بحرية ساحرة)\n- بالي، إندونيسيا (طبيعة جبلية وخضرة خلابة وأنشطة ممتعة)\n- البندقية، إيطاليا (مدينة رومانسية وممرات مائية شهيرة)\n- كابا دوكيا، تركيا (ركوب المناطيد عند شروق الشمس الكاتم للأنفاس)",
                isPrivate = false
            )
        )

        // Pre-populate Gallery files (High quality Unsplash images)
        repository.insertMedia(
            MediaEntity(
                title = "لحظة الغروب الساحر 🌅",
                description = "وعدنا بأن نبقى معاً دائماً تحت هذه الشمس الدافئة الودودة.",
                mediaUrl = "https://images.unsplash.com/photo-1518199266791-5375a83190b7?auto=format&fit=crop&w=800&q=80",
                mediaType = "IMAGE",
                sender = "HE"
            )
        )
        repository.insertMedia(
            MediaEntity(
                title = "دفء القهوة والمطر الأول ☕",
                description = "أول فنجان قهوة دافئ شربناه معاً في ذلك المقهى الصغير الهادئ والمطر يغسل زجاج النافذة.",
                mediaUrl = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?auto=format&fit=crop&w=800&q=80",
                mediaType = "IMAGE",
                sender = "SHE"
            )
        )
        repository.insertMedia(
            MediaEntity(
                title = "رحلتنا الشاطئية الأولى 🌊",
                description = "ركضنا على الرمال الناعمة وحفرنا أسماءنا في قلوب لا تمسحها أمواج البحر.",
                mediaUrl = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=800&q=80",
                mediaType = "IMAGE",
                sender = "HE"
            )
        )
        
        // Let's add a simulated video media item
        repository.insertMedia(
            MediaEntity(
                title = "ضحكات تحت حبال النور المضيئة ✨",
                description = "فيديو قصير لطيف صورته سارة وهي تضحك بخجل تحت حديقة النجوم المضاءة بالفوانيس الصيفية.",
                mediaUrl = "https://images.unsplash.com/photo-1494972308805-463bc619b34e?auto=format&fit=crop&w=800&q=80",
                mediaType = "VIDEO",
                sender = "SHE"
            )
        )

        // Pre-populate sweet starter messages
        repository.insertMessage(
            MessageEntity(
                sender = "HE",
                senderName = "أحمد",
                text = "أهلاً يا نبض قلبي وحياتي! ❤ لقد صنعت لنا هذا التطبيق السري الرائع والخاص جداً ليكون فضائنا الدافئ لمشاركة الصور والذكريات والدردشة بكل خصوصية وأمان وبدون إزعاج أي أحد. 🤵✨",
                timestamp = System.currentTimeMillis() - 600000
            )
        )
        repository.insertMessage(
            MessageEntity(
                sender = "SHE",
                senderName = "سارة",
                text = "يا إلهي!!! هذا أجمل وألطف تطبيق رأيته في حياتي كلها! 😍❤ لا أصدق أن لدينا مكاننا الخاص المخبأ خلف آلة الملاحظات! أحبك جداً جداً يا روحي وسعيدة بتسجيل ذكرياتنا الدافئة هنا دائماً 👰🌸",
                timestamp = System.currentTimeMillis() - 300000,
                reactionHe = "❤️"
            )
        )
        repository.insertMessage(
            MessageEntity(
                sender = "HE",
                senderName = "أحمد",
                text = "وأنا أعشقك يا كل حياتي! انظري إلى معرض الذكريات، لقد قمت برفع أولى صورنا هناك 🌅 ويمكنك تحميل كل الصور دفعة واحدة أو اختيارياً بنقرة زر بسيطة!",
                timestamp = System.currentTimeMillis() - 100000,
                reactionShe = "😍"
            )
        )
    }

    // --- User Profile Swapper ---
    fun switchUser(userRole: String) {
        if (userRole == "HE" || userRole == "SHE") {
            _currentUser.value = userRole
        }
    }

    fun getPartnerName(): String {
        return if (_currentUser.value == "HE") nameShe.value else nameHe.value
    }

    fun getCurrentUserName(): String {
        return if (_currentUser.value == "HE") nameHe.value else nameShe.value
    }

    // --- Calculate Days Together ---
    fun getDaysTogetherCount(): Long {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val dateAnniv = sdf.parse(anniversaryDate.value) ?: return 520
            val diffMs = System.currentTimeMillis() - dateAnniv.time
            diffMs / (1000 * 60 * 60 * 24)
        } catch (e: Exception) {
            520
        }
    }

    // --- Custom Anniversary Configuration ---
    fun updateAnniversaryDate(newDateStr: String) {
        anniversaryDate.value = newDateStr
    }

    fun updateNames(he: String, she: String) {
        if (he.isNotBlank()) nameHe.value = he
        if (she.isNotBlank()) nameShe.value = she
    }

    // --- Notes Disguise Actions ---
    fun addNote(title: String, content: String, isPrivate: Boolean) {
        viewModelScope.launch {
            repository.insertNote(NoteEntity(title = title, content = content, isPrivate = isPrivate))
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }

    // --- Chat Room Actions ---
    fun sendChatMessage(text: String, mediaUrl: String? = null, mediaType: String? = null) {
        viewModelScope.launch {
            val senderRole = _currentUser.value
            val senderNameStr = if (senderRole == "HE") "أحمد" else "سارة"
            val msg = MessageEntity(
                sender = senderRole,
                senderName = senderNameStr,
                text = text,
                mediaUrl = mediaUrl,
                mediaType = mediaType
            )
            repository.insertMessage(msg)
        }
    }

    fun addChatReaction(messageId: Int, reaction: String) {
        viewModelScope.launch {
            if (_currentUser.value == "HE") {
                repository.updateReactionHe(messageId, reaction)
            } else {
                repository.updateReactionShe(messageId, reaction)
            }
        }
    }

    fun removeChatReaction(messageId: Int) {
        viewModelScope.launch {
            if (_currentUser.value == "HE") {
                repository.updateReactionHe(messageId, null)
            } else {
                repository.updateReactionShe(messageId, null)
            }
        }
    }

    fun deleteMessage(msgId: Int) {
        viewModelScope.launch {
            repository.deleteMessageById(msgId)
        }
    }

    // --- Memories Gallery Actions ---
    fun addMediaItem(title: String, description: String, mediaUrl: String, mediaType: String) {
        viewModelScope.launch {
            val visualItem = MediaEntity(
                title = title,
                description = description,
                mediaUrl = mediaUrl,
                mediaType = mediaType,
                sender = _currentUser.value
            )
            repository.insertMedia(visualItem)
            
            // Auto add notification card message to the chat
            val senderNameStr = if (_currentUser.value == "HE") "أحمد" else "سارة"
            val mediaTypeText = if (mediaType == "VIDEO") "مقطع فيديو 🎥" else "صورة جديدة 📸"
            val chatNotification = MessageEntity(
                sender = _currentUser.value,
                senderName = senderNameStr,
                text = "لقد قمت بإضافة $mediaTypeText إلى معرض ذكرياتنا المشترك! عنوانها: \"$title\" ✨",
                mediaUrl = mediaUrl,
                mediaType = mediaType
            )
            repository.insertMessage(chatNotification)
        }
    }

    fun deleteMediaItem(mediaId: Int) {
        viewModelScope.launch {
            repository.deleteMediaById(mediaId)
        }
    }
}
