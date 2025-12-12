package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.view.GameplayScreen;

public class GameplayState implements GameState {

    private final Space space;
    private final GameplayScreen gameplayScreen;

    private final ShipController shipController;
    private final EnemyLineController enemyController;
    private final BulletController bulletController;

    private long lastShotTime = 0;
    private double cooldownPercent = 1.0;

    private int wave = 0;
    private boolean direction = true;
    private int currentY = 10;
    private boolean newLine = true;

    public GameplayState(Space space, GameplayScreen gameplayScreen) {
        this.space = space;
        this.gameplayScreen = gameplayScreen;

        this.shipController = new ShipController();
        this.enemyController = new EnemyLineController();
        this.bulletController = new BulletController();
    }

    @Override
    public void enter(Game game) {}

    @Override
    public void update(Game game, TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - lastShotTime;
        cooldownPercent = Math.min(1.0, (double) elapsed / space.getShip().getShot_cooldown());

        updateEnemies(game);
        bulletController.update(space);
        gameplayScreen.draw(graphics, game.getScreen().getTerminalSize());
        for (Bullet b : space.getBullets()) {
            gameplayScreen.drawBullet(graphics, b);
        }
        gameplayScreen.drawScore(graphics, space.getShip().getScore());
        gameplayScreen.drawHeart(space.getShip().getHealth(), graphics);
        gameplayScreen.drawCooldown(graphics, cooldownPercent);
    }

    private void updateEnemies(Game game) {
        if (space.getEnemies().isEmpty()) {
            System.out.println(666);
            if (wave < space.getEnemyLineCount()) {
                if (wave!=0) direction = !direction;
                space.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                game.changeState(Game.StateType.GAMEOVER);
                return;
            }
        }

        else if (wave < space.getEnemyLineCount() && newLine) {
            space.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(space, direction);

        if (!space.getEnemies().isEmpty()) {
            int y = space.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                direction = !direction;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : space.getEnemies()) {
                if (e.getPosition().y() + 5 >= space.getShip().getPosition().y()) {
                    game.changeState(Game.StateType.GAMEOVER);
                    return;
                }
            }
        }
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Escape) {
            game.changeState(Game.StateType.PAUSE);
            return;
        }

        int x = space.getShip().getPosition().x();
        Ship ship = space.getShip();

        if (key.getKeyType() == KeyType.ArrowLeft && x > 0) {
            shipController.moveLeft(ship);
        }

        else if (key.getKeyType() == KeyType.ArrowRight && x < space.getWidth() - 7) {
            shipController.moveRight(ship);
        }

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if ((c == 'a' || c == 'A') && x > 0) {
                shipController.moveLeft(ship);
            }

            if ((c == 'd' || c == 'D') && x < space.getWidth() - 7) {
                shipController.moveRight(ship);
            }

            if (key.getCharacter() == ' ') {
                long now = System.currentTimeMillis();
                if (now - lastShotTime >= space.getShip().getShot_cooldown()) {
                    shipController.shoot(space);
                    lastShotTime = now;
                }
            }
        }
    }

    public double getCooldownPercent() {
        return cooldownPercent;
    }

    public Space getSpace() {
        return space;
    }
}
