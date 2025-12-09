package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.GameOverController;

public class GameOverState implements GameState {

    private GameOverController gameOverController;

    public GameOverState(GameOverController gameOverController) {
        this.gameOverController = gameOverController;
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        game.getGameplayScreen().draw(graphics, game.getScreen().getTerminalSize());
        game.getGameplayScreen().drawScore(graphics, game.getGameplayController().getSpace().getShip().getScore());
        game.getGameplayScreen().drawHeart(game.getGameplayController().getSpace().getShip().getHealth(), graphics);
        game.getGameOverScreen().draw(graphics, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        gameOverController.handleInput(key);

        if (gameOverController.isRestartRequested()) {
            game.createNewGame();
            game.changeState(Game.StateType.GAMEPLAY);
            return;
        }

        if (gameOverController.getCurrentScreen() == game.getMenuScreen()) {
            game.changeState(Game.StateType.MENU);
            return;
        }

        if (gameOverController.getCurrentScreen() == game.getGameplayScreen()) {
            game.changeState(Game.StateType.GAMEPLAY);
        }
    }

    @Override
    public void enter(Game game) {}

    @Override
    public void exit(Game game) {}
}
