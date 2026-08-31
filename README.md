# Yahtzee

A desktop implementation of the classic dice game **Yahtzee**, developed in Java as part of a university software engineering project.

The project focuses on object-oriented software design, separation of responsibilities, automated testing and the implementation of the complete game logic.

## Features

- Local two, three or four-player gameplay
- Complete Yahtzee scoring logic
- Dynamic calculation of possible scores after each roll
- Dice can be selected and kept between rolls
- Automatic player switching
- Upper and lower score sections
- Yahtzee bonus handling
- Win/loss and best-score tracking
- Graphical desktop interface using JavaFX and FXML

## Technologies

- **Java 21**
- **JavaFX 21**
- **FXML**
- **Gradle**
- **JUnit 5**
- **TestFX**
- **fulib / fulibScenarios**
- **Hamcrest**

## Architecture

The application follows an MVC-oriented structure and separates the domain model,
application logic and user-interface controllers.

```text
src/main/java/de/uniks/pmws2425/yahtzee/
├── controller/     # JavaFX controllers and UI interaction
├── model/          # Domain model
├── service/        # Game logic and supporting services
├── App.java
└── Main.java
