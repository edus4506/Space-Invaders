package com.t04g06.spaceinvaders.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.overlay.GameOverScreen;

public class GameOverState implements GameState {

    private final GameOverScreen gameOverScreen;

    public GameOverState(GameOverScreen gameOverScreen) {
        this.gameOverScreen = gameOverScreen;
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        game.getGameplayScreen().draw(graphics, game.getWidth(), game.getHeight());
        game.getGameplayScreen().drawScore(graphics, game.getGameplayScreen().getSpace().getShip().getScore());
        game.getGameplayScreen().drawHeart(game.getGameplayScreen().getSpace().getShip().getHealth(), graphics);

        gameOverScreen.draw(graphics, game.getWidth(), game.getHeight());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();

            if (c == 'r' || c == 'R') {
                game.createNewGame();
                game.changeState(Game.StateType.GAMEPLAY);
            }

            else if (c == 'm' || c == 'M') {
                game.changeState(Game.StateType.MENU);
            }

            else if (c == 'q' || c == 'Q') {
                System.exit(0);
            }
        }
    }
}
