package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.googlecode.lanterna.input.KeyStroke;

public class GameplayController {

    private GameplayScreen gameplayScreen;
    private PauseScreen pauseScreen;
    private ShipController shipController;
    private ScreenView currentScreen;
    private EnemyGroupController enemyController;
    private ScreenSwitcher screenSwitcher;
    private BulletController bulletController;

    private long lastShotTime = 0;
    private final long SHOT_COOLDOWN = 500;

    public GameplayController(
            GameplayScreen gameplayScreen,
            PauseScreen pauseScreen,
            ShipController shipController,
            ScreenView currentScreen,
            EnemyGroupController enemyController,
            ScreenSwitcher screenSwitcher
    ) {
        this.gameplayScreen = gameplayScreen;
        this.pauseScreen = pauseScreen;
        this.shipController = shipController;
        this.currentScreen = currentScreen;
        this.enemyController = enemyController;
        this.screenSwitcher = screenSwitcher;
        this.bulletController = new BulletController();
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
    }

    public void updateBullet(TextGraphics graphics) {
        bulletController.update(graphics);
    }
}
