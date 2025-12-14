package com.t04g06.spaceinvaders.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.overlay.GameOverScreen;
import com.t04g06.spaceinvaders.state.StateType;

public class GameOverState implements GameState {

    private final Game game;
    private final GameOverScreen gameOverScreen;

    public GameOverState(Game game, GameOverScreen gameOverScreen) {
        this.game = game;
        this.gameOverScreen = gameOverScreen;
    }

    @Override
    public void update(TextGraphics graphics) {
        gameOverScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();

            if (c == 'r' || c == 'R') {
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
