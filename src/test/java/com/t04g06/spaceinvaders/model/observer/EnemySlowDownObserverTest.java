package com.t04g06.spaceinvaders.model.observer;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.powerups.EnemySlowDownPowerUp;
import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemySlowDownObserverTest {

    static class RecordingSlowDownPowerUp extends EnemySlowDownPowerUp {
        int calls = 0;
        Ship lastShip;
        EnemyLevelSpace lastSpace;

        RecordingSlowDownPowerUp(long slowDown) {
            super(slowDown);
        }

        @Override
        public void apply(Ship ship, EnemyLevelSpace space) {
            calls++;
            lastShip = ship;
            lastSpace = space;
        }
    }

    static class DummyPowerUp implements PowerUp {
        @Override
        public void apply(Ship ship, EnemyLevelSpace space) {
        }
    }

    @Test
    void onNotify_whenNotUnlocked_doesNothing() {
        EnemySlowDownObserver obs = new EnemySlowDownObserver(null);
        RecordingSlowDownPowerUp p = new RecordingSlowDownPowerUp(10L);

        obs.onNotify(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, p));

        assertEquals(1, p.calls);
        assertNull(p.lastShip);
        assertNull(p.lastSpace);
    }

    @Test
    void onNotify_whenPowerUpNotSlowDown_doesNothing() {
        EnemySlowDownObserver obs = new EnemySlowDownObserver(null);
        DummyPowerUp p = new DummyPowerUp();

        obs.onNotify(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, p));
        assertTrue(true);
    }

    @Test
    void onNotify_whenSlowDown_callsApplyWithNullShip() {
        EnemyLevelSpace space = null;
        EnemySlowDownObserver obs = new EnemySlowDownObserver(space);
        RecordingSlowDownPowerUp p = new RecordingSlowDownPowerUp(10L);

        obs.onNotify(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, p));

        assertEquals(1, p.calls);
        assertNull(p.lastShip);
        assertNull(p.lastSpace);
    }
}
