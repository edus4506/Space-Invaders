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

            handleCollision(bullet, space, i);
        }
    }

    private void handleCollision(Bullet bullet, EnemyLevelSpace space, int index) {
        if (bullet.isFromEnemy()) {
            Ship ship = space.getShip();

            if (ship.isHitBy(bullet.getPosition())) {
                ship.takeDamage(bullet.getDamage());
                bullet.deactivate();
                space.getBullets().remove(index);
                space.setShipCollision(ship.getPosition());
            }
        } else {
            for (Enemy enemy : space.getEnemies()) {
                if (enemy.isHitBy(bullet.getPosition())) {
                    enemy.takeDamage(bullet.getDamage());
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
    }
}
