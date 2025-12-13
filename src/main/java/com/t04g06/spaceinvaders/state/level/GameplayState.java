package com.t04g06.spaceinvaders.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.level.LevelOneScreen;

public class GameplayState implements GameState {

    private final LevelOneSpace levelOneSpace;
    private final LevelOneScreen gameplayScreen;

    private final ShipController shipController;
    private final EnemyLineController enemyController;
    private final BulletController bulletController;

    private long lastShotTime = 0;
    private double cooldownPercent = 1.0;

    private int wave = 0;
    private boolean direction = true;
    private int currentY = 10;
    private boolean newLine = true;

    public GameplayState(LevelOneSpace levelOneSpace, LevelOneScreen gameplayScreen) {
        this.levelOneSpace = levelOneSpace;
        this.gameplayScreen = gameplayScreen;

        this.shipController = new ShipController();
        this.enemyController = new EnemyLineController();
        this.bulletController = new BulletController();
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        long now = System.currentTimeMillis();
        long elapsed = now - lastShotTime;
        cooldownPercent = Math.min(1.0, (double) elapsed / levelOneSpace.getShip().getShot_cooldown());

        updateEnemies(game);
        bulletController.update(levelOneSpace);
        gameplayScreen.draw(graphics, game.getWidth(), game.getHeight());
        for (Bullet b : levelOneSpace.getBullets()) {
            gameplayScreen.drawBullet(graphics, b);
        }
        gameplayScreen.drawScore(graphics, levelOneSpace.getShip().getScore());
        gameplayScreen.drawHeart(levelOneSpace.getShip().getHealth(), graphics);
        gameplayScreen.drawCooldown(graphics, cooldownPercent);
    }

    private void updateEnemies(Game game) {
        if (levelOneSpace.getEnemies().isEmpty()) {
            if (wave < levelOneSpace.getEnemyLineCount()) {
                if (wave!=0) direction = !direction;
                levelOneSpace.createEnemyLine(wave);
                wave++;
                newLine = false;
            } else {
                game.changeState(Game.StateType.GAMEWIN);
                return;
            }
        }

        else if (wave < levelOneSpace.getEnemyLineCount() && newLine) {
            levelOneSpace.createEnemyLine(wave);
            wave++;
            newLine = false;
        }

        enemyController.update(levelOneSpace, direction);

        if (!levelOneSpace.getEnemies().isEmpty()) {
            int y = levelOneSpace.getEnemies().getFirst().getPosition().y();
            if (y > currentY) {
                direction = !direction;
                currentY = y;
                newLine = true;
            }
            else if(y < currentY){
                currentY--;
            }

            for (Enemy e : levelOneSpace.getEnemies()) {
                if (e.getPosition().y() + 5 >= levelOneSpace.getShip().getPosition().y()) {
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

        int x = levelOneSpace.getShip().getPosition().x();
        Ship ship = levelOneSpace.getShip();

        if (key.getKeyType() == KeyType.ArrowLeft && x > 0) {
            shipController.moveLeft(ship);
        }

        else if (key.getKeyType() == KeyType.ArrowRight && x < levelOneSpace.getWidth() - 7) {
            shipController.moveRight(ship);
        }

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if ((c == 'a' || c == 'A') && x > 0) {
                shipController.moveLeft(ship);
            }

            if ((c == 'd' || c == 'D') && x < levelOneSpace.getWidth() - 7) {
                shipController.moveRight(ship);
            }

            if (key.getCharacter() == ' ') {
                long now = System.currentTimeMillis();
                if (now - lastShotTime >= levelOneSpace.getShip().getShot_cooldown()) {
                    shipController.shoot(levelOneSpace);
                    lastShotTime = now;
                }
            }
        }
    }

    public double getCooldownPercent() {
        return cooldownPercent;
    }
}
