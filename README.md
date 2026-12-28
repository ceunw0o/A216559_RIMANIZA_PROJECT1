# A216559_RIMANIZA_PROJECT1 (Mood Tracker App)

An Android application built with **Kotlin** and **Jetpack Compose** for the **TK2323/TM2213 Mobile Programming** course. This app enables users to log, track, and analyze their daily moods through a clean, modern, and intuitive mobile interface.

## Overview

Project 1 builds upon the core concepts learned in Lab 1 through Lab 4, integrating UI design, user interaction, Material Design theming, and multi-screen navigation into a functional mood-tracking application. Users can register an account, log their daily emotional state, review past entries on a calendar, and visualize mood patterns over time.

## Features

- **User Authentication:** Sign up (`SignUpScreen`) and log in (`LoginScreen`) screens to manage individual user accounts (`UserAccount`).
- **Home Dashboard:** View, browse, and manage recent mood entries (`HomeScreen`).
- **Add & View Entries:** Create new mood logs (`AddEntryScreen`) and inspect full details of past entries (`EntryDetailsScreen`).
- **Calendar View:** Browse and track mood history organized by date (`CalendarScreen`).
- **Mood Statistics:** Visual summaries and breakdowns of recorded moods (`StatsScreen`).
- **More & Settings:** Additional app options and navigation (`MoreScreen`).
- **State Management:** Powered by `MoodViewModel` following the MVVM architecture to handle application data and UI state cleanly.

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material Design)
- **Architecture:** MVVM (Model-View-ViewModel)
- **Build System:** Gradle (9.6.0)
- **IDE:** Android Studio

## Project Structure

```text
app/src/main/java/com/example/a216559_rimaniza_project1/
├── ui/theme/               # Color, Theme, and Typography configurations
├── AddEntryScreen.kt       # Screen for creating new mood entries
├── CalendarScreen.kt       # Calendar view of logged moods
├── EntryDetailsScreen.kt   # Detailed view for a selected entry
├── HomeScreen.kt           # Main dashboard screen
├── LoginScreen.kt          # User login interface
├── MainActivity.kt         # Entry point and navigation setup
├── MoodEntry.kt            # Data model for mood entries
├── MoodViewModel.kt        # ViewModel managing app state and logic
├── MoreScreen.kt           # Additional options screen
├── SignUpScreen.kt         # User registration interface
├── StatsScreen.kt          # Mood statistics and analytics
└── UserAccount.kt          # Data model for user accounts
