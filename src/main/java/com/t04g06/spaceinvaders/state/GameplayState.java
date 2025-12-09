package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.GameplayController;

public class GameplayState implements GameState {

    private final GameplayController gameplayController;

    public GameplayState(GameplayController gameplayController) {
        this.gameplayController = gameplayController;
    }

    @Override
    public void enter(Game game) {}

    @Override
    public void update(Game game, TextGraphics graphics) {
        gameplayController.getGameplayScreen().draw(
                graphics,
                game.getScreen().getTerminalSize()
        );

        gameplayController.updateEnemyMovement();
        gameplayController.updateBullet(graphics);

        gameplayController.getGameplayScreen().drawScore(graphics, gameplayController.getSpace().getShip().getScore());
        gameplayController.getGameplayScreen().drawHeart(game.getGameplayController().getSpace().getShip().getHealth(), graphics);
        gameplayController.getGameplayScreen().drawCooldown(graphics, gameplayController.getCooldownPercent());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        gameplayController.handleInput(key);
    }

    @Override
    public void exit(Game game) {}

}
