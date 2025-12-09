package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.GameplayController;
import com.t04g06.spaceinvaders.view.ScreenView;

public class PauseState implements GameState {

    private boolean restartRequested = false;
    private ScreenView currentScreen;

    @Override
    public void enter(Game game) {
        restartRequested = false;
        currentScreen = game.getPauseScreen();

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
            game.getGameplayScreen().drawScore(graphics, gc.getSpace().getShip().getScore());
            game.getGameplayScreen().drawHeart(gc.getSpace().getShip().getHealth(), graphics);
            game.getGameplayScreen().drawCooldown(graphics, gc.getFrozenCooldownPercent());
        }

        currentScreen.draw(graphics, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();

            if (c == ' ') {
                currentScreen = game.getGameplayScreen();
            }
            if (c == 'r' || c == 'R') {
                restartRequested = true;
            }
            if (c == 'm' || c == 'M') {
                currentScreen = game.getMenuScreen();
            }
            if (c == 'q' || c == 'Q') {
                System.exit(0);
            }
        }

        if (restartRequested) {
            game.createNewGame();
            game.changeState(Game.StateType.GAMEPLAY);
            return;
        }

        if (currentScreen == game.getMenuScreen()) {
            game.changeState(Game.StateType.MENU);
            return;
        }

        if (currentScreen == game.getGameplayScreen()) {
            game.changeState(Game.StateType.GAMEPLAY);
        }
    }

    @Override
    public void exit(Game game) {
        GameplayController gc = game.getGameplayController();
        if (gc != null) gc.resumeCooldownAfterPause();
    }
}
