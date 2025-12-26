package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.SingleShotStrategy;
import com.t04g06.spaceinvaders.model.observer.Observer;
import com.t04g06.spaceinvaders.model.observer.ShipEvent;
import com.t04g06.spaceinvaders.model.observer.ShipEventType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShipTest {

    static class RecordingObserver implements Observer<ShipEvent> {
        final List<ShipEvent> events = new ArrayList<>();
        @Override public void onNotify(ShipEvent event) { events.add(event); }
    }

    @Test
    void constructor_setsDefaults() {
        Ship ship = new Ship(5, 7, 3);

        assertEquals(5, ship.getPosition().x());
        assertEquals(7, ship.getPosition().y());
        assertEquals(3, ship.getHealth());
        assertEquals(3, ship.getMaxHealth());

        assertEquals(ship.getDefaultShotCooldown(), ship.getShotCooldown());
        assertTrue(ship.getShootingStrategy() instanceof SingleShotStrategy);
    }

    @Test
    void setPosition_changesPosition() {
        Ship ship = new Ship(0, 0, 1);
        ship.setPosition(new Position(10, 20));

        assertEquals(10, ship.getPosition().x());
        assertEquals(20, ship.getPosition().y());
    }

    @Test
    void takeDamage_reducesHealth_andClampsToZero() {
        Ship ship = new Ship(0, 0, 3);

        ship.takeDamage(1);
        assertEquals(2, ship.getHealth());
        assertFalse(ship.isDead());

        ship.takeDamage(999);
        assertEquals(0, ship.getHealth());
        assertTrue(ship.isDead());
    }

    @Test
    void takeDamage_notifiesHealthChanged_andNotifiesDeathAtZero() {
        Ship ship = new Ship(0, 0, 2);
        RecordingObserver obs = new RecordingObserver();
        ship.addObserver(obs);

        ship.takeDamage(1);

        assertEquals(1, ship.getHealth());
        assertEquals(1, obs.events.size());
        assertEquals(ShipEventType.HEALTH_CHANGED, obs.events.get(0).getType());
        assertEquals(1, obs.events.get(0).getValue());

        ship.takeDamage(1);

        assertEquals(0, ship.getHealth());
        assertTrue(ship.isDead());
        assertEquals(3, obs.events.size());

        assertEquals(ShipEventType.HEALTH_CHANGED, obs.events.get(1).getType());
        assertEquals(0, obs.events.get(1).getValue());

        assertEquals(ShipEventType.SHIP_DIED, obs.events.get(2).getType());
        assertEquals(0, obs.events.get(2).getValue());
    }

    @Test
    void setHealth_notifiesHealthChanged_andNotifiesDeathWhenZeroOrLess() {
        Ship ship = new Ship(0, 0, 2);
        RecordingObserver obs = new RecordingObserver();
        ship.addObserver(obs);

        ship.setHealth(1);
        assertEquals(1, ship.getHealth());
        assertEquals(1, obs.events.size());
        assertEquals(ShipEventType.HEALTH_CHANGED, obs.events.get(0).getType());
        assertEquals(1, obs.events.get(0).getValue());

        ship.setHealth(0);
        assertTrue(ship.isDead());
        assertEquals(3, obs.events.size()); // + HEALTH_CHANGED(0) + SHIP_DIED
        assertEquals(ShipEventType.HEALTH_CHANGED, obs.events.get(1).getType());
        assertEquals(0, obs.events.get(1).getValue());
        assertEquals(ShipEventType.SHIP_DIED, obs.events.get(2).getType());
    }

    @Test
    void setShotCooldown_updates_andNotifies() {
        Ship ship = new Ship(0, 0, 1);
        RecordingObserver obs = new RecordingObserver();
        ship.addObserver(obs);

        ship.setShotCooldown(123);

        assertEquals(123, ship.getShotCooldown());
        assertEquals(1, obs.events.size());
        assertEquals(ShipEventType.SHOT_COOLDOWN_CHANGED, obs.events.get(0).getType());
        assertEquals(123, obs.events.get(0).getValue());
    }

    @Test
    void reset_restoresInitialPosition_healthAndCooldown_andNotifies() {
        Ship ship = new Ship(5, 7, 3);
        ship.setPosition(new Position(99, 99));
        ship.takeDamage(2);
        ship.setShotCooldown(10);

        RecordingObserver obs = new RecordingObserver();
        ship.addObserver(obs);

        ship.reset();

        assertEquals(5, ship.getPosition().x());
        assertEquals(7, ship.getPosition().y());
        assertEquals(3, ship.getHealth());
        assertEquals(ship.getDefaultShotCooldown(), ship.getShotCooldown());

        assertEquals(2, obs.events.size());
        assertEquals(ShipEventType.HEALTH_CHANGED, obs.events.get(0).getType());
        assertEquals(ShipEventType.SHOT_COOLDOWN_CHANGED, obs.events.get(1).getType());
    }

    @Test
    void removeObserver_stopsReceivingEvents() {
        Ship ship = new Ship(0, 0, 2);
        RecordingObserver obs = new RecordingObserver();
        ship.addObserver(obs);
        ship.removeObserver(obs);

        ship.takeDamage(1);
        assertEquals(0, obs.events.size());
    }
}
