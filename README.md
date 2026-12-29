# MyMood — Project 1

**SDG 3: Good Health and Well-being**

MyMood is an Android mood-tracking application designed to encourage emotional awareness and daily reflection. It provides an interactive, multi-screen experience for recording moods, emotions, daily habits and personal journal entries.

## Student Information

| Item | Details |
|---|---|
| Student | Nur Hadirah binti Khairi Affendi |
| Matric Number | A216559 |
| Instructor | Dr. Rimaniza |
| Course | TM2213 — Mobile Application Programming |
| Assignment | Project 1 |

## Problem Statement

Students and other individuals may experience everyday stress and find it difficult to recognize patterns in their emotions. MyMood provides a simple, accessible space to record feelings, reflect on daily experiences and visualize mood history. It supports SDG 3 by encouraging mental wellbeing and healthy self-awareness.

## Main Features

- **Registration and login:** Register a demonstration account, validate inputs and log in.
- **Mood tracking:** Select one of five mood levels and record emotions, sleep, food habits and journal notes.
- **Mood entry management:** Create, view, edit and delete mood entries.
- **Dashboard:** Personalized greeting, mood selection, mood entries and supportive reminders.
- **Mood statistics:** View total entries, most frequent mood, mood distribution and history.
- **Calendar:** Browse mood records by date.
- **Settings:** View account information, toggle dark mode and log out.

## Application Screens

| No. | Screen |
|---|---|
| 1 | Login |
| 2 | Sign Up |
| 3 | Home / Entries |
| 4 | Add Entry |
| 5 | Mood Statistics |
| 6 | Calendar |
| 7 | Entry Details |
| 8 | More / Settings |

## Technology Stack

- Kotlin
- Jetpack Compose
- Material Design 3
- Navigation Compose
- Android ViewModel and Compose state
- Android Studio and Gradle

## Project Structure

```text
app/src/main/java/com/example/a216559_rimaniza_project1/
├── MainActivity.kt
├── MoodViewModel.kt
├── MoodEntry.kt
├── UserAccount.kt
├── LoginScreen.kt
├── SignUpScreen.kt
├── HomeScreen.kt
├── AddEntryScreen.kt
├── StatsScreen.kt
├── CalendarScreen.kt
├── EntryDetailsScreen.kt
├── MoreScreen.kt
└── ui/theme/
```

The Compose screens share application state through `MoodViewModel`, while Navigation Compose manages transitions between screens.

## Setup and Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/ceunw0o/A216559_RIMANIZA_PROJECT1.git
   ```

2. Open the project folder in Android Studio.
3. Install the Android SDK required by the Gradle configuration (compile/target SDK 37 in the submitted source; minimum SDK 24).
4. Sync the project with Gradle and allow dependencies to download.
5. Select an Android emulator or physical Android device.
6. Click **Run** and create a demonstration account.

No external API or Firebase configuration is required for Project 1.

## How to Use

1. Sign up and log in.
2. Select a mood on the Home screen.
3. Fill in emotions, sleep, food and journal notes.
4. Save the entry.
5. Browse records through the Calendar or Statistics screen.
6. Open an entry to view, edit or delete it.

## Video Demonstration (VSR)

[Watch Project 1 VSR on YouTube](https://youtu.be/PQJLBty8pzE)

## Learning Outcomes

- Built interactive interfaces with Jetpack Compose and Material 3.
- Implemented multi-screen navigation.
- Managed shared state using ViewModel.
- Developed create, read, update and delete functionality for mood records.
- Applied consistent design and usability principles to an SDG-focused application.

## Limitations and Future Development

Project 1 stores its demonstration account and mood entries in ViewModel memory rather than a persistent database. Data may be lost when the application process is terminated. Some settings are prototype options rather than complete integrations. Project 2 extends this foundation with Room Database, Firebase Firestore, external REST APIs and hardware sensors.

MyMood is a student wellbeing project and is not intended to diagnose or treat mental health conditions.

## References

- [Android Developers — Jetpack Compose](https://developer.android.com/compose)
- [Android Developers — Navigation](https://developer.android.com/guide/navigation)
- [Android Developers — ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [United Nations — SDG 3](https://sdgs.un.org/goals/goal3)
