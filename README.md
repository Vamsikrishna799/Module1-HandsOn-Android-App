<div align="center">

<img src="app/src/main/ic_launcher-playstore.png" width="110" alt="Module 1 Hands-On app icon" />

# Module 1 Hands-On — Custom UI Library

**A dark, gradient Android UI built with Kotlin + XML layouts in Android Studio.**
Four custom buttons, a live tap counter, and smart input fields with real validation — all on one clean, scrollable screen.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)
![XML](https://img.shields.io/badge/XML%20Layouts-FF6F00?style=for-the-badge&logo=xml&logoColor=white)

### ▶️ [Watch the demo video](docs/demo.mp4)

<a href="docs/demo.mp4"><img src="docs/demo-poster.png" width="720" alt="Watch the Module 1 Hands-On demo video" /></a>

</div>

---

## 📱 Screenshots

| Home Screen | Button Playground | Validation Success |
| :---: | :---: | :---: |
| <img src="docs/screenshots/01-home.png" width="240" alt="Home screen" /> | <img src="docs/screenshots/02-button-playground.png" width="240" alt="Button playground with tap counter" /> | <img src="docs/screenshots/03-validation-success.png" width="240" alt="Successful form validation" /> |

> Screenshots and the demo video are preview renders of the app's UI (from `activity_main.xml` + `MainActivity.kt`).

---

## ✨ Features

- **Custom UI library look** — dark gradient screen, hero card, stat cards, and rounded input fields, all defined as reusable XML drawables in `res/drawable/`
- **Button playground** — four gradient buttons (Violet Primary, Emerald Success, Pink Creative, Teal Fresh)
- **Live tap counter** — every button tap increments the counter and shows a Toast
- **Smart input validation**
  - Full name must be at least 3 characters
  - Email must match Android's `Patterns.EMAIL_ADDRESS`
  - Phone must be exactly 10 digits
  - Invalid fields show an inline error and receive focus automatically
- **Result card** — valid details are displayed as a welcome summary
- **Clear button** — resets all fields and the result in one tap
- **Custom launcher icon** — adaptive icon (violet → cyan layers) for all densities

## 🛠️ Tech Stack

| Item | Detail |
| --- | --- |
| Language | Kotlin |
| UI | XML layouts + custom drawable shapes (no Compose) |
| IDE | Android Studio |
| Min SDK | 24 (Android 7.0) |
| Target / Compile SDK | 37 |
| Package | `module1.handson1.modulehandson1` |
| Libraries | AndroidX AppCompat, Core KTX, Activity KTX, ConstraintLayout, Material |

## 🚀 How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/Vamsikrishna799/Module1-HandsOn-Android-App.git
   ```
2. Open the cloned folder in **Android Studio**.
3. Wait for **Gradle Sync** to finish.
4. Connect an Android phone (USB debugging on) or start an emulator.
5. Press the green **Run ▶** button.

## 🗂️ Project Structure

```text
Module1-HandsOn-Android-App/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/module1/handson1/modulehandson1/
│       │   └── MainActivity.kt        ← all app logic
│       └── res/
│           ├── layout/activity_main.xml   ← the full screen UI
│           ├── drawable/                  ← gradients, cards, buttons, inputs
│           ├── values/                    ← colors, strings, themes
│           └── mipmap-*/                  ← launcher icons (all densities)
├── docs/
│   ├── demo.mp4                       ← demo video
│   └── screenshots/                   ← UI screenshots
├── gradle/                            ← version catalog + wrapper
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew / gradlew.bat
```

## 🧠 How It Works (for demo / viva)

- `MainActivity.kt` connects the XML views with `findViewById`.
- A small helper, `playgroundButton(id, label)`, wires each of the four buttons to the same tap-counter + Toast logic — no repeated code.
- The **Validate** button checks name → email → phone in order; the first problem found is shown as a field error, otherwise the result card shows the welcome summary.
- The **Clear** button empties every field and resets the result text.

## 👨‍💻 Author

**Vamsi Krishna** — B.Tech, App Development coursework
GitHub: [@Vamsikrishna799](https://github.com/Vamsikrishna799)

---

<div align="center"><i>Built for learning — Module 1 Hands-On • Kotlin + XML</i></div>
