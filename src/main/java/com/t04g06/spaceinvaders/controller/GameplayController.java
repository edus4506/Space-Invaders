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

    private int counter = 0;
    private int currentY;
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
        space.createEnemyLine(0);

        this.gameplayScreen = gameplayScreen;
        this.pauseScreen = pauseScreen;
        this.gameOverScreen = gameOverScreen;
        this.shipController = shipController;
        this.enemyController = enemyController;
        this.screenSwitcher = screenSwitcher;
        this.bulletController = new BulletController(gameplayScreen.getSpace());

        this.currentY = enemyController.getEnemies().getFirst().getPosition().getY();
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
        if(counter < space.getEnemyLineCount() && new_line){
            space.createEnemyLine(counter); new_line=false;
        }

        if(counter%2==0) enemyController.update(true);
        else enemyController.update(false);

        if (enemyController.getEnemies().getFirst().getPosition().getY() != currentY){
            currentY = enemyController.getEnemies().getFirst().getPosition().getY();
            counter++;
            new_line=true;
        }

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
