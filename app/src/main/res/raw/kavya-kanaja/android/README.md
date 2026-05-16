# Kavya-Kanaja Android Project (Kotlin)

This folder contains the core logic for your Android application using **Jetpack Compose**.

### How to use these files in Android Studio:

1. **Create a New Project**:
   - Choose **"Empty Compose Activity"**.
   - Language: **Kotlin**.
   - Minimum SDK: **API 24** (Android 7.0) or higher.

2. **Copy the Source Code**:
   - Copy `MainActivity.kt` into `app/src/main/java/your/package/name/`.
   - Copy the `models` and `data` folders into your package.

3. **Dependencies (build.gradle)**:
   Ensure you have the standard Compose dependencies. For icons, add:
   ```gradle
   implementation "androidx.compose.material:material-icons-extended:1.5.0"
   ```

4. **Features Implemented**:
   - **Poem of the Day**: Selected automatically based on the calendar date.
   - **Interactive Meanings**: Click on colored words to see an `AlertDialog` pop-up.
   - **Geometric Balance UI**: Styled with the same color palette (FDFBF7 background, C2410C brand color) as the web version.
   - **Bhavartha**: Toggleable analysis section.

### Notes on Audio Recitation:
In the web version, we used the Gemini TTS API. In Android Studio, you can:
- Place audio files in `res/raw/` and use `android.media.MediaPlayer`.
- Or call the Gemini SDK directly using the `GoogleGenAI` library for Android.
