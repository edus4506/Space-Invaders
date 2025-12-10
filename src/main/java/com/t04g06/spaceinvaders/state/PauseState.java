package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.view.ScreenView;

public class PauseState implements GameState {

    private ScreenView currentScreen;
    private boolean restartRequested = false;

    private Space space;
    private double frozenCooldownPercent;

    @Override
    public void enter(Game game) {
        restartRequested = false;
        currentScreen = game.getPauseScreen();

        space = game.getGameplayScreen().getSpace();

        GameplayState gs = (GameplayState) game.states.get(Game.StateType.GAMEPLAY);
        frozenCooldownPercent = gs.getCooldownPercent();
    }

    @Override
    public void update(Game game, TextGraphics g) {
        game.getGameplayScreen().draw(g, game.getScreen().getTerminalSize());
        for (Bullet b : game.getGameplayScreen().getSpace().getBullets()) {
            game.getGameplayScreen().drawBullet(g, b);
        }
        game.getGameplayScreen().drawScore(g, space.getShip().getScore());
        game.getGameplayScreen().drawHeart(3,g);
        game.getGameplayScreen().drawCooldown(g, frozenCooldownPercent);

        for (Bullet b : space.getBullets()) {
            game.getGameplayScreen().drawBullet(g, b);
        }

        currentScreen.draw(g, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();

            if (c == ' ') currentScreen = game.getGameplayScreen();
            if (c == 'r' || c == 'R') restartRequested = true;
            if (c == 'm' || c == 'M') currentScreen = game.getMenuScreen();
            if (c == 'q' || c == 'Q') System.exit(0);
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
    public void exit(Game game) {}
}
