# RevaWorkshop - Wordle Clone

A fully functional 5-letter word guessing game (Wordle clone) developed for Android. This project was built during an **Android Development Workshop** held at my college.

##  Features
- **User Authentication**: Simple Login and Registration screens to manage user access.
- **Wordle Game Logic**: 
  - 6 attempts to guess a hidden 5-letter word.
  - Color-coded feedback:
    - 🟩 **Green**: Letter is in the word and in the correct spot.
    - 🟨 **Yellow**: Letter is in the word but in the wrong spot.
    - ⬛ **Grey**: Letter is not in the word.
- **Interactive UI**: Responsive 6x5 grid and user-friendly controls.
- **Celebration**: Integrated `Konfetti` library to celebrate wins with a burst of color.

##  Tech Stack
- **Language**: Java
- **UI Layout**: XML
- **Architecture**: Android SDK (AppCompat, Activity, ConstraintLayout)
- **External Libraries**: [Konfetti](https://github.com/DanielS_1/Konfetti) for particle effects.

##  Installation
1. Clone the repository.
2. Open the project in **Android Studio**.
3. Sync the project with Gradle files.
4. Run the app on an emulator or a physical Android device.

##  Workshop Context
This project was developed as a hands-on exercise to learn the fundamentals of Android development, including:
- Activity Lifecycle & Navigation (Intents).
- UI Design using XML and ViewGroups.
- Handling User Input and Event Listeners.
- Implementing Game Logic and State Management.
- Integrating 3rd party libraries.

---
*Developed during the Android Development Workshop.*
