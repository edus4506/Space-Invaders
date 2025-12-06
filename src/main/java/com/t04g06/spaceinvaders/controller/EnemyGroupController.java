package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Space;

import java.util.List;

public class EnemyGroupController {

    private List<Enemy> enemies;
    private final Space space;

    private long lastMove = 0;
    private long moveDelay = 1;

    public EnemyGroupController(List<Enemy> enemies, Space space) {
        this.enemies = enemies;
        this.space = space;
    }

    public void update(boolean movingLeft) {

        long now = System.currentTimeMillis();
        if (now - lastMove < moveDelay) return;
        lastMove = now;

        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;

        for (Enemy e : enemies) {
            int x = e.getPosition().getX();
            minX = Math.min(minX, x);
            maxX = Math.max(maxX, x);
        }

        if (movingLeft) {
            if (minX > space.getMinX() + 5) {
                for (Enemy e : enemies) e.moveLeft();
            } else {
                for (Enemy e : enemies) e.moveDown();
            }
        }
        else {
            if (maxX < space.getMaxX() - 5) {
                for (Enemy e : enemies) e.moveRight();
            } else {
                for (Enemy e : enemies) e.moveDown();
            }
        }
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
