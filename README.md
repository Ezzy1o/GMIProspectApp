# GMI Prospect App 🎓🇲🇾🇩🇪

A modern, native Android application designed for **German-Malaysian Institute (GMI)** to showcase academic programmes, provide automated SPM entry qualification checks, and streamline admissions for prospective students and parents.

---

## 🌟 Key Features

### 1. 🏛 Central Dashboard Hub
* Modern German TVET-inspired Material Design theme.
* Quick-action shortcuts to explore courses, test eligibility, or connect with counselors.
* Instant deep link to the **GMI Direct Admission Portal**.

### 2. 📚 Academic Offerings (Module A)
Comprehensive details for all flagship GMI programs:
* **Diploma in Engineering Technology & IT** (German Dual Vocational TVET System)
* **German A-Level Preparatory Program (GAPP)** (Pre-university pathway to tuition-free German universities)
* **German Language Preparatory Program (GLPP)**
* Includes semester duration, curriculum highlights, SPM prerequisites, and career outcomes.

### 3. 🎯 SPM Eligibility Evaluator (Module B)
* Dynamic algorithmic evaluator for Malaysian SPM candidates.
* Evaluates grades for core subjects (*Bahasa Melayu, English, Mathematics, Additional Mathematics, Physics/Science, Sejarah*).
* Real-time recommendation of eligible programs.

### 4. 📞 Contact & About Us (Module C)
* Institutional background, vision, and target audience overview.
* Native system intents for **One-Tap Phone Calls**, **Direct Email Inquiries**, and **Google Maps Navigation** to the GMI Bangi campus.

---

## 🛠 Tech Stack & Architecture

* **Platform**: Android (Native Java)
* **Minimum SDK**: API 24 (Android 7.0 Nougat)
* **Target / Compile SDK**: API 37
* **Build System**: Gradle 9.6 with Kotlin DSL & Version Catalogs (`libs.versions.toml`)
* **UI Components**: Google Material Components 3, `RecyclerView`, `CardView`, `ConstraintLayout`

---

## 🚀 Getting Started

### Prerequisites
* Android Studio (Ladybug / Jellyfish or later) OR Antigravity IDE
* JDK 17+ (or bundled Android Studio JBR)
* Android SDK (API 24 to 37)

### Build & Run
1. Clone this repository:
   ```bash
   git clone https://github.com/<your-username>/GMIProspectApp.git
   cd GMIProspectApp
   ```
2. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
3. Install to a connected device or running emulator:
   ```bash
   ./gradlew installDebug
   ```

---

## 📄 License
Developed for German-Malaysian Institute (GMI) prospective students guidance.
