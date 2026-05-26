# MusicPlayer 🎵

A simple and lightweight Android music player that scans local storage for audio files and offers a clean playback experience.

## 🚀 Features
- **Local Audio Scan**: Automatically scans the device for MP3 and other audio formats.
- **Song Queue**: Interactive list display of all available tracks.
- **Playback Controls**: Standard control actions (Play, Pause, Skip Next, Skip Previous).

## 🛠 Tech Stack & Implementation
- **Language**: Kotlin
- **UI Design**: Android XML Layouts
- **List Controller**: RecyclerView using custom Adapter pattern (`MusicAdapter`)
- **Audio Playback**: Android `MediaPlayer` API
- **Data Model**: `MusicModel` representing track metadata