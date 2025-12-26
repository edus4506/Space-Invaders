package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExtraHealthPowerUpTest {

    @Test
    void apply_increasesMaxHealth_andSetsHealthToNewMax() {
        Ship ship = new Ship(0, 0, 3);
        PowerUp p = new ExtraHealthPowerUp(2);

        p.apply(ship, null);

        assertEquals(5, ship.getMaxHealth());
        assertEquals(5, ship.getHealth());
    }
}
