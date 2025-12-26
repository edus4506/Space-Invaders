package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.DoubleShotStrategy;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoubleShotPowerUpTest {

    @Test
    void apply_setsDoubleShotStrategy() {
        Ship ship = new Ship(0, 0, 3);
        PowerUp p = new DoubleShotPowerUp();

        p.apply(ship, null);

        assertTrue(ship.getShootingStrategy() instanceof DoubleShotStrategy);
    }
}
