package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;

public class MenuState implements GameState {

    @Override
    public void enter(Game game) {}

    @Override
    public void update(Game game, TextGraphics graphics) {
        game.getMenuScreen().draw(graphics, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Enter) {
            game.createNewGame();
            game.changeState(Game.StateType.GAMEPLAY);
        }

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'q' || c == 'Q') System.exit(0);
        }
    }
}
