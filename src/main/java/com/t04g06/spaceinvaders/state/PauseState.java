package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Space;

public class PauseState implements GameState {

    private Space space;
    private double frozenCooldownPercent;

    @Override
    public void enter(Game game) {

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

        game.getPauseScreen().draw(g, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();

            if (c == ' ') {
                game.changeState(Game.StateType.GAMEPLAY);
            }
            
            else if (c == 'r' || c == 'R') {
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
