package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.Iterator;

public class BulletController {

    private final Space space;

    public BulletController(Space space) {
        this.space = space;
    }

    public void shoot(Ship ship) {
        Position p = ship.getPosition();
        Bullet newBullet = new Bullet(p.getX() + 2, p.getY() - 2);
        space.getBullets().add(newBullet);
    }

    public void update(TextGraphics graphics) {
        Iterator<Bullet> it = space.getBullets().iterator();

        while (it.hasNext()) {
            Bullet b = it.next();
            b.moveUp();
            b.draw(graphics);

            if (b.getPosition().getY() < 0) {
                it.remove();
            }
        }
    }
}
