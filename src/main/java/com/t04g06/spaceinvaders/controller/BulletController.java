package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.LevelOneSpace;
import com.t04g06.spaceinvaders.model.Position;

public class BulletController {

    public void update(LevelOneSpace levelOneSpace) {
        for (int i = 0; i < levelOneSpace.getBullets().size(); i++) {

            Bullet currentBullet = levelOneSpace.getBullets().get(i);

            moveUp(currentBullet);

            if (currentBullet.getPosition().y() < 0) {
                levelOneSpace.getBullets().remove(i);
                i--;
                continue;
            }

            for (int j = 0; j < levelOneSpace.getEnemies().size(); j++) {
                Enemy e = levelOneSpace.getEnemies().get(j);

                if (currentBullet.getPosition().x() >= e.getPosition().x() &&
                        currentBullet.getPosition().x() <= e.getPosition().x() + 6 &&
                        currentBullet.getPosition().y() >= e.getPosition().y() &&
                        currentBullet.getPosition().y() <= e.getPosition().y() + 3) {

                    levelOneSpace.getEnemies().remove(j);
                    levelOneSpace.getBullets().remove(i);
                    levelOneSpace.getShip().setScore(1);

                    Position collision = new Position(e.getPosition().x(), e.getPosition().y());
                    levelOneSpace.setCollision(collision);

                    i--;
                    break;
                }
            }
        }
    }

    public void moveUp(Bullet bullet) {
        if (bullet.isActive()) {
            Position position = new Position(bullet.getPosition().x(), bullet.getPosition().y() - bullet.getBullet_speed());
            bullet.setPosition(position);

            if (position.y() < 0) bullet.setActive();
        }
    }
}
