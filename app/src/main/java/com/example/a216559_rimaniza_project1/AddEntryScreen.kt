package com.example.a216559_rimaniza_project1

//AddEntryScreen: untuk user add new entry mood dorang

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216559_rimaniza_project1.ui.theme.*

@Composable
fun AddEntryScreen(
    viewModel: MoodViewModel,
    onSave: () -> Unit,
    onBack: () -> Unit
) {
    val bg = MaterialTheme.colorScheme.background
    val white = MaterialTheme.colorScheme.surface
    val purple = MaterialTheme.colorScheme.primary
    val greyText = MaterialTheme.colorScheme.onSurfaceVariant

    var isEmotionsExpanded by remember { mutableStateOf(true) }
    var isSleepExpanded by remember { mutableStateOf(true) }
    var isFoodExpanded by remember { mutableStateOf(true) }
    var isJournalExpanded by remember { mutableStateOf(true) }

    //LAB 4: Ni motivational quotes yg akan keluar kalau user select mood
    val selfCareSuggestion = when (viewModel.selectedMood) {
        "rad" -> "Enjoy your good mood and appreciate the little moments today."
        "good" -> "Keep your positive energy and remember to take a short break."
        "meh" -> "Try getting some fresh air or doing something you enjoy."
        "bad" -> "Take things slowly today and talk to someone you trust."
        "awful" -> "Be gentle with yourself and reach out for support if needed."
        else -> "Choose your mood to see a simple self-care suggestion."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Lab3TopBar(
            title = "Add New Entry",
            showMonthNav = false,
            onDiamondClick = onBack
        )

        Text(
            text = "‹ Back",
            color = purple,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .clickable { onBack() }
                .padding(horizontal = 16.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "How are you feeling today?",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Take a moment to record your day.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = greyText,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // Mood Selection Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Choose your mood",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            SelectMoodItem(
                                "^_^", "rad", RadColor,
                                viewModel.selectedMood == "rad"
                            ) {
                                viewModel.selectedMood = "rad" //LAB 4: lepas user dah pilih mood, dia akan simpan data ni dalam viewModel.slectedMood
                            }

                            SelectMoodItem(
                                "•_•", "good", GoodColor,
                                viewModel.selectedMood == "good"
                            ) {
                                viewModel.selectedMood = "good"
                            }

                            SelectMoodItem(
                                "-_-", "meh", MehColor,
                                viewModel.selectedMood == "meh"
                            ) {
                                viewModel.selectedMood = "meh"
                            }

                            SelectMoodItem(
                                "T_T", "bad", BadColor,
                                viewModel.selectedMood == "bad"
                            ) {
                                viewModel.selectedMood = "bad"
                            }

                            SelectMoodItem(
                                "x_x", "awful", AwfulColor,
                                viewModel.selectedMood == "awful"
                            ) {
                                viewModel.selectedMood = "awful"
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = if (viewModel.selectedMood.isEmpty()) {
                                "Select one mood"
                            } else {
                                "Selected mood: ${viewModel.selectedMood}"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = purple
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // Selfcare suggestions card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF4EB)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "🌿 A Little Care for Today",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF355B42)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = selfCareSuggestion,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF355B42)
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // Emotions Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateContentSize(), //untuk activities punya Card boleh bukak n tutup
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    isEmotionsExpanded = !isEmotionsExpanded
                                },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "💗 Emotions",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (isEmotionsExpanded) "▲" else "▼",
                                color = purple,
                                fontSize = 16.sp
                            )
                        }

                        if (isEmotionsExpanded) {
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "You can select more than one emotion.",
                                style = MaterialTheme.typography.bodySmall,
                                color = greyText
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            val emotions = listOf(
                                "happy", "excited", "grateful", "relaxed",
                                "calm", "tired", "bored", "anxious",
                                "angry", "stressed", "sad", "loved"
                            )

                            emotions.chunked(4).forEach { rowItems ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    rowItems.forEach { emotion ->
                                        ActivityItem(
                                            label = emotion,
                                            emoji = emotionEmoji(emotion), //emoji tu baca dari homescreen
                                            isSelected = emotion in viewModel.selectedEmotions,
                                            onClick = {
                                                viewModel.selectedEmotions =
                                                    if (emotion in viewModel.selectedEmotions) {
                                                        viewModel.selectedEmotions - emotion
                                                    } else {
                                                        viewModel.selectedEmotions + emotion
                                                    }
                                            }
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // Sleep Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateContentSize(), //LAB 4: membolehkan Card ni bukak n tutup
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    isSleepExpanded = !isSleepExpanded
                                },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🌙 Sleep",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (isSleepExpanded) "▲" else "▼",
                                color = purple,
                                fontSize = 16.sp
                            )
                        }

                        if (isSleepExpanded) {
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "How was your sleep?",
                                style = MaterialTheme.typography.bodySmall,
                                color = greyText
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                ActivityItem(
                                    "good sleep", "😴",
                                    viewModel.selectedSleep == "good sleep"
                                ) {
                                    viewModel.selectedSleep = "good sleep"
                                }

                                ActivityItem(
                                    "medium sleep", "🌙",
                                    viewModel.selectedSleep == "medium sleep"
                                ) {
                                    viewModel.selectedSleep = "medium sleep"
                                }

                                ActivityItem(
                                    "bad sleep", "🥱",
                                    viewModel.selectedSleep == "bad sleep"
                                ) {
                                    viewModel.selectedSleep = "bad sleep"
                                }

                                ActivityItem(
                                    "sleep early", "🛏️",
                                    viewModel.selectedSleep == "sleep early"
                                ) {
                                    viewModel.selectedSleep = "sleep early"
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // Food Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateContentSize(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    isFoodExpanded = !isFoodExpanded
                                },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🍽️ Food",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (isFoodExpanded) "▲" else "▼",
                                color = purple,
                                fontSize = 16.sp
                            )
                        }

                        if (isFoodExpanded) {
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "What did you eat today?",
                                style = MaterialTheme.typography.bodySmall,
                                color = greyText
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                ActivityItem(
                                    "breakfast", "🍳",
                                    viewModel.selectedFood == "breakfast"
                                ) {
                                    viewModel.selectedFood = "breakfast"
                                }

                                ActivityItem(
                                    "lunch", "🍱",
                                    viewModel.selectedFood == "lunch"
                                ) {
                                    viewModel.selectedFood = "lunch"
                                }

                                ActivityItem(
                                    "dinner", "🍝",
                                    viewModel.selectedFood == "dinner"
                                ) {
                                    viewModel.selectedFood = "dinner"
                                }

                                ActivityItem(
                                    "snack", "🍪",
                                    viewModel.selectedFood == "snack"
                                ) {
                                    viewModel.selectedFood = "snack"
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // Journal Card - untuk type mood apa yg kita rasa dlm TextField
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateContentSize(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    isJournalExpanded = !isJournalExpanded
                                },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "📝 My Journal",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (isJournalExpanded) "▲" else "▼",
                                color = purple,
                                fontSize = 16.sp
                            )
                        }

                        if (isJournalExpanded) {
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Write something about your day.",
                                style = MaterialTheme.typography.bodySmall,
                                color = greyText
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            TextField(
                                value = viewModel.journal,
                                onValueChange = { viewModel.journal = it },
                                label = { Text("Write your mood") },
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 3
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onSave,//LAB 4: kalau tekan button ni, dia akan panggil viewModel.
                    enabled = viewModel.selectedMood.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Save My Entry",
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Choose a mood before saving your entry.",
                    style = MaterialTheme.typography.bodySmall,
                    color = greyText
                )

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun SelectMoodItem(
    emoji: String,
    label: String,
    color: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(if (isSelected) 54.dp else 45.dp)
                .clip(CircleShape)
                .background(
                    if (isSelected) color else color.copy(alpha = 0.65f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun ActivityItem(
    label: String,
    emoji: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(72.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(
                    if (isSelected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceContainerHigh
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 24.sp
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )

        if (isSelected) {
            Text(
                text = "✓",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 14.sp
            )
        }
    }
}
