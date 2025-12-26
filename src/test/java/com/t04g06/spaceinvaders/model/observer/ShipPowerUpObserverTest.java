package com.t04g06.spaceinvaders.model.observer;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipPowerUpObserverTest {

    static class RecordingPowerUp implements PowerUp {
        int calls = 0;
        Ship lastShip;
        EnemyLevelSpace lastSpace;

        @Override
        public void apply(Ship ship, EnemyLevelSpace space) {
            calls++;
            lastShip = ship;
            lastSpace = space;
        }
    }

    @Test
    void onNotify_whenUnlocked_appliesPowerUp() {
        Ship ship = new Ship(0, 0, 3);
        EnemyLevelSpace space = null;

        RecordingPowerUp p = new RecordingPowerUp();
        ShipPowerUpObserver obs = new ShipPowerUpObserver(ship, space);

        obs.onNotify(new PowerUpEvent(PowerUpEventType.POWERUP_UNLOCKED, p));

        assertEquals(1, p.calls);
        assertSame(ship, p.lastShip);
        assertNull(p.lastSpace);
    }
}
