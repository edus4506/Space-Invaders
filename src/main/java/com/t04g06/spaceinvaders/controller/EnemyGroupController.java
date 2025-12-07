package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Space;

import java.util.List;

public class EnemyGroupController {

    private final List<Enemy> enemies;
    private final EnemyController enemyController = new EnemyController();
    private final Space space;

    private final long moveDelay = 100;

    public EnemyGroupController(List<Enemy> enemies, Space space) {
        this.enemies = enemies;
        this.space = space;
    }

    public void update(List<Enemy> enemies, boolean movingLeft) {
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

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
