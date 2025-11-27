package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.ScreenView;

public class MenuController {
    private ScreenView menuScreen;
    private ScreenView gameplayScreen;
    private ScreenView currentScreen;

    public MenuController(ScreenView menuScreen, ScreenView gameplayScreen) {
        this.menuScreen = menuScreen;
        this.gameplayScreen = gameplayScreen;
        this.currentScreen = menuScreen;
    }

    public void handleInput(KeyStroke key) {
        if (key == null) return;
        if (key.getKeyType() == KeyType.Character && (key.getCharacter() == 'p' || key.getCharacter() == 'P')) currentScreen = gameplayScreen;
        else if (key.getKeyType() == KeyType.Character && (key.getCharacter() == 'q' || key.getCharacter() == 'Q')) System.exit(0);

    }

    public ScreenView getCurrentScreen() {
        return currentScreen;
    }

    public void reset() {
        currentScreen = menuScreen;
    }
}
