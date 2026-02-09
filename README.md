WelfareHub – Welfare Assist Prototype

Overview

WelfareHub is an Android application prototype developed to improve awareness and understanding of welfare schemes and assistance programs. The project focuses on addressing the problem of lack of clarity, accessibility, and trust in welfare information by providing a simple interface that supports text and voice interaction. This prototype demonstrates the core idea and workflow of a welfare assistance system and is intended for hackathon evaluation and concept validation.

Key Features

Welfare Eligibility Check Users can enter age, income, and a scheme-related query to check eligibility for a welfare scheme. Voice Input Support Users can speak their queries using Android’s built-in speech recognition. Voice Output (Text-to-Speech) Results are read aloud to improve accessibility and ease of use. Scam Message Detection Users can paste suspicious messages to identify potential scam content. Simple and Clean UI Built using Jetpack Compose and Material3 with a minimal layout suitable for a prototype.

Technology Stack

Platform: Android Programming Language: Kotlin UI Framework: Jetpack Compose (Material3) Voice Input: Android Speech Recognizer Voice Output: Android TextToSpeech Application Logic: Local Kotlin logic files (no backend)

How the Prototype Works

The user enters age, annual income, and a welfare-related query (text or voice). The app identifies the welfare scheme from the query. Eligibility is checked using predefined rules. The result is displayed on the screen and spoken aloud. Users can also check suspicious messages for scam indicators.

Example Usage

Welfare Eligibility Check Age: 22 Income: 200000 Query: Post matric scholarship Output: Eligible for Post Matric Scholarship. Financial support for higher education.

Scam Detection

Message: You won ₹50,000. Click this link. Output: This message appears to be a potential scam.

Running the App (Optional) This project is intended mainly for code review and demonstration.

To run locally: Open the project in Android Studio Build and run on an Android emulator or physical device Voice input and output use the device’s default speech services No backend setup, API keys, or external configuration is required.

Data Disclaimer

The current prototype uses sample scheme data for demonstration purposes only. The intended future direction is to integrate official and verified government sources. No crowd-sourced or user-generated welfare data is used.

License This project is an open-source prototype developed for educational and hackathon use.
