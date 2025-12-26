package com.t04g06.spaceinvaders.model.powerups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PowerUpTypeTest {

    @Test
    void enum_containsExpectedValues() {
        assertNotNull(PowerUpType.SUPER_FIRE);
        assertNotNull(PowerUpType.RAPID_FIRE);
        assertNotNull(PowerUpType.EXTRA_HEALTH);
        assertNotNull(PowerUpType.DOUBLE_SHOT);
        assertNotNull(PowerUpType.TRIPLE_SHOT);
        assertNotNull(PowerUpType.ENEMY_SLOWDOWN);
    }
}
