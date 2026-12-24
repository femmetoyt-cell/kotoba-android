package app.kotoba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KotobaApp() }
    }
}

private enum class Page { HOME, KANA, KANJI, REVIEW }
private enum class KanaMode { HIRAGANA, KATAKANA }

@Composable
private fun KotobaApp() {
    var page by remember { mutableStateOf(Page.HOME) }
    MaterialTheme(colorScheme = lightColorScheme(
        primary = androidx.compose.ui.graphics.Color(0xFF315B52),
        secondary = androidx.compose.ui.graphics.Color(0xFFB66B4E),
        background = androidx.compose.ui.graphics.Color(0xFFF6F4EF),
        surface = androidx.compose.ui.graphics.Color(0xFFFFFEFB)
    )) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                NavigationBar {
                    listOf(Page.HOME, Page.KANA, Page.KANJI, Page.REVIEW).forEach { item ->
                        NavigationBarItem(
                            selected = page == item,
                            onClick = { page = item },
                            icon = { Text(when (item) { Page.HOME -> "⌂"; Page.KANA -> "あ"; Page.KANJI -> "漢"; Page.REVIEW -> "↻" }, fontSize = 20.sp) },
                            label = { Text(when (item) { Page.HOME -> "Home"; Page.KANA -> "Kana"; Page.KANJI -> "Kanji"; Page.REVIEW -> "Review" }) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(Modifier.padding(padding).fillMaxSize()) {
                when (page) {
                    Page.HOME -> HomeScreen(
                        onKana = { page = Page.KANA },
                        onKanji = { page = Page.KANJI },
                        onReview = { page = Page.REVIEW }
                    )
                    Page.KANA -> KanaScreen()
                    Page.KANJI -> KanjiScreen()
                    Page.REVIEW -> ReviewScreen()
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(onKana: () -> Unit, onKanji: () -> Unit, onReview: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text("ことば", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text("Japanese, built one step at a time.", style = MaterialTheme.typography.titleMedium)
        Text("Start with kana. Add kanji gradually. Then use what you know in real words and short sentences.")
        HomeCard("Kana foundations", "Learn all 46 basic hiragana and katakana.", "あ  ア", onKana)
        HomeCard("Kanji lessons", "Original component mnemonics, readings, and vocabulary.", "山 川 水", onKanji)
        HomeCard("Spaced review", "Practice recall and schedule the next review.", "復習", onReview)
        Text("Course progress", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        LinearProgressIndicator(progress = { 0.08f }, modifier = Modifier.fillMaxWidth())
        Text("Starter curriculum • 12 introductory kanji • frequency-ranked 1,000-kanji corpus not yet included",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun HomeCard(title: String, subtitle: String, symbol: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(symbol, fontSize = 27.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall)
            }
            Text("›", fontSize = 26.sp)
        }
    }
}

@Composable
private fun KanaScreen() {
    var mode by remember { mutableStateOf(KanaMode.HIRAGANA) }
    var revealed by remember { mutableStateOf(setOf<String>()) }
    val kana = if (mode == KanaMode.HIRAGANA) Curriculum.hiragana else Curriculum.katakana
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Kana", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Tap a character to reveal its pronunciation.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            SegmentedButton(selected = mode == KanaMode.HIRAGANA, onClick = { mode = KanaMode.HIRAGANA; revealed = emptySet() }, shape = SegmentedButtonDefaults.itemShape(0, 2)) { Text("Hiragana") }
            SegmentedButton(selected = mode == KanaMode.KATAKANA, onClick = { mode = KanaMode.KATAKANA; revealed = emptySet() }, shape = SegmentedButtonDefaults.itemShape(1, 2)) { Text("Katakana") }
        }
        Spacer(Modifier.height(14.dp))
        LazyColumn {
            items(kana.chunked(5)) { row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { item ->
                        Card(
                            modifier = Modifier.weight(1f).padding(vertical = 4.dp).clickable {
                                revealed = if (item.symbol in revealed) revealed - item.symbol else revealed + item.symbol
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(item.symbol, fontSize = 28.sp)
                                Text(if (item.symbol in revealed) item.romaji else "·", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                    repeat(5 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun KanjiScreen() {
    var selected by remember { mutableIntStateOf(0) }
    var showDetails by remember { mutableStateOf(false) }
    val lesson = Curriculum.starterKanji[selected]
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Kanji foundations", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("A cumulative starter sequence. Each lesson reuses familiar shapes and words; this is not yet the frequency-ranked 1,000-kanji course.")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Lesson ${selected + 1} of ${Curriculum.starterKanji.size}", modifier = Modifier.weight(1f))
            TextButton(onClick = { selected = 0; showDetails = false }) { Text("Restart") }
        }
        LinearProgressIndicator(progress = { (selected + 1).toFloat() / Curriculum.starterKanji.size }, modifier = Modifier.fillMaxWidth())
        Card(Modifier.fillMaxWidth().weight(1f), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(lesson.character, fontSize = 92.sp, color = MaterialTheme.colorScheme.primary, modifier = Modifier.align(Alignment.CenterHorizontally))
                Text(lesson.keyword, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(lesson.meaning)
                if (showDetails) {
                    HorizontalDivider()
                    Text("Components", fontWeight = FontWeight.SemiBold)
                    Text(lesson.components)
                    Text("Original memory image", fontWeight = FontWeight.SemiBold)
                    Text(lesson.mnemonic)
                    Text("On: ${lesson.onReadings}    Kun: ${lesson.kunReadings}")
                    Text("Vocabulary", fontWeight = FontWeight.SemiBold)
                    lesson.words.forEach { (word, meaning) -> Text("$word — $meaning") }
                    Text("Use it in a sentence", fontWeight = FontWeight.SemiBold)
                    Text(lesson.sentence, fontSize = 23.sp)
                    Text(lesson.translation, style = MaterialTheme.typography.bodySmall)
                }
                Spacer(Modifier.weight(1f))
                OutlinedButton(onClick = { showDetails = !showDetails }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (showDetails) "Hide lesson details" else "Reveal components, readings & words")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { selected = (selected - 1).coerceAtLeast(0); showDetails = false }, modifier = Modifier.weight(1f), enabled = selected > 0) { Text("Previous") }
                    Button(onClick = { selected = (selected + 1).coerceAtMost(Curriculum.starterKanji.lastIndex); showDetails = false }, modifier = Modifier.weight(1f), enabled = selected < Curriculum.starterKanji.lastIndex) { Text("Next") }
                }
            }
        }
    }
}

@Composable
private fun ReviewScreen() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("kotoba_reviews", 0) }
    var index by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("Choose how well you recalled the meaning.") }
    val lesson = Curriculum.starterKanji[index]
    var state by remember(index) {
        mutableStateOf(ReviewState(
            stabilityDays = prefs.getFloat(lesson.character + "_stability", 0.4f).toDouble(),
            difficulty = prefs.getFloat(lesson.character + "_difficulty", 5.0f).toDouble(),
            repetitions = prefs.getInt(lesson.character + "_reps", 0)
        ))
    }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Review", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Recall the meaning before revealing it.")
        Card(Modifier.fillMaxWidth().weight(1f), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(lesson.character, fontSize = 104.sp, color = MaterialTheme.colorScheme.primary)
                Text(lesson.keyword, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(lesson.onReadings + " · " + lesson.kunReadings)
                Text(feedback, style = MaterialTheme.typography.bodyMedium)
            }
        }
        Text("How well did you remember?")
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Grade.entries.forEach { grade ->
                Button(onClick = {
                    val result = ReviewScheduler.review(state, grade)
                    state = result.state
                    prefs.edit().putFloat(lesson.character + "_stability", result.state.stabilityDays.toFloat())
                        .putFloat(lesson.character + "_difficulty", result.state.difficulty.toFloat())
                        .putInt(lesson.character + "_reps", result.state.repetitions)
                        .putLong(lesson.character + "_due_at", System.currentTimeMillis() + (result.intervalDays * 86_400_000.0).toLong()).apply()
                    feedback = when (grade) {
                        Grade.AGAIN -> "Again • review immediately"
                        Grade.HARD -> "Hard • next in %.1f days".format(result.intervalDays)
                        Grade.GOOD -> "Good • next in %.1f days".format(result.intervalDays)
                        Grade.EASY -> "Easy • next in %.1f days".format(result.intervalDays)
                    }
                    index = (index + 1) % Curriculum.starterKanji.size
                }, modifier = Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 4.dp, vertical = 10.dp)) {
                    Text(grade.name.lowercase().replaceFirstChar { it.uppercase() }, fontSize = 11.sp)
                }
            }
        }
        Text("Scheduling engine is an explicitly provisional FSRS-style implementation; not yet validated as a canonical FSRS port.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
