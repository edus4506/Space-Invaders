package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.observer.Observer;
import com.t04g06.spaceinvaders.model.observer.PowerUpEvent;
import com.t04g06.spaceinvaders.model.observer.PowerUpEventType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PowerUpManagerTest {

    static class RecordingObserver implements Observer<PowerUpEvent> {
        final List<PowerUpEvent> events = new ArrayList<>();
        @Override
        public void onNotify(PowerUpEvent event) {
            events.add(event);
        }
    }

    static class DummyPowerUp implements PowerUp {
        @Override
        public void apply(com.t04g06.spaceinvaders.model.Ship ship, com.t04g06.spaceinvaders.model.EnemyLevelSpace space) {
        }
    }

    @Test
    void commitPendingChoice_withNullPending_doesNothing() {
        PowerUpManager m = new PowerUpManager();
        RecordingObserver obs = new RecordingObserver();
        m.addObserver(obs);

        m.commitPendingChoice();

        assertEquals(0, obs.events.size());
    }

    @Test
    void commitPendingChoice_notifiesUnlock_andClearsPending() {
        PowerUpManager m = new PowerUpManager();
        RecordingObserver obs = new RecordingObserver();
        m.addObserver(obs);

        PowerUp p = new DummyPowerUp();
        m.setPendingChoice(p);
        m.commitPendingChoice();

        assertEquals(1, obs.events.size());
        assertEquals(PowerUpEventType.POWERUP_UNLOCKED, obs.events.get(0).getType());
        assertSame(p, obs.events.get(0).getPowerUp());

        m.commitPendingChoice();
        assertEquals(1, obs.events.size());
    }

    @Test
    void commitPendingChoice_doesNotDuplicateUnlocked() {
        PowerUpManager m = new PowerUpManager();
        RecordingObserver obs = new RecordingObserver();
        m.addObserver(obs);

        PowerUp p = new DummyPowerUp();
        m.setPendingChoice(p);
        m.commitPendingChoice();

        m.setPendingChoice(p);
        m.commitPendingChoice();

        assertEquals(1, obs.events.size());
    }

    @Test
    void replayUnlockedPowerUps_notifiesOncePerUnlocked() {
        PowerUpManager m = new PowerUpManager();
        RecordingObserver obs = new RecordingObserver();
        m.addObserver(obs);

        PowerUp p1 = new DummyPowerUp();
        PowerUp p2 = new DummyPowerUp();

        m.setPendingChoice(p1);
        m.commitPendingChoice();
        m.setPendingChoice(p2);
        m.commitPendingChoice();

        assertEquals(2, obs.events.size());

        m.replayUnlockedPowerUps();

        assertEquals(4, obs.events.size());
        assertSame(p1, obs.events.get(2).getPowerUp());
        assertSame(p2, obs.events.get(3).getPowerUp());
    }

    @Test
    void clear_removesUnlocked_andResetsPending() {
        PowerUpManager m = new PowerUpManager();
        RecordingObserver obs = new RecordingObserver();
        m.addObserver(obs);

        PowerUp p = new DummyPowerUp();
        m.setPendingChoice(p);
        m.commitPendingChoice();
        assertEquals(1, obs.events.size());

        m.clear();
        m.replayUnlockedPowerUps();

        assertEquals(1, obs.events.size());
    }

    @Test
    void removeObserver_stopsReceivingEvents() {
        PowerUpManager m = new PowerUpManager();
        RecordingObserver obs = new RecordingObserver();
        m.addObserver(obs);
        m.removeObserver(obs);

        PowerUp p = new DummyPowerUp();
        m.setPendingChoice(p);
        m.commitPendingChoice();

        assertEquals(0, obs.events.size());
    }
}
