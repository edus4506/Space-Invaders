package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.GameplayController;
import com.t04g06.spaceinvaders.controller.PauseController;

public class PauseState implements GameState {

    private final PauseController pauseController;

    public PauseState(PauseController pauseController) {
        this.pauseController = pauseController;
    }

    @Override
    public void enter(Game game) {
        pauseController.resetRestartFlag();
        pauseController.setCurrentScreen(game.getPauseScreen());

        GameplayController gc = game.getGameplayController();
        if (gc != null) {
            gc.startPauseCooldownFreeze();
            gc.freezeCooldownVisual();
        }
    }

    @Override
    public void update(Game game, TextGraphics graphics) {

        game.getGameplayScreen().draw(graphics, game.getScreen().getTerminalSize());

        GameplayController gc = game.getGameplayController();

        if (gc != null) {
            game.getGameplayScreen().drawScore(graphics, game.getGameplayController().getSpace().getShip().getScore());
            game.getGameplayScreen().drawHeart(game.getGameplayController().getSpace().getShip().getHealth(), graphics);
            game.getGameplayScreen().drawCooldown(graphics, gc.getFrozenCooldownPercent());
        }

        pauseController.getCurrentScreen().draw(graphics, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        pauseController.handleInput(key);

        if (pauseController.isRestartRequested()) {
            game.createNewGame();
            game.changeState(Game.StateType.GAMEPLAY);
            pauseController.resetRestartFlag();
            return;
        }

        if (pauseController.getCurrentScreen() == game.getMenuScreen()) {
            game.changeState(Game.StateType.MENU);
            return;
        }

        if (pauseController.getCurrentScreen() == game.getGameplayScreen()) {
            game.changeState(Game.StateType.GAMEPLAY);
        }
    }

    @Override
    public void exit(Game game) {
        GameplayController gc = game.getGameplayController();
        if (gc != null) gc.resumeCooldownAfterPause();
    }
}
