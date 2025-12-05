package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class MenuController {
    private boolean startGame = false;

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'q' || c == 'Q') {
                System.exit(0);
            }
        }

        if (key.getKeyType() == KeyType.Enter) {
            startGame = true;
        }
    }

    public boolean shouldStartGame() {
        return startGame;
    }

    public void reset() {
        startGame = false;
    }
}