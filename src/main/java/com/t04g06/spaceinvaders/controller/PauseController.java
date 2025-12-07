package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.ScreenView;

public class PauseController {

    private ScreenView currentScreen;
    private ScreenView gameplayScreen;
    private final ScreenView menuScreen;

    private boolean restartRequested = false;

    public PauseController(ScreenView currentScreen, ScreenView gameplayScreen, ScreenView menuScreen) {
        this.currentScreen = currentScreen;
        this.gameplayScreen = gameplayScreen;
        this.menuScreen = menuScreen;
    }

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == ' ') {
                currentScreen = gameplayScreen;
            }
            if (c == 'r' || c == 'R') {
                restartRequested = true;
            }
            if (c == 'm' || c == 'M') {
                currentScreen = menuScreen;
            }
            if(c == 'q' || c == 'Q') {
                System.exit(0);
            }
        }
    }

    public boolean isRestartRequested() {
        return restartRequested;
    }

    public void resetRestartFlag() {
        restartRequested = false;
    }

    public void setGameplayScreen(ScreenView newGameplayScreen) {
        this.gameplayScreen = newGameplayScreen;
    }

    public void setCurrentScreen(ScreenView screen) {
        this.currentScreen = screen;
    }

    public ScreenView getCurrentScreen() {
        return currentScreen;
    }
}