package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.LevelOneSpace;

import java.util.List;

public class EnemyLineController {

    private final EnemyController enemyController = new EnemyController();

    public void update(LevelOneSpace space, boolean movingLeft) {

        List<Enemy> enemies = space.getEnemies();

        long now = System.currentTimeMillis();
        if (now - enemies.getFirst().getLastMove() < enemies.getFirst().getMoveDelay()) return;
        enemies.getFirst().setLastMove(now);

        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;

        for (Enemy e : enemies) {
            int x = e.getPosition().x();
            minX = Math.min(minX, x);
            maxX = Math.max(maxX, x);
        }

        if (movingLeft) {
            if (minX > space.getMinX() + 5) {
                for (Enemy e : enemies) enemyController.moveLeft(e);
            } else {
                for (Enemy e : enemies) enemyController.moveDown(e);
            }
        } else {
            if (maxX < space.getMaxX() - 5) {
                for (Enemy e : enemies) enemyController.moveRight(e);
            } else {
                for (Enemy e : enemies) enemyController.moveDown(e);
            }
        }
    }
}
