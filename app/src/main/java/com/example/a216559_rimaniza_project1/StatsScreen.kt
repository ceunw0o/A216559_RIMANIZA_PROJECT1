package com.example.a216559_rimaniza_project1

//StatsScreen: untuk paparkan analisis & graf percentage mood kita

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216559_rimaniza_project1.ui.theme.*

@Composable
fun StatsScreen(
    viewModel: MoodViewModel,
    onNavigate: (String) -> Unit
) {
    val bg = MaterialTheme.colorScheme.background
    val white = MaterialTheme.colorScheme.surface
    val purple = MaterialTheme.colorScheme.primary
    val greyText = MaterialTheme.colorScheme.onSurfaceVariant

    val moods = listOf(
        Pair("rad", RadColor),
        Pair("good", GoodColor),
        Pair("meh", MehColor),
        Pair("bad", BadColor),
        Pair("awful", AwfulColor)
    )

    val mostCommonMood = if (viewModel.entries.isEmpty()) "No entries yet"
    else viewModel.entries.groupingBy { it.mood }.eachCount().maxByOrNull { it.value }?.key ?: "None"
    //LAB 4: untuk cari mood yg paling kerap di record kan oleh users

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Lab3TopBar(
            title = "Stats",
            showMonthNav = false
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "My Mood Statistics",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = purple,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Understand your daily mood patterns",
                    style = MaterialTheme.typography.bodyMedium,
                    color = greyText,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                // Total Entries & Frequent Mood Cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = white),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Total Entries",
                                style = MaterialTheme.typography.labelMedium,
                                color = greyText,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "${viewModel.entries.size}", //LAB 4: kira jumlah keseluruhan record yg dh simpan
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = purple
                            )
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = white),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Frequent Mood",
                                style = MaterialTheme.typography.labelMedium,
                                color = greyText,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = mostCommonMood.uppercase(), //display mood apa yg paling banyak
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = purple
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
            }

            item {
                // Mood Overview Progress Bars
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Mood Overview",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        moods.forEach { (moodName, color) -> //dia akan display mood name dgn emoji mood beserta warna mood tu
                            val count = viewModel.entries.count { it.mood == moodName }
                            val total = viewModel.entries.size
                            val progress = if (total == 0) 0f else count.toFloat() / total.toFloat()

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(color),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = moodFace(moodName), fontSize = 12.sp, color = Color.Black)
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Text(
                                        text = moodName.replaceFirstChar { it.uppercase() },
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Text(
                                    text = "$count entries", //display total entries setiap mood dlm card tu
                                    style = MaterialTheme.typography.bodySmall,
                                    color = greyText
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            LinearProgressIndicator( //LAb 4: paparkan bar ikut warna mood, ikut peratusan daripada total entry
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(5.dp)),
                                color = color,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )

                            Spacer(modifier = Modifier.height(14.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Text(
                    text = "Your Mood History", //LAB 4: Senarai ringkas Mood users
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = purple,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            if (viewModel.entries.isEmpty()) { //kalau journal KOSONG dia akan display ni
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = white)
                    ) {
                        Text(
                            text = "No entries yet. Tap the + button to add your first entry!",
                            modifier = Modifier.padding(20.dp),
                            color = greyText
                        )
                    }
                }
            } else { //kalau journal ADA DATA dia akan display ni
                items(viewModel.entries.reversed()) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                            .clickable {
                                viewModel.openEntry(entry)
                                onNavigate("entry_details")
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = white),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = entry.formattedDate, //tarikh journal tu di isi
                                    style = MaterialTheme.typography.labelSmall,
                                    color = greyText,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Mood: ${entry.mood}", //display mood apa kita tekan dari AddEntryScreen
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = purple
                                )
                            }

                            if (entry.journal.isNotBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = entry.journal, //kalau tak blank dia akan display apa ayat journal kita isi tu
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
