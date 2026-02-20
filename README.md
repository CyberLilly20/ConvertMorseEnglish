# Morse Code Translator

A simple Java application that translates between English text and International Morse Code. The program supports bidirectional translation: English text (A-Z) to Morse code and Morse code back to English text.

## Features

- ✅ Translate English text (A-Z) to International Morse Code
- ✅ Translate Morse Code back to English text
- ✅ Simple command-line interface
- ✅ Three error handling mechanisms for invalid input
- ✅ Test-driven development (TDD) with JUnit tests

## Project Structure

The project consists of three main classes:

### 1. `LogicMorseTranslator.java` (Logic Class)
Contains the core translation logic:
- Uses a single `HashMap` to store the mapping between letters (A-Z) and their Morse code equivalents
- `textToMorse(String text)`: Converts English text to Morse code
- `morseToText(String morseCode)`: Converts Morse code to English text
- Includes three error handling mechanisms for invalid input

### 2. `MorseApp.java` (Main Class)
The user interface class:
- Contains the `main` method
- Reads user input using `Scanner`
- Displays output using `System.out.println`
- Handles user menu selection and error messages

### 3. `MorseTranslatorTest.java` (Test Class)
JUnit test suite with at least 5 test cases:
- Tests for single letter translation
- Tests for word translation
- Tests for multi-word input (spaces ignored)
- Tests for all three error handling scenarios

## Morse Code Representation

- **Dot** (short signal): `.`
- **Dash** (long signal): `-`
- Letters are separated by spaces in Morse code
- Example: `F = ..-.`

### International Morse Code (A-Z)

| Letter | Morse | Letter | Morse |
|--------|-------|--------|-------|
| A | .- | N | -. |
| B | -... | O | --- |
| C | -.-. | P | .--. |
| D | -.. | Q | --.- |
| E | . | R | .-. |
| F | ..-. | S | ... |
| G | --. | T | - |
| H | .... | U | ..- |
| I | .. | V | ...- |
| J | .--- | W | .-- |
| K | -.- | X | -..- |
| L | .-.. | Y | -.-- |
| M | -- | Z | --.. |


**Developed as a Java programming assignment demonstrating:**
- Object-oriented programming (OOP)
- Test-driven development (TDD)
- Error handling (three different scenarios)
- HashMap usage
- String manipulation
- Input validation


**This project is created for educational purposes** 
