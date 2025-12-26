package com.t04g06.spaceinvaders.controller.strategy.shipshooting;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.levels.LevelOneSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SingleShotStrategyTest {

    @Test
    void shoot_whenCooldownPassed_addsOneBullet_andUpdatesLastShotTime() {
        LevelOneSpace space = new LevelOneSpace(100, 100);
        Ship ship = space.getShip();
        ship.setShotCooldown(1000);

        space.setLastShotTime(0);
        int before = space.getBullets().size();

        new SingleShotStrategy().shoot(space);

        assertEquals(before + 1, space.getBullets().size());

        Bullet b = space.getBullets().get(space.getBullets().size() - 1);
        assertEquals(ship.getPosition().x() + 2, b.getPosition().x());
        assertEquals(ship.getPosition().y() - 2, b.getPosition().y());

        assertTrue(space.getLastShotTime() > 0);
    }

    @Test
    void shoot_whenCooldownNotPassed_doesNotAddBullet() {
        LevelOneSpace space = new LevelOneSpace(100, 100);
        Ship ship = space.getShip();
        ship.setShotCooldown(1000000);

        space.setLastShotTime(System.currentTimeMillis());
        int before = space.getBullets().size();

        new SingleShotStrategy().shoot(space);

        assertEquals(before, space.getBullets().size());
    }
}
