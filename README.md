# Quiz Console

A simple console-based Java quiz application that tests general knowledge across geography, science, literature, and mathematics.

## Features

- Five multiple-choice questions
- Accepts answers as option letters (`A-D`) or answer text
- Case-insensitive answer checking
- Clear score summary at the end

## Project Structure

- `QuizConsole.java` — application entry point
- `QuestionService.java` — quiz flow and scoring logic
- `Question.java` — question data model

## Requirements

- Java Development Kit (JDK) 8 or newer

## Run Locally

From the project directory:

```bash
javac QuizConsole.java QuestionService.java Question.java
java QuizConsole
```

## Example

```text
=== Quiz Console ===
Question ID: 1
What is the capital of France?
A. Berlin
B. Madrid
C. Paris
D. Rome
Your answer (A-D or the answer): C
```
