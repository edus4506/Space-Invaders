package com.t04g06.spaceinvaders.controller.strategy.shipshooting;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.levels.LevelOneSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TripleShotStrategyTest {

    @Test
    void shoot_whenCooldownPassed_addsThreeBullets_andUpdatesLastShotTime() {
        LevelOneSpace space = new LevelOneSpace(100, 100);
        Ship ship = space.getShip();
        ship.setShotCooldown(1000);

        space.setLastShotTime(0);
        int before = space.getBullets().size();

        new TripleShotStrategy().shoot(space);

        assertEquals(before + 3, space.getBullets().size());

        Bullet b1 = space.getBullets().get(space.getBullets().size() - 3);
        Bullet b2 = space.getBullets().get(space.getBullets().size() - 2);
        Bullet b3 = space.getBullets().get(space.getBullets().size() - 1);

        assertEquals(ship.getPosition().x(), b1.getPosition().x());
        assertEquals(ship.getPosition().y() - 2, b1.getPosition().y());

        assertEquals(ship.getPosition().x() + 2, b2.getPosition().x());
        assertEquals(ship.getPosition().y() - 6, b2.getPosition().y());

        assertEquals(ship.getPosition().x() + 4, b3.getPosition().x());
        assertEquals(ship.getPosition().y() - 2, b3.getPosition().y());

        assertTrue(space.getLastShotTime() > 0);
    }

    @Test
    void shoot_whenCooldownNotPassed_doesNotAddBullets() {
        LevelOneSpace space = new LevelOneSpace(100, 100);
        Ship ship = space.getShip();
        ship.setShotCooldown(1000000);

        space.setLastShotTime(System.currentTimeMillis());
        int before = space.getBullets().size();

        new TripleShotStrategy().shoot(space);

        assertEquals(before, space.getBullets().size());
    }
}
