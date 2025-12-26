package com.t04g06.spaceinvaders.model.powerups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemySlowDownPowerUpTest {

    @Test
    void getSlowDown_returnsConstructorValue() {
        EnemySlowDownPowerUp p = new EnemySlowDownPowerUp(123L);
        assertEquals(123L, p.getSlowDown());
    }

    @Test
    void apply_doesNotThrow() {
        EnemySlowDownPowerUp p = new EnemySlowDownPowerUp(123L);
        assertDoesNotThrow(() -> p.apply(null, null));
    }
}
