package com.example.a216559_rimaniza_project1
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//MoodEntry: Function dia data class untuk simpan Entry mood yg user isi
data class MoodEntry(
    val id: Long = System.currentTimeMillis(),
    val mood: String,
    val emotions: Set<String> = emptySet(),
    val sleep: String = "",
    val food: String = "",
    val journal: String = "",
    val date: Long = System.currentTimeMillis()
) {
    val formattedDate: String
        get() = SimpleDateFormat("dd MMMM yyyy", Locale.ENGLISH).format(Date(date))

    val dayOfMonth: Int
        get() = SimpleDateFormat("d", Locale.ENGLISH).format(Date(date)).toIntOrNull() ?: 1

    val month: Int
        get() = SimpleDateFormat("M", Locale.ENGLISH).format(Date(date)).toIntOrNull()?.minus(1) ?: 0

    val year: Int
        get() = SimpleDateFormat("yyyy", Locale.ENGLISH).format(Date(date)).toIntOrNull() ?: 2026
}
