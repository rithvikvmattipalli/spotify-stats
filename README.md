# 🎧 Spotify Stats

**Spotify Stats** is an Android application that provides users with year-round access to their Spotify listening statistics. Inspired by Spotify Wrapped, the app connects to the Spotify Web API to display detailed insights about a user’s music preferences, including top artists, tracks, genres, and listening behavior. Users can also generate customized playlists and engage with a built-in mini game for an interactive experience.

## 🎵 Features

- Connect to your Spotify account to fetch real-time listening data
- View top artists, tracks, genres, and listening personality over different time spans
- Generate themed playlists (party mix, holiday mix, general mix) based on listening history
- Register and log in from any device using Firebase authentication
- Auto-play top albums and tracks when the Spotify app is open
- Save your Wrapped data for future viewing (stored in the cloud)
- Includes a bonus mini game where a character dodges falling spikes

## 💻 Technologies Used

- Java & Kotlin – Android development
- Android Studio
- Spotify Web API
- Firebase Authentication & Firestore

## Setup Instructions

1. **Clone the repository**  
   ```bash
   git clone https://github.com/your-username/spotify-stats.git
2. **Open the project in Android Studio and allow Gradle to sync**
3. **Configure Firebase**
- Create a new Firebase project
- Enable Email/Password authentication
- Add Firestore database rules
- Download the google-services.json file and place it in the app/ directory
4. **Set up Spotify API credentials**
- Register your app at Spotify Developer Dashboard
- Get your `CLIENT_ID` and `REDIRECT_URI`
- Add them to the appropriate constants in the app
5. **Build and run the project on an emulator or physical Android device**

## License

This project is licensed under the [MIT License](LICENSE).

## Acknowledgments
- Built as part of Georgia Tech’s CS2340: Objects and Design course
- Uses the Spotify Web API for music data
- Firebase used for authentication and real-time cloud data storage

