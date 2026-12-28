
package com.example.a216559_rimaniza_project1

//EntryDetailsScreen: untuk display details penuh mood yg dipilih

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun EntryDetailsScreen(
    viewModel: MoodViewModel,
    onBack: () -> Unit
) {
    val entry = viewModel.selectedEntry //LAB 4: ambil entry yg sedang dipilih daripada ViewModel

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            "‹ Back", //akan patah balik pergi screen calendar
            color = MaterialTheme.colorScheme.primary,
            fontSize = 20.sp,
            modifier = Modifier.clickable { onBack() }
        )

        Spacer(Modifier.height(20.dp))

        Text(
            "Entry Details",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(20.dp))

        if (entry == null) { //kalau takde entry so entry details dia pun takde, dia akan display ni
            Text("No entry selected.")
        } else { //kalau ada entry, dia ada entry details so dia akan display ni
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text(
                        SimpleDateFormat(
                            "dd MMMM yyyy",
                            Locale.ENGLISH
                        ).format(Date(entry.date)), //dia akan display tarikh dulu kt first column dalam card tu
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(Modifier.height(18.dp))

                    DetailField("Mood", entry.mood) //display choosen mood
                    DetailField(
                        "Emotions",
                        entry.emotions.joinToString().ifBlank { "None" }
                    )
                    DetailField("Sleep", entry.sleep) //display choosen sleep
                    DetailField("Eat", entry.food) //display choosen food
                    DetailField(
                        "Daily Reflection",
                        entry.journal.ifBlank { "No reflection" } //display journal yg kita type, kalau tkde dia keluar NO REFLECTION
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            Text(
                moodQuoteFor(entry.mood), //display quote bawah card based on mood apa yg kita dh pilih masa addentry
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun DetailField(label: String, value: String) {
    Text(
        label,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )

    Spacer(Modifier.height(5.dp))

    Text(value.ifBlank { "Not selected" })

    Spacer(Modifier.height(18.dp))
}
