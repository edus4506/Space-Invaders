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
    private Position colision = new Position(0, 0);

    public BulletController(Space space) {
        this.space = space;
    }

    public int getScore() {
        return score;
    }

    public Position getColision() {
        return colision;
    }

    public void shoot(Ship ship) {
        Position p = ship.getPosition();
        Bullet newBullet = new Bullet(p.getX() + 2, p.getY() - 2);
        space.getBullets().add(newBullet);
    }

    public void update(TextGraphics graphics, GameplayScreen gamePlayScreen) {
        for (int i = 0; i < space.getBullets().size(); i++) {
            Bullet b = space.getBullets().get(i);
            b.moveUp();
            b.draw(graphics);

            if (b.getPosition().getY() < 0) {
                space.getBullets().remove(i);
                i--;
                continue;
            }

            for (int j = 0; j < space.getEnemies().size(); j++) {
                com.t04g06.spaceinvaders.model.Enemy e = space.getEnemies().get(j);

                if (b.getPosition().getX() >= e.getPosition().getX() &&
                        b.getPosition().getX() <= e.getPosition().getX() + 6 &&
                        b.getPosition().getY() >= e.getPosition().getY() &&
                        b.getPosition().getY() <= e.getPosition().getY() + 3) {

                    space.getEnemies().remove(j);
                    space.getBullets().remove(i);
                    score++;

                    colision = new Position(e.getPosition().getX(), e.getPosition().getY());
                    gamePlayScreen.drawColision(colision, graphics);

                    i--;
                    break;
                }
            }
        }
    }
}
