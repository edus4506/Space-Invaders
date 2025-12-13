package com.t04g06.spaceinvaders.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.overlay.GameWinScreen;

public class GameWinState implements GameState {

    private final GameWinScreen gameWinScreen;

    public GameWinState(GameWinScreen gameWinScreen) {
        this.gameWinScreen = gameWinScreen;
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        gameWinScreen.draw(graphics, game.getWidth(), game.getHeight());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'm' || c == 'M') game.changeState(Game.StateType.MENU);
        }
    }
}
