package com.t04g06.spaceinvaders.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.overlay.GameWinScreen;
import com.t04g06.spaceinvaders.state.StateType;

public class GameWinState implements GameState {

    private  final Game game;
    private final GameWinScreen gameWinScreen;

    public GameWinState(Game game, GameWinScreen gameWinScreen) {
        this.game = game;
        this.gameWinScreen = gameWinScreen;
    }

    @Override
    public void update(TextGraphics graphics) {
        gameWinScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'm' || c == 'M') game.changeState(StateType.MENU);
        }
    }
}
