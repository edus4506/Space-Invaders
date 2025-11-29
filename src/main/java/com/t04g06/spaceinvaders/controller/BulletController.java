package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.ArrayList;
import java.util.List;

public class BulletController {

    private List<Bullet> bulletList = new ArrayList<>();

    public void shoot(Ship ship) {
        Position p = ship.getPosition();
        bulletList.add(new Bullet(p.getX() + 2, p.getY() - 2));
    }

    public void update(TextGraphics graphics) {
        for (int i=0; i<bulletList.size(); i++) {
            Bullet b = bulletList.get(i);
            b.moveUp();
            b.draw(graphics);
            if (b.getPosition().getY() < 0)
                bulletList.remove(b);
        }
    }
}
