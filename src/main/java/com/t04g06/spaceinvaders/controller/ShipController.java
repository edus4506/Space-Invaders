package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.LevelOneSpace;

public class ShipController {

    public void moveLeft(Ship ship, int minX)  {
        if (ship.getPosition().x() > minX) {
            Position newPos = new Position(ship.getPosition().x() - 1, ship.getPosition().y());
            ship.setPosition(newPos);
        }
    }

    public void moveRight(Ship ship, int maxX) {
        if (ship.getPosition().x() < maxX) {
            Position newPos = new Position(ship.getPosition().x() + 1, ship.getPosition().y());
            ship.setPosition(newPos);
        }
    }

    public void shoot(LevelOneSpace space) {
        Position p = space.getShip().getPosition();
        Bullet newBullet = new Bullet(p.x() + 2, p.y() - 2);
        space.getBullets().add(newBullet);
    }
}