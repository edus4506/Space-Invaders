package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.view.ScreenView;

public class GameOverState implements GameState {

    @Override
    public void enter(Game game) {}

    @Override
    public void update(Game game, TextGraphics graphics) {
        game.getGameplayScreen().draw(graphics, game.getScreen().getTerminalSize());
        game.getGameplayScreen().drawScore(graphics, game.getGameplayScreen().getSpace().getShip().getScore());
        game.getGameplayScreen().drawHeart(game.getGameplayScreen().getSpace().getShip().getHealth(), graphics);
        game.getGameOverScreen().draw(graphics, game.getScreen().getTerminalSize());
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
