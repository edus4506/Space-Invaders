package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class GameplayController {
    private GameplayScreen gameplayScreen;
    private PauseScreen pauseScreen;
    private ShipController shipController;
    private ScreenView currentScreen;

    public GameplayController(GameplayScreen gameplayScreen, PauseScreen pauseScreen, ShipController shipController, ScreenView currentScreen) {
        this.gameplayScreen = gameplayScreen;
        this.pauseScreen = pauseScreen;
        this.shipController = shipController;
        this.currentScreen = currentScreen;
    }

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        KeyType keyType = key.getKeyType();

        if (keyType == KeyType.Escape) {
            currentScreen = pauseScreen;
        } else {
            shipController.handleInput(key);
        }
    }
}
