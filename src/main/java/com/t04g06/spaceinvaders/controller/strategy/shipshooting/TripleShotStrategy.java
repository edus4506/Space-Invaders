package com.t04g06.spaceinvaders.controller.strategy.shipshooting;

import com.t04g06.spaceinvaders.model.*;

public class TripleShotStrategy implements ShipShootingStrategy {

    @Override
    public void shoot(LevelSpace space) {
        long now = System.currentTimeMillis();
        Ship ship = space.getShip();

        if (now - space.getLastShotTime() >= ship.getShotCooldown()) {
            Position p = ship.getPosition();

            space.getBullets().add(new Bullet(p.x(), p.y() - 2));
            space.getBullets().add(new Bullet(p.x() + 2, p.y() - 6));
            space.getBullets().add(new Bullet(p.x() + 4, p.y() - 2));

            space.setLastShotTime(now);
        }
    }
}
