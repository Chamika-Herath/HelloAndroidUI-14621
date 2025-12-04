# 📱 SEN4302 - Lab Activity 01: Hello Android UI (14621)

## 👨‍💻 Student Information
| Detail | Value |
| :--- | :--- |
| **Project Name** | HelloAndroidUI-14621 |
| **Student Name** | [Your Name] |
| **Student ID** | [Your Student ID] |

## ✨ Project Summary

This project contains the solution for Lab Activity 01, demonstrating basic UI creation, event handling, and enhanced features like user input validation and multi-activity navigation using two distinct Git branches.

---

## 🌳 Branch 1: `main` (Basic UI Implementation)

The `main` branch contains the initial core requirement: a basic TextView and a working Button that displays a simple Toast message.

### UI State: Basic Elements
The initial screen contains the main title and the action button.

!(assets/main_screen_1.png.PNG)

### Interaction: Button Click
When the button is clicked, a simple Toast notification is triggered.

!(assets/main_screen_2.png)

---

## 🚀 Branch 2: `improved-ui` (Enhanced Features)

The `improved-ui` branch contains all three required enhancements: ImageView, user input validation, and navigation to a second activity.

### UI State: Input and Enhanced Layout
The main screen is updated to include an ImageView (Android logo) and an EditText field for user input.

!(assets/improved_screen_3.png)

### Interaction: Input Validation (Improvement 1)
If the user attempts to click the navigation button without entering a value, input validation prevents navigation and displays a Toast error message.

* **No Input Entered:**
    ![Image showing the validation Toast message when the input field is empty](assets/improved_screen_4.png)

* **Validation Message:**
    ![Image showing the validation Toast message when the input field is empty (close-up)](assets/improved_screen_5.png)

### Interaction: Personalized Greeting and Navigation (Improvement 2 & 3)
If input is entered, a personalized Toast message is shown, and the app navigates to the `ImprovedActivity` using an Intent, passing the user's name to the new screen.

![Image showing the personalized greeting on the second activity after successful navigation](assets/improved_screen_6.png)

---

## 🛠️ Build and Run Instructions

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/YOUR_GITHUB_USERNAME/HelloAndroidUI-14621.git](https://github.com/YOUR_GITHUB_USERNAME/HelloAndroidUI-14621.git)
    ```
2.  **Open in Android Studio** and allow Gradle to sync.
3.  **To view Phase 2:** Switch to the improved-ui branch:
    ```bash
    git checkout improved-ui
    ```
4.  **Resolve Kotlin Error:** (Necessary step due to environment mismatch)
    * Open `build.gradle` (Project level).
    * Find `id 'org.jetbrains.kotlin.android' version 'X.Y.Z' apply false` and manually change the version to **`1.7.20`** (or a similar stable version).
5.  Run the project on an emulator or physical device.
