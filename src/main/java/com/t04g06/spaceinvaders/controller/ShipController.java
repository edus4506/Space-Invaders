package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.LevelSpace;

public class ShipController {

    public void moveLeft(Ship ship, int minX) {
        if (ship.getPosition().x() > minX)
            ship.setPosition(new Position(ship.getPosition().x() - 1, ship.getPosition().y()));
    }

    public void moveRight(Ship ship, int maxX) {
        if (ship.getPosition().x() < maxX)
            ship.setPosition(new Position(ship.getPosition().x() + 1, ship.getPosition().y()));
    }

    public void shoot(LevelSpace space) {
        long now = System.currentTimeMillis();
        Ship ship = space.getShip();

        if (now - space.getLastShotTime() >= ship.getShotCooldown()) {
            Position p = ship.getPosition();
            space.getBullets().add(new Bullet(p.x() + 2, p.y() - 2));
            space.setLastShotTime(now);
        }
    }

}
