package com.t04g06.spaceinvaders.model.observer;

import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PowerUpEventTest {

    static class DummyPowerUp implements PowerUp {
        @Override
        public void apply(com.t04g06.spaceinvaders.model.Ship ship, com.t04g06.spaceinvaders.model.EnemyLevelSpace space) {
        }
    }

    @Test
    void constructor_andGetters_work() {
        PowerUp p = new DummyPowerUp();
        PowerUpEvent e = new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, p);

        assertEquals(PowerUpEventType.POWERUP_UNLOCKED, e.getType());
        assertSame(p, e.getPowerUp());
    }
}
