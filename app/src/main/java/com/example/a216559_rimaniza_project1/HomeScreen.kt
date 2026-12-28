package com.example.a216559_rimaniza_project1
//SCREEN UTAMA
//HomeScreen: screen Entries untuk display mood overview, and senarai entry yg dh saved

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216559_rimaniza_project1.ui.theme.*
import java.util.Calendar

@Composable
fun HomeScreen(
    viewModel: MoodViewModel, //Lab 4: guna viewModel yg sama (ui akan dikemaskini auto sbb guna recomposition)
    onNavigate: (String) -> Unit //untuk pindah ke screen lain
) {
    val bg = MaterialTheme.colorScheme.background
    val white = MaterialTheme.colorScheme.surface
    val purple = MaterialTheme.colorScheme.primary
    val textColor = MaterialTheme.colorScheme.onSurface
    val greyText = MaterialTheme.colorScheme.onSurfaceVariant

    val today = remember { Calendar.getInstance() }
    var selectedMonth by remember { mutableIntStateOf(today.get(Calendar.MONTH)) }
    var selectedYear by remember { mutableIntStateOf(today.get(Calendar.YEAR)) }

    val months = listOf(
        "January", "February", "March", "April",
        "May", "June", "July", "August",
        "September", "October", "November", "December"
    )

    val monthEntries = viewModel.entries.filter {
        it.month == selectedMonth && it.year == selectedYear
    }
    val savedEntry = monthEntries.lastOrNull() //ambil entry yg paling latest untuk bulan yg dipilih

    var entryToDelete by remember { mutableStateOf<MoodEntry?>(null) }

    if (entryToDelete != null) {
        AlertDialog(
            onDismissRequest = { entryToDelete = null },
            title = { Text("Delete Entry", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to delete this entry?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        val item = entryToDelete
                        if (item != null) {
                            viewModel.deleteEntry(item)
                        }
                        entryToDelete = null
                    }
                ) {
                    Text("Delete", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { entryToDelete = null }
                ) {
                    Text("Cancel", color = textColor)
                }
            },
            shape = RoundedCornerShape(16.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Lab3TopBar(
            title = "${months[selectedMonth]} $selectedYear",
            onPrevMonth = {
                if (selectedMonth == 0) {
                    selectedMonth = 11
                    selectedYear--
                } else {
                    selectedMonth--
                }
            },
            onNextMonth = {
                if (selectedMonth == 11) {
                    selectedMonth = 0
                    selectedYear++
                } else {
                    selectedMonth++
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = "Hi, ${viewModel.currentUserName}! 👋",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Welcome back! Let's track your well-being today.",
                fontSize = 13.sp,
                color = greyText
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                // Mood overview card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "How are you?",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            MoodItem("^_^", "rad", RadColor) {
                                viewModel.selectedMood = "rad"
                                onNavigate("add_entry")
                            }
                            MoodItem("•_•", "good", GoodColor) {
                                viewModel.selectedMood = "good"
                                onNavigate("add_entry")
                            }
                            MoodItem("-_-", "meh", MehColor) {
                                viewModel.selectedMood = "meh"
                                onNavigate("add_entry")
                            }
                            MoodItem("T_T", "bad", BadColor) {
                                viewModel.selectedMood = "bad"
                                onNavigate("add_entry")
                            }
                            MoodItem("x_x", "awful", AwfulColor) {
                                viewModel.selectedMood = "awful"
                                onNavigate("add_entry")
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }

            //LAB 4: kalau belum ada entry dia akan display yg ni bermaksud entry still kosong
            if (savedEntry == null) {
                item {
                    Spacer(modifier = Modifier.height(20.dp))

                    Image(
                        painter = painterResource(R.drawable.confused),
                        contentDescription = "Mood illustration",
                        modifier = Modifier.size(160.dp)
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "No entries for ${months[selectedMonth]} $selectedYear",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Tap a mood above or the PLUS button to add one.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = greyText,
                        textAlign = TextAlign.Center
                    )
                }

                //LAB 4: kalau dah ada entry dia akan paparkan motivational code dengan data entry yg user dah isi
            } else {
                item {
                    // Motivational Quote Card
                    val moodQuote = moodQuoteFor(savedEntry.mood)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 26.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "✦ A LITTLE REMINDER FOR YOU ✦",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF986C8D),
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            Text(
                                text = "“$moodQuote”",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF583B55),
                                textAlign = TextAlign.Center,
                                lineHeight = 30.sp
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            Text(
                                text = "One day at a time. 🌷",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF936F89)
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(20.dp))
                }

                //LAB 4: dia akan paparkan senarai card entry yg dh saved ikut urutan yg terbaru hingga lama
                items(viewModel.entries.reversed()) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .clickable {
                                viewModel.openEntry(entry)
                                onNavigate("entry_details")
                            },
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = white),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(62.dp)
                                        .clip(CircleShape)
                                        .background(moodColor(entry.mood)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = moodFace(entry.mood), //dia akan display emoji mood yg kita tekan dari add entry
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = entry.formattedDate.uppercase(), //tarikh bila data baru td dh saved dia display kt homescreen
                                        style = MaterialTheme.typography.labelSmall,
                                        color = greyText,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(3.dp))

                                    Text(
                                        text = entry.mood, //dia keluar apa NAMA mood yg kita pilih tu cth BAD
                                        style = MaterialTheme.typography.headlineMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = textColor
                                    )
                                }

                                Box {
                                    var menuExpanded by remember { mutableStateOf(false) }
                                    Text(
                                        text = "•••",
                                        fontSize = 18.sp,
                                        color = greyText,
                                        modifier = Modifier
                                            .clickable { menuExpanded = true }
                                            .padding(4.dp)
                                    )
                                    DropdownMenu(
                                        expanded = menuExpanded,
                                        onDismissRequest = { menuExpanded = false }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Edit") },
                                            onClick = {
                                                menuExpanded = false
                                                viewModel.startEditing(entry)
                                                onNavigate("add_entry")
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Delete") },
                                            onClick = {
                                                menuExpanded = false
                                                entryToDelete = entry
                                            }
                                        )
                                    }
                                }
                            }

                            if (entry.emotions.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(20.dp))

                                Text(
                                    text = "EMOTIONS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = greyText,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                entry.emotions //display emotions apa yg kita tekan dari AddEntryScreen
                                    .sorted()
                                    .chunked(2)
                                    .forEach { rowItems ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            rowItems.forEach { emotion ->
                                                EntryTag(
                                                    text = emotion,
                                                    emoji = emotionEmoji(emotion),
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))
                                    }
                            }

                            if (entry.sleep.isNotEmpty() || entry.food.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "DAILY ACTIVITIES",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = greyText,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                if (entry.sleep.isNotEmpty() && entry.food.isNotEmpty()) {
                                    Row( //kalau dia pilih sleep dengan food
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        EntryTag(
                                            text = entry.sleep, //display sleep entry apa
                                            emoji = "🌙",
                                            modifier = Modifier.weight(1f)
                                        )

                                        EntryTag(
                                            text = entry.food, //display food entry apa
                                            emoji = "🍽️",
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                } else if (entry.sleep.isNotEmpty()) { //kalau dia pilih sleep je
                                    EntryTag(
                                        text = entry.sleep,
                                        emoji = "🌙"
                                    )
                                } else {
                                    EntryTag(
                                        text = entry.food,
                                        emoji = "🍽️"
                                    )
                                }
                            }

                            if (entry.journal.isNotBlank()) {
                                Spacer(modifier = Modifier.height(20.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .width(4.dp)
                                            .height(44.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(purple)
                                    )

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column {
                                        Text(
                                            text = "MY JOURNAL",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = greyText,
                                            fontWeight = FontWeight.Bold
                                        )

                                        Spacer(modifier = Modifier.height(5.dp))

                                        Text(
                                            text = entry.journal, //display apa journal yg dia type tadi
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = textColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Your feelings are worth remembering. ✨",
                        style = MaterialTheme.typography.bodyMedium,
                        color = greyText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }

        Text(
            text = "A216559",
            color = purple,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(8.dp),
            fontWeight = FontWeight.Bold
        )
    }
}

fun moodQuoteFor(mood: String): String {
    return when (mood) {
        "rad" -> "Keep shining and enjoy the beautiful moments in your life."
        "good" -> "Appreciate the little things that make your day brighter."
        "meh" -> "Not every day needs to be exciting. Small steps still matter."
        "bad" -> "It's okay to have difficult days. Give yourself time."
        "awful" -> "Be gentle with yourself. You deserve care and support."
        else -> "Every feeling matters."
    }
}

fun moodColor(mood: String): Color {
    return when (mood) {
        "rad" -> RadColor
        "good" -> GoodColor
        "meh" -> MehColor
        "bad" -> BadColor
        "awful" -> AwfulColor
        else -> Color.LightGray
    }
}

fun moodFace(mood: String): String {
    return when (mood) {
        "rad" -> "^_^"
        "good" -> "•_•"
        "meh" -> "-_-"
        "bad" -> "T_T"
        "awful" -> "x_x"
        else -> "•_•"
    }
}

fun emotionEmoji(emotion: String): String {
    return when (emotion) {
        "happy" -> "😊"
        "excited" -> "🤩"
        "grateful" -> "💖"
        "relaxed" -> "😌"
        "calm" -> "🌸"
        "tired" -> "😴"
        "bored" -> "😐"
        "anxious" -> "😟"
        "angry" -> "😠"
        "stressed" -> "😣"
        "sad" -> "😢"
        "loved" -> "🥰"
        else -> "💗"
    }
}

@Composable
//LAB 4: setiap Card entry ada EntryTag ni yg ada activities yg dorang dah pilih
fun EntryTag(
    text: String,
    emoji: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = emoji,
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun MoodItem(
    emoji: String,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 16.sp,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
