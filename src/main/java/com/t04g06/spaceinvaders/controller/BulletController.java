package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.*;

public class BulletController {

    public void update(EnemyLevelSpace space) {
        for (int i = 0; i < space.getBullets().size(); i++) {

            Bullet currentBullet = space.getBullets().get(i);

            moveUp(currentBullet);

            if (currentBullet.getPosition().y() < 0) {
                space.getBullets().remove(i);
                i--;
                continue;
            }

            for (int j = 0; j < space.getEnemies().size(); j++) {
                Enemy e = space.getEnemies().get(j);

                if (currentBullet.getPosition().x() >= e.getPosition().x() &&
                        currentBullet.getPosition().x() <= e.getPosition().x() + 6 &&
                        currentBullet.getPosition().y() >= e.getPosition().y() &&
                        currentBullet.getPosition().y() <= e.getPosition().y() + 3) {

                    space.getEnemies().remove(j);
                    space.getBullets().remove(i);
                    space.getShip().setScore(1);

                    space.setCollision(new Position(e.getPosition().x(), e.getPosition().y()));

                    i--;
                    break;
                }
            }
        }
    }

    private void moveUp(Bullet bullet) {
        if (bullet.isActive()) {
            Position position = new Position(bullet.getPosition().x(), bullet.getPosition().y() - bullet.getBullet_speed());
            bullet.setPosition(position);
            if (position.y() < 0) bullet.setActive();
        }
    }
}
