package com.example.a216559_rimaniza_project1

//MoodViewModel: untuk uruskan record mood & borang (basically untuk user view entry)

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MoodViewModel : ViewModel() {

    // User Authentication State (PROJECT 1)
    var registeredUser by mutableStateOf<UserAccount?>(null) //baca semua data kt SignUp
    var registeredEmail by mutableStateOf("")
    var isLoggedIn by mutableStateOf(false)
    var currentUserName by mutableStateOf("User")
    var loginError by mutableStateOf<String?>(null)
    var signUpError by mutableStateOf<String?>(null)
    var isDarkMode by mutableStateOf(false)

    fun registerUser(name: String, email: String, phone: String, gender: String, pass: String, confirmPass: String): Boolean {
        if (name.isBlank() || email.isBlank() || phone.isBlank() || pass.isBlank()) {
            signUpError = "Please fill in all fields"
            return false
        }
        if (pass != confirmPass) {
            signUpError = "Passwords do not match"
            return false
        }
        registeredUser = UserAccount(name, email, phone, gender, pass)
        registeredEmail = email
        signUpError = null
        return true
    }

    fun login(email: String, pass: String): Boolean {
        val user = registeredUser
        if (user == null) {
            loginError = "No account found. Please sign up first."
            return false
        }
        if (user.email == email && user.pass == pass) {
            isLoggedIn = true
            currentUserName = user.name
            loginError = null
            return true
        } else {
            loginError = "Invalid email or password"
            return false
        }
    }

    fun logout() {
        isLoggedIn = false
        currentUserName = "User"
    }

    //add new entry
    val entries = mutableStateListOf<MoodEntry>()

    //dia pegang input dulu masa user isi borang kt AddEntryScreen
    var selectedMood by mutableStateOf("")
    var selectedEmotions by mutableStateOf(setOf<String>())
    var selectedSleep by mutableStateOf("")
    var selectedFood by mutableStateOf("")
    var journal by mutableStateOf("")

    var selectedEntry by mutableStateOf<MoodEntry?>(null)
    var editingEntryId by mutableStateOf<Long?>(null)

    fun startEditing(entry: MoodEntry) {
        editingEntryId = entry.id
        selectedMood = entry.mood
        selectedEmotions = entry.emotions
        selectedSleep = entry.sleep
        selectedFood = entry.food
        journal = entry.journal
    }

    fun resetForm() {
        editingEntryId = null
        selectedMood = ""
        selectedEmotions = emptySet()
        selectedSleep = ""
        selectedFood = ""
        journal = ""
    }

    fun saveEntry() { //ambil semua input sementara untuk add atau edit
        if (selectedMood.isBlank()) return

        val currentId = editingEntryId
        if (currentId != null) {
            val index = entries.indexOfFirst { it.id == currentId }
            if (index != -1) {
                entries[index] = MoodEntry(
                    id = currentId,
                    mood = selectedMood,
                    emotions = selectedEmotions,
                    sleep = selectedSleep,
                    food = selectedFood,
                    journal = journal,
                    date = entries[index].date
                )
            }
        } else {
            val newEntry = MoodEntry(
                mood = selectedMood,
                emotions = selectedEmotions,
                sleep = selectedSleep,
                food = selectedFood,
                journal = journal
            )
            entries.add(newEntry)
        }
        resetForm()
    }

    fun openEntry(entry: MoodEntry) {
        selectedEntry = entry
    }

    fun deleteEntry(entry: MoodEntry) {
        entries.remove(entry)
        if (selectedEntry?.id == entry.id) {
            selectedEntry = null
        }
    }
}
