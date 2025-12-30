package com.t04g06.spaceinvaders.controller.strategy.shipshooting;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoubleShotStrategyTest {

    private LevelOneSpace space;
    private Ship ship;
    private DoubleShotStrategy strategy;

    @BeforeEach
    void setUp() {
        space = new LevelOneSpace(100, 100);
        ship = space.getShip();
        strategy = new DoubleShotStrategy();
    }

    @Test
    void shoot_whenCooldownPassed_addsTwoBullets_andUpdatesLastShotTime() throws InterruptedException {

        ship.setShotCooldown(50);
        ship.shoot();
        Thread.sleep(60);

        int before = space.getBullets().size();

        strategy.shoot(space);

        assertEquals(before + 2, space.getBullets().size());

        Bullet b1 = space.getBullets().get(space.getBullets().size() - 2);
        Bullet b2 = space.getBullets().get(space.getBullets().size() - 1);

        assertEquals(ship.getPosition().x(), b1.getPosition().x());
        assertEquals(ship.getPosition().y() - 2, b1.getPosition().y());

        assertEquals(ship.getPosition().x() + 4, b2.getPosition().x());
        assertEquals(ship.getPosition().y() - 2, b2.getPosition().y());

        assertTrue(ship.getCooldownPercent() < 1.0);
    }

    @Test
    void shoot_whenCooldownNotPassed_doesNotAddBullets() {
        ship.setShotCooldown(1000);
        ship.shoot();

        int before = space.getBullets().size();

        strategy.shoot(space);

        assertEquals(before, space.getBullets().size());
    }
}
