package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;

public class MenuState implements GameState {

    private boolean startGame = false;

    public MenuState() {}

    @Override
    public void enter(Game game) {
        startGame = false;
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        game.getMenuScreen().draw(graphics, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Enter) {
            startGame = true;
        }

        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'q' || c == 'Q') System.exit(0);
        }

        if (startGame) {
            game.createNewGame();
            game.changeState(Game.StateType.GAMEPLAY);
        }
    }

    @Override
    public void exit(Game game) {}
}
