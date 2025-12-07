package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.view.GameplayScreen;

public class BulletController {

    private final Space space;
    private int score = 0;

    public BulletController(Space space) {
        this.space = space;
    }

    public void update(TextGraphics graphics, GameplayScreen gamePlayScreen) {
        for (int i = 0; i < space.getBullets().size(); i++) {
            Bullet b = space.getBullets().get(i);
            moveUp(b);
            gamePlayScreen.drawBullet(graphics, b);

            if (b.getPosition().y() < 0) {
                space.getBullets().remove(i);
                i--;
                continue;
            }

            for (int j = 0; j < space.getEnemies().size(); j++) {
                com.t04g06.spaceinvaders.model.Enemy e = space.getEnemies().get(j);

                if (b.getPosition().x() >= e.getPosition().x() &&
                        b.getPosition().x() <= e.getPosition().x() + 6 &&
                        b.getPosition().y() >= e.getPosition().y() &&
                        b.getPosition().y() <= e.getPosition().y() + 3) {

                    space.getEnemies().remove(j);
                    space.getBullets().remove(i);
                    space.getShip().setScore(1);

                    Position collision = new Position(e.getPosition().x(), e.getPosition().y());
                    gamePlayScreen.drawColision(collision, graphics);

                    i--;
                    break;
                }
            }
        }
    }

    public void shoot(Ship ship) {
        Position p = ship.getPosition();
        Bullet newBullet = new Bullet(p.x() + 2, p.y() - 2);
        space.getBullets().add(newBullet);
    }

    public void moveUp(Bullet bullet) {
        if (bullet.isActive()) {
            Position position = new Position(bullet.getPosition().x(), bullet.getPosition().y() - bullet.getBullet_speed());
            bullet.setPosition(position);

            if (position.y() < 0) bullet.setActive();
        }
    }

    public int getScore() {
        return score;
    }
}
