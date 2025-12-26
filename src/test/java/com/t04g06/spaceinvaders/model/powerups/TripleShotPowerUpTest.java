package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.TripleShotStrategy;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TripleShotPowerUpTest {

    @Test
    void apply_setsTripleShotStrategy() {
        Ship ship = new Ship(0, 0, 3);
        PowerUp p = new TripleShotPowerUp();

        p.apply(ship, null);

        assertTrue(ship.getShootingStrategy() instanceof TripleShotStrategy);
    }
}
