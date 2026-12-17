# Sirius: A Serious Knowledge Game for Android

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-API%2021%2B-3DDC84?logo=android&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?logo=sqlite&logoColor=white)

An Android quiz game for learning Greek and European history and the Greek language, in Greek and English. Players answer multiple-choice and true/false questions, collect points and compete on leaderboards. Players can also create their own question sessions.

The app was presented at **EDULEARN23** (15th International Conference on Education and New Learning Technologies, 2023):
*Sirius: a serious knowledge game for Android*, F. Gedeon, E. Papaioannou, Psarrou, C. Kaklamanis.

## Features

- **Bilingual:** the whole app runs in Greek or English, switchable from the menu
- **Accounts:** register and log in; players and scores are stored locally
- **Game categories:**
  - Greek History
  - European History
  - Greek Language: proverbs, spelling and semantics
- **Question types:** multiple choice and true/false
- **Results and leaderboards** per category
- **Create your own session:** write questions with up to five answers, mark the correct one, and play or delete the session later

## Tech stack

- Kotlin, Android SDK (min API 21, target API 33)
- SQLite (`SQLiteOpenHelper`) for players, scores and custom sessions
- AndroidX, Material Components, ConstraintLayout

## Project structure

```
app/src/main/java/com/example/Serius/
├── loginactivity_*.kt                  # login and registration (Greek / English)
├── create_*.kt                          # create and delete custom question sessions
├── menu_*.kt, selectgr.kt, selecten.kt  # menus and language choice
├── europeanHistory_*.kt, lang_gr_*.kt   # game screens per category
├── multiple_*.kt, playS_*.kt            # multiple-choice and custom sessions
├── Result*.kt, Leader*.kt               # results and leaderboards
├── MyDatabaseHelper.kt                  # SQLite schema and queries
└── Question.kt, WRQuestion.kt, Consts.kt
```

Files ending in `_gr` and `_en` are the Greek and English versions of the same screen.

## Running

1. Open the project in Android Studio.
2. Let Gradle sync.
3. Run it on an emulator or a device with Android 5.0 (API 21) or later.
