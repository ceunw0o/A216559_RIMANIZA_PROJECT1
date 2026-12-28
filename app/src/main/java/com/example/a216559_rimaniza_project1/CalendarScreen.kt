package com.example.a216559_rimaniza_project1

//CalendarScreen: display calendar screen untuk pantau dorang punya mood ikut hari atau bulan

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216559_rimaniza_project1.ui.theme.*
import java.util.Calendar

@Composable
fun CalendarScreen(
    viewModel: MoodViewModel, //LAB 4: guna viewModel yg sama
    onNavigate: (String) -> Unit
) {
    val bg = MaterialTheme.colorScheme.background
    val white = MaterialTheme.colorScheme.surface
    val purple = MaterialTheme.colorScheme.primary
    val greyText = MaterialTheme.colorScheme.onSurfaceVariant

    val today = remember { Calendar.getInstance() } //LAB 4: kira bilangan hari dalam bulan berkenaan dan hari pertama dlm seminggu
    var selectedMonth by remember { mutableIntStateOf(today.get(Calendar.MONTH)) }
    var selectedYear by remember { mutableIntStateOf(today.get(Calendar.YEAR)) }

    var showNoEntryDialog by remember { mutableStateOf(false) }
    var selectedDayWithoutEntry by remember { mutableIntStateOf(0) }

    val months = listOf(
        "January", "February", "March", "April",
        "May", "June", "July", "August",
        "September", "October", "November", "December"
    )

    val calendar = Calendar.getInstance().apply {
        set(selectedYear, selectedMonth, 1)
    }

    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    val firstDayOffset = calendar.get(Calendar.DAY_OF_WEEK) - 1

    val monthEntries = viewModel.entries.filter {
        it.month == selectedMonth && it.year == selectedYear
    }

    if (showNoEntryDialog) {
        AlertDialog(
            onDismissRequest = { showNoEntryDialog = false },
            title = { Text("No Entry", fontWeight = FontWeight.Bold) },
            text = { Text("No mood entry recorded for $selectedDayWithoutEntry ${months[selectedMonth]} $selectedYear.") },
            confirmButton = {
                TextButton(
                    onClick = { showNoEntryDialog = false }
                ) {
                    Text("OK", fontWeight = FontWeight.Bold, color = purple)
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
            title = "Calendar",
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
                    text = "My Mood Calendar",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = purple,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Look back at your daily feelings",
                    style = MaterialTheme.typography.bodyMedium,
                    color = greyText,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = {
                                if (selectedMonth == 0) {
                                    selectedMonth = 11
                                    selectedYear--
                                } else {
                                    selectedMonth--
                                }
                            }) {
                                Text("‹", fontSize = 28.sp, color = purple, fontWeight = FontWeight.Bold)
                            }

                            Text(
                                text = "${months[selectedMonth]} $selectedYear", //months dengan year kita pilih nk display
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            IconButton(onClick = {
                                if (selectedMonth == 11) {
                                    selectedMonth = 0
                                    selectedYear++
                                } else {
                                    selectedMonth++
                                }
                            }) {
                                Text("›", fontSize = 28.sp, color = purple, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        val weekdays = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
                        Row(modifier = Modifier.fillMaxWidth()) { //display hari guna ROW
                            weekdays.forEach { day ->
                                Text(
                                    text = day,
                                    modifier = Modifier.weight(1f),
                                    textAlign = TextAlign.Center,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = greyText,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        val totalCells = firstDayOffset + daysInMonth
                        val numberOfRows = (totalCells + 6) / 7

                        repeat(numberOfRows) { rowIndex -> //LAB 4: untuk create grid calendar
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                repeat(7) { columnIndex -> //LAB 4: untuk create grid calendar
                                    val dayNumber = rowIndex * 7 + columnIndex - firstDayOffset + 1

                                    if (dayNumber in 1..daysInMonth) {
                                        val entryForDay = monthEntries.lastOrNull { it.dayOfMonth == dayNumber } //LAB 4: kalau tarikh tu ada record mood, petak tarikh tu akan ada warna ikut warna n emoji mood

                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(52.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(
                                                    if (entryForDay != null) moodColor(entryForDay.mood).copy(alpha = 0.25f)
                                                    else MaterialTheme.colorScheme.surfaceContainerHigh
                                                )
                                                .clickable {
                                                    if (entryForDay != null) {
                                                        viewModel.openEntry(entryForDay)
                                                        onNavigate("entry_details")
                                                    } else {
                                                        selectedDayWithoutEntry = dayNumber
                                                        showNoEntryDialog = true
                                                    }
                                                }
                                                .padding(4.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text(
                                                    text = "$dayNumber", //nombor tarikh dlm calendar
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = if (entryForDay != null) FontWeight.Bold else FontWeight.Normal
                                                )

                                                if (entryForDay != null) {
                                                    Text(
                                                        text = moodFace(entryForDay.mood), //emoji mood dalam tarikh yg kita isi entry
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }
                                    } else {
                                        Spacer(modifier = Modifier.weight(1f).height(52.dp))
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Text(
                    text = "Entries for ${months[selectedMonth]} $selectedYear", //dia akan display bulan and tahun kita isi entry tu
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = purple,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            if (monthEntries.isEmpty()) { //kalau entry tu empty kt tarikh tu dia akan display ni
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = white),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Text(
                            text = "No mood entry recorded for this month.",
                            modifier = Modifier.padding(20.dp),
                            color = greyText,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            } else { //kalau entry untuk tarikh tu tak empty dia akan display ni
                items(monthEntries.reversed()) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                            .clickable {
                                viewModel.openEntry(entry) //LAB 4: kalau card entry tu kena tekan, dia akan simpan entry tu kt viewModel dan bawak user ke EntryDetailsScreen (tekan symbol > ni)
                                onNavigate("entry_details")
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = white),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(moodColor(entry.mood)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = moodFace(entry.mood), //display emoji mood tu
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = entry.formattedDate, //display tarikh entry tu diisi
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Mood: ${entry.mood.uppercase()}", //display mood apa yg dipilih dalam huruf besar
                                    style = MaterialTheme.typography.bodySmall,
                                    color = purple,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(text = "›", fontSize = 24.sp, color = greyText) //kalau tekan ni dia akan navigate pergi EntryDetailsScreen
                        }
                    }
                }
            }
        }
    }
}
