# 🐾 PixelPaws – An Endless Runner Game

**PixelPaws** is a Java-based 2D endless runner game developed using Java Swing. Players control a character, avoid obstacles, collect power-ups, and aim to achieve higher scores.

The game features character selection, different visual themes, difficulty settings, background music, and a performance tracker. It is designed to provide an interactive offline gaming experience.

## 🎯 Project Objectives

- Develop an interactive endless runner game using Java.
- Apply object-oriented programming concepts in a functional application.
- Implement a graphical user interface using Java Swing and AWT.
- Integrate game mechanics, event handling, and file handling.
- Provide a system for recording and monitoring player performance.

## 🎮 Game Features

- **Endless Runner Gameplay** – Avoid obstacles and earn points.
- **Character Selection** – Choose from different playable characters.
- **Stage and Theme Selection** – Customize the game's visual environment.
- **Difficulty Settings** – Choose Default, Easy, Medium, or Hard.
- **Power-Ups** – Collect special abilities during gameplay.
- **Performance Tracker** – Review previous game records.
- **Best Score Saving** – Keep track of your highest score.
- **Pause and Resume** – Temporarily pause gameplay.
- **Background Music** – Enable, disable, and adjust music volume.
- **Offline Gameplay** – Play without requiring an internet connection.

## ⚡ Power-Ups

| Power-Up | Description |
|---|---|
| Jump Boost | Allows the character to jump higher |
| Wings | Allows temporary flight |
| God Mode | Provides temporary invincibility |
| Double Points | Doubles earned points temporarily |
| Dragon Breath | Destroys obstacles temporarily |

The game also includes a special portal bonus stage.

## 🛠️ Technologies Used

- **Java** – Main programming language.
- **Java Swing** – Graphical user interface.
- **Java AWT** – Graphics and event handling.
- **Java Timer** – Timed gameplay updates.
- **File Handling** – Saving and retrieving game records, best scores, and settings.

## 🧩 Object-Oriented Programming Principles

### 1. Encapsulation
Used in helper classes such as `Settings` and `PerformanceTracker`, where private fields keep certain data and references within their respective classes.

### 2. Inheritance
The `PixelPaws` class extends Java Swing's `JPanel`, allowing it to inherit panel functionality.

### 3. Polymorphism
Implemented through method overriding, such as `paintComponent()` and `actionPerformed()`, to provide customized behavior.

### 4. Abstraction
Java listener interfaces such as `ActionListener`, `KeyListener`, and `MouseListener` provide predefined event-handling contracts.

## 📂 Project Structure

```text
PixelPaws/
│
├── PixelPaws.java
├── Stages.java
├── Settings.java
├── PerformanceTracker.java
│
├── music/
│   └── GameBackgroundMsc.wav
│
├── screenshots/
│   ├── main-menu.png
│   ├── character-selection.png
│   ├── stages.png
│   ├── settings.png
│   ├── performance-tracker.png
│   └── gameplay.png
│
├── .gitignore
└── README.md
```

## ⌨️ Game Controls

| Key | Function |
|---|---|
| SPACE | Jump |
| UP / W | Move upward or jump |
| DOWN / S | Move downward or duck |
| P | Pause the game |
| T | Open theme selection |
| ESC | Return to menu |
| LEFT / RIGHT | Navigate character selection |
| ENTER | Confirm or start |

Mouse controls are also available for interacting with game buttons.

## 💻 System Requirements

- Java Development Kit (JDK)
- Java-supported IDE or code editor
- Desktop or laptop computer

## 🚀 How to Run

1. Clone or download the repository.
2. Open the project folder in your Java IDE or terminal.
3. Make sure all Java source files are in the same project directory.
4. Compile the source files:

```bash
javac PixelPaws.java
```

5. Run the application:

```bash
java PixelPaws.java
```

Make sure the `music` folder is in the correct location so the background music can load.

## 💾 Data Storage

PixelPaws uses local file handling to save and retrieve:

- Best score
- Performance history
- Selected difficulty settings

These records are stored locally on the user's computer.

## 👥 Developers

**TRES SPADE**

- Renz Ivan B. Ilagan
- Kirby L. Bustamante
- Rhian Ayesha D. Lacsamana

### Team Contributions

- **Renz Ivan B. Ilagan** – Main program, system integration, and user interface.
- **Kirby L. Bustamante** – Stage selection interface and related components.
- **Rhian Ayesha D. Lacsamana** – Settings, Performance Tracker, and testing.

## 📚 Academic Information

**Course:** OOP 101 – Object-Oriented Programming  
**Section:** CS-2101  
**Department:** Computer Science  
**Academic Year:** 2026–2027  
**Semester:** First Semester

---

*PixelPaws is an educational project developed as part of the OOP 101 course.*
