# Attack on Titans – Obstacle Game

An Android game written in Kotlin, inspired by *Attack on Titan*.
Eren runs through a field with five lanes. Dodge the titans, collect blades, and get as far as you can before you lose your three lives.

Homework 2 in the course *10208 – User Interface Development*.

## Screenshots

| Menu | Game | Game over | High scores |
|:---:|:---:|:---:|:---:|
| <img src="screenshots/menu.png" width="200"> | <img src="screenshots/game.png" width="200"> | <img src="screenshots/game_over.png" width="200"> | <img src="screenshots/scores.png" width="200"> |

## How to play

- **Titans** – every hit costs one heart, with a crash sound, a vibration and a message. Three hits and the game is over.
- **Blades** – these are the coins of the game. Each one is worth 10 points.
- **Distance** – every step forward adds 1 meter.
- **Score** = distance + blades × 10

### Game modes

| Mode | How to move | Speed |
|---|---|---|
| Buttons - slow | Left / right buttons | A step every second |
| Buttons - fast | Left / right buttons | A step every half second |
| Tilt the phone | Tilt left / right | Tilt forward to go faster, back to slow down |

## What was done in this homework

- A menu with two button modes, one sensor mode, and a link to the high scores
- A wider road (five lanes) and a longer one (eight rows)
- Tilt control with the accelerometer
- **Bonus:** tilting forward and back changes the speed
- Coins on the road (the blades) and a distance counter
- A crash sound
- A high scores screen made of two separate fragments:
  - a table of the top 10 scores
  - a map – tapping a score moves the map to the place where it was set
- An app icon and a new design for all the screens

## How it is built

| Package | What is inside |
|---|---|
| `logic` | `GameManager` – the rules of the game, `ScoreManager` – keeps the top 10 |
| `model` | `Score`, `GameMode`, `CellType` |
| `ui` | `ScoreListFragment`, `ScoreAdapter`, `MapFragment` |
| `interfaces` | `TiltCallback`, `ScoreClickedCallback` |
| `utilities` | `TiltDetector`, `LocationProvider`, `SignalManager`, `SharedPreferencesManager`, `Constants` |

- The road is a grid of images inside layouts. The code only shows, hides and swaps them – there is no Canvas.
- The two fragments do not know each other. The table reports a tap through `ScoreClickedCallback`, and `ScoresActivity` tells the map where to move.
- The scores are saved on the phone as JSON (Gson) in `SharedPreferences`.
- The location permission is optional. Without it the game works as usual, and the score is saved without a location.

## Running the project

Android 15 (API 35) or newer is required.

The Google Maps key is private, so it is not in this repository. Without a key the app still runs, but the map stays empty. To see the map:

1. Create a key with **Maps SDK for Android** enabled.
2. Create a file named `secrets.properties` in the main folder of the project, with this line:
   ```properties
   MAPS_API_KEY=your_key_here
   ```
3. Sync Gradle and run.

## Credits

Eren and the titan are characters from *Attack on Titan* by Hajime Isayama. This is a student project, made for learning only.
