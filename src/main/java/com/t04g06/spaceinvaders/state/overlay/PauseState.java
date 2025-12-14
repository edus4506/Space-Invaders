package com.t04g06.spaceinvaders.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.overlay.PauseScreen;
import com.t04g06.spaceinvaders.state.StateType;

public class PauseState implements GameState {

    private final Game game;
    private PauseScreen pauseScreen;

    public PauseState(Game game, PauseScreen pauseScreen){
        this.game = game;
        this.pauseScreen = pauseScreen;
    }

    @Override
    public void update(TextGraphics graphics) {

        pauseScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();

            if (c == ' ') {
                game.changeState(StateType.LEVELONE);
            }
            
            else if (c == 'r' || c == 'R') {
                game.createNewGame();
                game.changeState(StateType.LEVELONE);
            }
            
            else if (c == 'm' || c == 'M') {
                game.changeState(StateType.MENU);
            }
            
            else if (c == 'q' || c == 'Q') {
                System.exit(0);
            }
        }
    }
}
