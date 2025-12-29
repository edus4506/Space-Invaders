# LDTS_T04_G06 - SPACE INVADERS

## Game Description
Space Invaders is a modern, modular reimagining of the classic arcade game, built using the Lanterna library to provide a text-based GUI. The game delivers smooth and responsive gameplay, allowing the player to navigate the ship in four directions and shoot at approaching enemies.

Enemies move automatically with predictable patterns, creating strategic challenges, while the game features clearly separated screens for Menu, Gameplay, and Pause to ensure a clean and organized user experience.

This project was developed by David Gomes, Eduardo Santos, and Tiago Ribeiro for LDTS.

---

## Screenshots

### Main Menu   

![Main Menu](Images/Screenshots/MainMenu.png)

**Fig 1. Main Menu**

### Gameplay

![Gameplay](Images/Screenshots/Level1.png)

**Fig 2. Gameplay - Level 1**

![Gameplay](Images/Screenshots/Level2.png)

**Fig 3. Gameplay - Level 2**

![Gameplay](Images/Screenshots/Level3.png)

**Fig 4. Gameplay - Level 3**

![Gameplay](Images/Screenshots/BossLevel.png)

**Fig 5. Gameplay - Boss Level**

### Upgrades

![PauseScreen](Images/Screenshots/UpgradeScreen.png)

**Fig 6. Upgrade Menu**

### Pause Screen

![PauseScreen](Images/Screenshots/PauseScreen.png)

**Fig 7. Pause Menu**

### Instructions

![Instructions](Images/Screenshots/Instructions.png)

**Fig 8. Instructions Menu**

### Game Win

![GameWin](Images/Screenshots/GameWin.png)

**Fig 9. Game Win Screen**

### Game Over

![PauseScreen](Images/Screenshots/GameOver.png)

**Fig 10. Game Over Screen**

---

## Implemented Features

### Menus and Navigation
- **Main Menu:** Start the game with **Enter**.
- **Instructions Screen:** Accessible from the menu (press **Esc** to open the instructions menu/screen).
- **Pause Menu:** During gameplay, press **Esc** to pause, with options to resume and return to the menu.

### Gameplay Core
- **Player Movement:** The ship moves **left and right**, respecting screen boundaries.
- **Player Shooting:** The player can shoot bullets; shooting is **cooldown-based**.
- **Lives System:** The player has **lives** and loses them when hit. Reaching zero triggers **Game Over**.
- **Score System:** The score increases **only when enemies are defeated**.

### Levels and Progression
- **Multiple Levels:** The game includes **three levels** plus a **Boss level**.
- **Enemy Waves/Formations:** Enemies spawn in structured waves/lines and move automatically with consistent patterns.
- **Between-Level Upgrade Screen:** Between levels, the player chooses **one of two upgrades**, including:
  - **+1 Life**
  - **Faster shooting**
  - **Multi-shot** (Double/Triple shot)
  - **Slower enemies**

### Enemies
- **Normal Enemy:** Standard health and behavior.
- **Tank Enemy:** Higher durability (**double HP**).
- **Shooter Enemy:** Fires bullets towards the player.
- **Boss Enemy:** Higher HP and an active shooting pattern.

### End States
- **Game Win Screen:** Displayed when the boss is defeated / the game is completed.
- **Game Lose Screen:** Displayed when the player runs out of lives.

## Planned Features

All features planned during the intermediate delivery were implemented in the final version.

---

## Design

The project is structured around a modular **MVC-inspired** architecture, extended with patterns that support game flow, input decoupling, and interchangeable behaviors.

### Package structure
- `model/` — core game entities and data (`Ship`, `Enemy`, `Bullet`, `Position`, level spaces, power-ups, observers)
- `view/` — Lanterna rendering screens (menu/instructions, levels, in-between upgrades, pause, win/lose)
- `controller/` — gameplay logic and orchestration (ship/enemy/bullet controllers)
- `controller/command/` — input actions as commands (movement, shooting, pause, navigation, level transitions)
- `controller/strategy/` — interchangeable behaviors (enemy movement, enemy shooting, ship shooting)
- `factory/` — centralized creation of commands/screens/states (`CommandFactory`, `ScreenFactory`, `GameStateFactory`)

### State Pattern (game flow)
Game flow is modeled explicitly with **states** under `model/state/`, driven by `StateType` and created via `GameStateFactory`.

**Implemented states:**
- Shell: `MenuState`, `InstructionsState`
- Levels: `LevelOneState`, `LevelTwoState`, `LevelThreeState`, `LevelBossState`
- Between levels: `InBetweenOneTwoState`, `InBetweenTwoThreeState`, `InBetweenThreeBossState`
- Overlay: `PauseState`, `GameWinState`, `GameOverState`

State transitions are handled through commands (e.g., pause, go to menu, next level, game over, game win), keeping the game loop clean and making it easier to add new screens/levels.

### Factory Pattern (state/screen creation)
- `GameStateFactory` creates the correct `GameState` from a `StateType`, ensuring all state dependencies are built consistently.
- `ScreenFactory` centralizes the creation of Lanterna views/screens (including level screens like `createLevelOneScreen`, etc.).
- `CommandFactory` centralizes the creation of commands for gameplay and navigation.

`GameStateFactory` maintains a shared `PowerUpManager` instance (static) used across levels, ensuring unlocked power-ups persist across level transitions and restarts.

### Command Pattern (input handling)
Input is decoupled from gameplay logic via `controller/command` and `InputHandler`. Keys are bound to commands such as:
- Movement/shooting: `MoveLeftCommand`, `MoveRightCommand`, `ShootCommand`
- Gameflow/navigation: `PauseCommand`, `QuitCommand`, `RestartCommand`, `ContinueCommand`, `MenuCommand`, `InstructionsCommand`
- State transitions: `LevelOneCommand`, `LevelTwoCommand`, `LevelThreeCommand`, `LevelBossCommand`, `InBetween...Command`, `GameOverCommand`, `GameWinCommand`

This keeps the states/controllers focused on game rules rather than raw input handling.

### Strategy Pattern (behavior variation)
Different behaviors are represented through strategies under `controller/strategy/`:
- Enemy movement: `ClassicLineMovement` (`EnemyMovementStrategy`)
- Enemy shooting: `BasicShooting`, `BossShooting`, `NoShooting` (`EnemyShootingStrategy`)
- Ship shooting: `SingleShotStrategy`, `DoubleShotStrategy`, `TripleShotStrategy` (`ShipShootingStrategy`)

This supports multiple enemy types (normal/tank/shooter/boss) and upgrades (multi-shot, faster shooting, etc.) without duplicating logic.

### Observer Pattern (events and power-ups)
Gameplay events and power-up effects are handled through observers under `model/observer/`, e.g.:
- `ShipDeathObserver`
- `ShipPowerUpObserver`
- `EnemySlowDownObserver`

This reduces coupling between systems (ship, power-ups, enemy behavior) and keeps the effect logic modular.

---
## Known Code Smells / Trade-offs

- Some gameplay values (cooldowns/thresholds) are hardcoded for simplicity and could be centralized for easier tuning.
- UI rendering depends on Lanterna/terminal behavior, so view-related code is naturally more coupled than pure game logic.

---

## Testing
![Test Coverage](Images/Screenshots/TestCoverage.png)

**Fig 11. Test Coverage**

![PIT Report](Images/Screenshots/PitReport.png)

**Fig 12. PIT Test Coverage Report**

---

### Self-evaluation
* **David Gomes:** 33%
* **Eduardo Santos:** 33%
* **Tiago Ribeiro:** 33%
