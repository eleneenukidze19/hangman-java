# Hangman Game (Java)

A console-based Hangman game with graphical visualization, written in Java using the ACM library.

---

## Game Overview

This is an interactive Hangman game where the player tries to guess a hidden word letter by letter.

- The word is randomly selected from a lexicon file
- The player has 8 incorrect guesses allowed
- Correct guesses reveal letters in the word
- Incorrect guesses draw parts of the hangman figure
- The game ends when the word is guessed or attempts run out

---

## Features

- Random word selection from `HangmanLexicon.txt`
- Input validation (only alphabet letters accepted)
- Detection of repeated guesses
- Real-time word update with dashes and letters
- Graphical hangman drawing (head, body, arms, legs, feet)
- Display of incorrect guessed letters
- Win/lose game states

---

## How the Game Works

### 1. Word Selection
A random word is selected from a lexicon file.

---

### 2. Gameplay Loop
Each turn:
- Player enters a letter
- The program checks:
  - Is it a valid letter?
  - Has it been guessed before?
  - Is it in the word?

---

### 3. Correct Guess
If correct:
- Letter is revealed in the word
- Canvas updates displayed word
- Game continues

---

### 4. Incorrect Guess
If incorrect:
- Remaining guesses decrease
- A new body part is drawn:
  - Head
  - Body
  - Arms
  - Legs
  - Feet
- Letter is added to incorrect list

---

### 5. End Conditions
-  Win: all letters are guessed
-  Lose: 8 incorrect guesses used

---


## Graphics System

Built using ACM graphics library:
- `GCanvas`
- `GLine`, `GOval`, `GLabel`
- Real-time drawing of hangman body parts

---

