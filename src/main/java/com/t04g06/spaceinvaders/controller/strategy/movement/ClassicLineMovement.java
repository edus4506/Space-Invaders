package com.t04g06.spaceinvaders.controller.strategy.movement;

import com.t04g06.spaceinvaders.controller.EnemyController;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;

import java.util.List;

public class ClassicLineMovement implements EnemyMovementStrategy {

    @Override
    public void move(EnemyLevelSpace space, EnemyController enemyController, boolean movingLeft) {
        List<Enemy> enemies = space.getEnemies();
        if (enemies.isEmpty()) return;

        long now = System.currentTimeMillis();
        Enemy ref = enemies.getFirst();
        long effectiveDelay = 100 + space.getEnemyMoveDelayModifier();
        if (now - ref.getLastMove() < effectiveDelay) return;
        ref.setLastMove(now);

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
                movingLeft = false;
            }
        } else {
            if (maxX < space.getMaxX() - 5) {
                for (Enemy e : enemies) enemyController.moveRight(e);
            } else {
                for (Enemy e : enemies) enemyController.moveDown(e);
                movingLeft = true;
            }
        }
    }
}
