-# LDTS_T04_G06 - SPACE INVADERS

## Game Description

Space Invaders is a modern text-based reimagining of the classic arcade game, developed using the Lanterna library. The player controls a ship that can move in four directions and shoot bullets to destroy approaching enemies. The game features modular screens for Menu, Gameplay, and Pause to ensure clear separation of concerns.

This project was developed by David Gomes, Eduardo Santos, and Tiago Ribeiro for LDTS.

For a more detailed version of this description, see [this file](./docs/README.md).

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

- **Main Menu + Instructions**: Main Menu with an Instructions screen (press **Esc** to view). Press Enter to start the game, and return to the menu when exiting gameplay.
- **Player Controls & Combat**: Player moves **left/right**, shoots bullets, and is limited by a **lives** system.
- **Score System**: Score increases when enemies are defeated.
- **Multiple Levels + Boss**: **3 different levels** plus a **Boss level** with its own mechanics and higher difficulty.
- **Enemy Variety**: Three enemy types: **Normal**, **Tank** (double HP), and **Shooter** (fires at the player), plus a **Boss** with more health and ranged attacks.
- **Between-Level Upgrade Screen**: Between levels, the player chooses between **two upgrades**, such as **+1 life**, **faster shooting**, **multi-shot**, or **slower enemies**.
- **Pause Menu**: In-game pause menu with options to resume or return/exit.
- **Game End Screens**: Dedicated **Game Win** and **Game Lose** screens.
