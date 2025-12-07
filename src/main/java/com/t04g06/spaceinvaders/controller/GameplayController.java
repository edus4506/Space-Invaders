package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.view.GameOverScreen;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.googlecode.lanterna.input.KeyStroke;

public class GameplayController {

    private final GameplayScreen gameplayScreen;
    private final PauseScreen pauseScreen;
    private final GameOverScreen gameOverScreen;
    private final ShipController shipController;
    private final EnemyGroupController enemyController;
    private final ScreenSwitcher screenSwitcher;
    private final BulletController bulletController;
    private final Space space;

    private long lastShotTime = 0;
    private final long SHOT_COOLDOWN = 500;
    private long pauseStartTime = 0;
    private double frozenCooldownPercent = 1.0;

    private int counter = 0;
    private int currentY;
    private boolean direction = true;
    private boolean new_line = true;

    public GameplayController(
            GameplayScreen gameplayScreen,
            PauseScreen pauseScreen,
            GameOverScreen gameOverScreen,
            ShipController shipController,
            EnemyGroupController enemyController,
            ScreenSwitcher screenSwitcher,
            Space space
    ) {
        this.space = space;

        this.gameplayScreen = gameplayScreen;
        this.pauseScreen = pauseScreen;
        this.gameOverScreen = gameOverScreen;
        this.shipController = shipController;
        this.enemyController = enemyController;
        this.screenSwitcher = screenSwitcher;
        this.bulletController = new BulletController(gameplayScreen.getSpace());

        this.currentY = 10;
    }

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Escape) {
            screenSwitcher.switchTo(pauseScreen);
            return;
        }

        shipController.handleInput(key);

        if (key.getKeyType() == KeyType.Character && key.getCharacter() == ' ') {
            long now = System.currentTimeMillis();
            if (now - lastShotTime >= SHOT_COOLDOWN) {
                bulletController.shoot(shipController.getShip());
                lastShotTime = now;
            }
        }
    }

    public void updateEnemyMovement() {
        if (enemyController.getEnemies().isEmpty()) {
            if (counter < space.getEnemyLineCount()) {
                space.createEnemyLine(counter);
                counter++;
                new_line = false;
            } else {
                screenSwitcher.switchTo(gameOverScreen);
                return;
            }
        }

        if (counter < space.getEnemyLineCount() && new_line) {
            space.createEnemyLine(counter);
            counter++;
            new_line = false;
        }

        enemyController.update(enemyController.getEnemies(), direction);

        if(enemyController.getEnemies().getFirst().getPosition().y() != currentY){
            direction = !direction;
            if (!enemyController.getEnemies().isEmpty()) {
                currentY = enemyController.getEnemies().getFirst().getPosition().y();
                new_line = true;
            }
        }

        for (Enemy enemy : enemyController.getEnemies()) {
            if (enemy.getPosition().y() + 5 >= shipController.getShip().getPosition().y()) {
                screenSwitcher.switchTo(gameOverScreen);
                return;
            }
        }
    }

    public void updateBullet(TextGraphics graphics) {
        bulletController.update(graphics, gameplayScreen);
    }

    public void startPauseCooldownFreeze() {
        pauseStartTime = System.currentTimeMillis();
    }

    public void resumeCooldownAfterPause() {
        long pausedDuration = System.currentTimeMillis() - pauseStartTime;
        lastShotTime += pausedDuration;
    }

    public void freezeCooldownVisual() {
        frozenCooldownPercent = getCooldownPercent();
    }

    public double getCooldownPercent() {
        long now = System.currentTimeMillis();
        long elapsed = now - lastShotTime;
        double percent = (double) elapsed / SHOT_COOLDOWN;
        if (percent > 1) percent = 1;
        return percent;
    }

    public GameplayScreen getGameplayScreen() {
        return gameplayScreen;
    }

    public int getScore() {
        return bulletController.getScore();
    }

    public double getFrozenCooldownPercent() {
        return frozenCooldownPercent;
    }
}
