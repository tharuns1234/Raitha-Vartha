# Raitha-Varta

Raitha-Varta is a GenAI-powered agriculture advisory app for farmers. The app provides short daily farming tips in a swipeable flash-card format, making it easy for farmers to consume information quickly.

## Features

- **Splash Screen**: Engaging entrance with a smooth fade animation.
- **Home Screen**: Instagram Reels-style swipeable cards featuring daily farming tips, crop images, pest warnings, and recommended districts.
- **Crop Categories**: Filter tips based on specific crops like Paddy, Areca Nut, Coconut, and Tomato.
- **Success Stories**: Real-life stories of farmers who improved their yields using modern techniques.
- **Expert Ask (AI)**: A mock AI interface where farmers can upload leaf images or describe issues to get instant organic advisory.
- **Offline Support**: Uses Room Database to cache tips and stories for offline viewing.

## Tech Stack

- **Kotlin** & **Jetpack Compose** for UI.
- **MVVM Architecture** with Repository Pattern.
- **Room Database** for local data persistence.
- **Navigation Compose** for screen routing.
- **Coil** for asynchronous image loading.
- **Material 3** for modern design components.
- **Coroutines & StateFlow** for reactive data handling.

## Project Structure

```
com.raithavarta
├── data
│   ├── local      # Room Database, DAOs
│   ├── model      # Data Entities
│   └── repository # Repository layer
├── ui
│   ├── components # Reusable UI pieces
│   ├── navigation # NavHost and Screen routes
│   ├── screens    # Screen Composables
│   └── theme      # Material 3 Theme setup
├── viewmodel      # ViewModels and Factory
└── utils          # Dummy data and helper classes
```

## How to Run

1. Open the project in the latest Android Studio.
2. Ensure you have the Internet to download dependencies and load images.
3. Build and Run on an emulator or physical device.

## Future Scope

- Integration with real Gemini/OpenAI API for the Expert Ask feature.
- Multilingual support (Kannada, Hindi, etc.).
- Weather integration and marketplace.
