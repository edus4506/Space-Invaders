package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.view.GameOverScreen;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.googlecode.lanterna.input.KeyStroke;

public class GameplayController {

    private GameplayScreen gameplayScreen;
    private PauseScreen pauseScreen;
    private GameOverScreen gameOverScreen;
    private ShipController shipController;
    private EnemyGroupController enemyController;
    private ScreenSwitcher screenSwitcher;
    private BulletController bulletController;

    private long lastShotTime = 0;
    private final long SHOT_COOLDOWN = 500;

    public GameplayController(
            GameplayScreen gameplayScreen,
            PauseScreen pauseScreen,
            GameOverScreen gameOverScreen,
            ShipController shipController,
            EnemyGroupController enemyController,
            ScreenSwitcher screenSwitcher
    ) {
        this.gameplayScreen = gameplayScreen;
        this.pauseScreen = pauseScreen;
        this.gameOverScreen = gameOverScreen;
        this.shipController = shipController;
        this.enemyController = enemyController;
        this.screenSwitcher = screenSwitcher;
        this.bulletController = new BulletController(gameplayScreen.getSpace());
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
        enemyController.update();

        int shipY = shipController.getShip().getPosition().getY();

        for (Enemy enemy : enemyController.getEnemies()) {
            if (enemy.getPosition().getY() + 5 >= shipY) {
                screenSwitcher.switchTo(gameOverScreen);
                return;
            }
        }
    }

    public void updateBullet(TextGraphics graphics) {
        bulletController.update(graphics, gameplayScreen);
    }

    public GameplayScreen getGameplayScreen() {
        return gameplayScreen;
    }

    public int getScore() {
        return bulletController.getScore();
    }
}
