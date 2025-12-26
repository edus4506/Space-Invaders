package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RapidFirePowerUpTest {

    @Test
    void apply_updatesShotCooldown_usingMultiplier() {
        Ship ship = new Ship(0, 0, 3);
        int oldCooldown = ship.getShotCooldown();

        PowerUp p = new RapidFirePowerUp(0.5);
        p.apply(ship, null);

        assertEquals((int) (oldCooldown * 0.5), ship.getShotCooldown());
    }
}
