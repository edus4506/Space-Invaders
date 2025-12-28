# LDTS_T04_G06 - SPACE INVADERS

## Game Description
Space Invaders is a modern, modular reimagining of the classic arcade game, built using the Lanterna library to provide a text-based GUI. The game delivers smooth and responsive gameplay, allowing the player to navigate the ship in four directions and shoot at approaching enemies.

Enemies move automatically with predictable patterns, creating strategic challenges, while the game features clearly separated screens for Menu, Gameplay, and Pause to ensure a clean and organized user experience.

This project was developed by David Gomes, Eduardo Santos, and Tiago Ribeiro for LDTS.

---

## Screenshots

### Main Menu   

![Main Menu](docs/Images/Screenshots/MainMenu.png)

**Fig 1. Main Menu**

### Gameplay

![Gameplay](docs/Images/Screenshots/Level1.png)

**Fig 2. Gameplay - Level 1**

![Gameplay](docs/Images/Screenshots/Level2.png)

**Fig 3. Gameplay - Level 2**

![Gameplay](docs/Images/Screenshots/Level3.png)

**Fig 4. Gameplay - Level 3**

![Gameplay](docs/Images/Screenshots/BossLevel.png)

**Fig 5. Gameplay - Boss Level**

### Upgrades

![PauseScreen](docs/Images/Screenshots/UpgradeScreen.png)

**Fig 6. Upgrade Menu**

### Pause Screen

![PauseScreen](docs/Images/Screenshots/PauseScreen.png)

**Fig 7. Pause Menu**

### Instructions

![Instructions](docs/Images/Screenshots/Instructions.png)

**Fig 8. Instructions Menu**

### Game Win

![GameWin](docs/Images/Screenshots/GameWin.png)

**Fig 9. Game Win Screen**

### Game Over

![PauseScreen](docs/Images/Screenshots/GameOver.png)

**Fig 10. Game Over Screen**

---

## Implemented Features

* **Player Movement:** Fully implemented. The player can move the ship in four directions using the arrow keys while respecting the game boundaries.
* **Player Shooting:** Active mechanics, allowing the player to attack enemies and interact with the battlefield.
* **Enemy Movement:** Enemies move automatically from left to right and descend when reaching the edges of the screen.
* **Screen Management:** Isolated logic. Menu, Gameplay, and Pause screens have separate controllers, ensuring modularity and clean separation of concerns.
* **Screen Switching:** Manually managed in the `Game` class. The game transitions between screens using logic within `Game.run()`.
* **Pause Functionality:** Allows the game to be paused using the **ESC** key. Players can resume, restart, or return to the Menu.
* **Model Separation:** Classes such as `Ship`, `Enemy`, `Space`, and `Position` are isolated from the UI to maintain modularity and testability.

## Planned Features

* **Expanded Enemy Destruction:** Mechanics to handle interactions with player shots and multiple enemy types.
* **Grid Formations:** Multiple enemies will be arranged in grid formations to create challenging levels.
* **Scoring System:** Implementation of a score tracker to evaluate player performance throughout the game.
* **Endgame Screens:** Visual feedback for **Game Over** and **Victory** states.

---

## Design

Currently, the game uses a basic **MVC (Model-View-Controller)** architecture:
* **Model:** Includes classes like `Ship`, `Enemy`, `Space`, and `Position`.
* **View:** Consists of Lanterna screens.
* **Controller:** Includes `MenuController`, `GameplayController`, and `PauseController`.

To improve maintainability, readability, and extensibility, the following patterns are planned:
* **State Pattern:** To replace `instanceof` checks for screen switching.
* **Factory / Abstract Factory:** To standardize screen and controller creation.
* **Strategy Pattern:** For flexible enemy movement behaviors.
* **Command Pattern:** To decouple input handling from actions.
* **Observer Pattern:** To centralize input notifications to controllers.

---

## Known Code Smells

* **Complex Flow Control (Game.run):** The method relies heavily on multiple type checks (`instanceof`) to determine the active screen. This makes adding new screens difficult and error-prone.
* **Large Class / Single Responsibility Violation:** The `GameplayController` handles too many responsibilities (updating positions, controlling player, managing screen updates). This makes testing and debugging difficult.
* **Primitive Obsession / Scattered Constants:** Boundary values (min/max X and Y) are scattered throughout the code rather than being centralized, making layout adjustments hard.
* **Feature Envy / Tight Coupling:** Controllers frequently access internal fields of model classes directly (e.g., `ship.getPosition().getX()`). This reduces encapsulation and makes the code brittle.

---

## Testing
![Test Coverage](Images/Screenshots/TestCoverage.png)

**Fig 4. Test Coverage**

---

### Self-evaluation
* **David Gomes:** 33%
* **Eduardo Santos:** 33%
* **Tiago Ribeiro:** 33%
