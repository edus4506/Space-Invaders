package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;

public class BulletController {

    private final ScoreManager scoreManager;

    public BulletController(ScoreManager scoreManager) {
        this.scoreManager = scoreManager;
    }

    public void update(EnemyLevelSpace space) {
        for (int i = 0; i < space.getBullets().size(); i++) {
            Bullet bullet = space.getBullets().get(i);

            bullet.move();

            if (!bullet.isActive()
                    || bullet.getPosition().y() < space.getMinY()
                    || bullet.getPosition().y() > space.getMaxY()) {
                space.getBullets().remove(i--);
                continue;
            }

            if (bullet.isFromEnemy()) {
                handleShipCollision(bullet, space, i);
            } else {
                handleEnemyCollision(bullet, space, i);
            }
        }
    }

    private void handleEnemyCollision(Bullet bullet, EnemyLevelSpace space, int index) {
        for (Enemy enemy : space.getEnemies()) {
            if (hits(bullet.getPosition(), enemy.getPosition(),
                    enemy.getHitWidth(), enemy.getHitHeight())) {

                enemy.takeDamage(1);
                bullet.deactivate();
                space.getBullets().remove(index);

                if (enemy.isDead()) {
                    space.getEnemies().remove(enemy);
                    scoreManager.addScore(enemy.getType().getScore());
                    space.setCollision(enemy.getPosition());
                }
                return;
            }
        }
    }

    private void handleShipCollision(Bullet bullet, EnemyLevelSpace space, int index) {
        Ship ship = space.getShip();

        if (hits(bullet.getPosition(), ship.getPosition(), ship.getHitWidth(), ship.getHitHeight())) {
            ship.takeDamage(1);
            bullet.deactivate();
            space.getBullets().remove(index);
            space.setShipCollision(ship.getPosition());
        }
    }

    private boolean hits(Position b, Position t, int w, int h) {
        return b.x() >= t.x()
                && b.x() <= t.x() + w
                && b.y() >= t.y()
                && b.y() <= t.y() + h;
    }
}
