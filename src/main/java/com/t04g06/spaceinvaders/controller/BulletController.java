package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;

public class BulletController {

    private Bullet currentBullet;

    public void shoot(Ship ship) {
        if (currentBullet == null || !currentBullet.isActive()) {
            Position shipPos = ship.getPosition();
            currentBullet = new Bullet(shipPos.getX() + 2, shipPos.getY() - 2);
        }
    }

    public void update(TextGraphics graphics) {
        if (currentBullet != null && currentBullet.isActive()) {
            currentBullet.moveUp();
            currentBullet.draw(graphics);
        }
    }
    public Bullet getCurrentBullet(){
        return currentBullet;
    }
}
