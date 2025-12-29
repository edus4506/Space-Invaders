package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.SingleShotStrategy;
import com.t04g06.spaceinvaders.model.observer.ShipEvent;
import com.t04g06.spaceinvaders.model.observer.ShipEventType;
import com.t04g06.spaceinvaders.model.observer.Observer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShipTest {

    private Ship ship;

    @BeforeEach
    void setUp() {
        ship = new Ship(10, 20, 100);
    }

    @Test
    void testInitialValues() {
        assertEquals(10, ship.getPosition().x());
        assertEquals(20, ship.getPosition().y());
        assertEquals(100, ship.getHealth());
        assertEquals(100, ship.getMaxHealth());
        assertEquals(6, ship.getHitWidth());
        assertEquals(3, ship.getHitHeight());
        assertTrue(ship.getShootingStrategy() instanceof SingleShotStrategy);
    }

    @Test
    void testSetAndGetPosition() {
        Position newPos = new Position(15, 25);
        ship.setPosition(newPos);
        assertEquals(newPos, ship.getPosition());
    }

    @Test
    void testTakeDamageAndDeath() {
        ship.takeDamage(40);
        assertEquals(60, ship.getHealth());
        assertFalse(ship.isDead());

        ship.takeDamage(60);
        assertEquals(0, ship.getHealth());
        assertTrue(ship.isDead());

        ship.takeDamage(10);
        assertEquals(0, ship.getHealth());
    }

    @Test
    void testSetHealth() {
        ship.setHealth(50);
        ship.setMaxHealth(100);
        assertEquals(50, ship.getHealth());
        assertEquals(100, ship.getMaxHealth());

        ship.setHealth(0);
        assertEquals(0, ship.getHealth());
        assertTrue(ship.isDead());
    }

    @Test
    void testCooldownMechanics() throws InterruptedException {
        ship.setShotCooldown(50);
        ship.setDefaultShotCooldown(1000);

        assertEquals(1000, ship.getDefaultShotCooldown());
        assertTrue(ship.canShoot());

        ship.shoot();
        assertFalse(ship.canShoot());

        Thread.sleep(60);
        assertTrue(ship.canShoot());
    }

    @Test
    void testUpdateCooldownNotifiesObserver() throws InterruptedException {
        List<ShipEvent> events = new ArrayList<>();
        ship.addObserver(events::add);

        ship.setShotCooldown(100);
        ship.shoot();
        Thread.sleep(50);

        ship.updateCooldown();

        assertFalse(events.isEmpty());
        ShipEvent lastEvent = events.get(events.size() - 1);
        assertEquals(ShipEventType.SHOT_COOLDOWN_CHANGED, lastEvent.getType());
        assertTrue(lastEvent.getValue() >= 0 && lastEvent.getValue() <= 100);
    }

    @Test
    void testShootingStrategySetterGetter() {
        SingleShotStrategy strategy = new SingleShotStrategy();
        ship.setShootingStrategy(strategy);
        assertEquals(strategy, ship.getShootingStrategy());
    }

    @Test
    void testResetRestoresInitialState() {
        ship.setPosition(new Position(50, 50));
        ship.takeDamage(50);
        ship.setShotCooldown(2000);

        ship.reset();

        assertEquals(10, ship.getPosition().x());
        assertEquals(20, ship.getPosition().y());
        assertEquals(100, ship.getHealth());
        assertEquals(1000, ship.getShotCooldown());
    }

    @Test
    void testObserverNotifications() {
        List<ShipEvent> events = new ArrayList<>();
        Observer<ShipEvent> observer = events::add;

        ship.addObserver(observer);

        ship.setHealth(80);
        ship.setShotCooldown(500);

        ship.takeDamage(80);

        assertEquals(4, events.size());
        assertEquals(ShipEventType.HEALTH_CHANGED, events.get(0).getType());
        assertEquals(80, events.get(0).getValue());

        assertEquals(ShipEventType.SHOT_COOLDOWN_CHANGED, events.get(1).getType());

        assertEquals(ShipEventType.HEALTH_CHANGED, events.get(2).getType());
        assertEquals(0, events.get(2).getValue());

        assertEquals(ShipEventType.SHIP_DIED, events.get(3).getType());
    }

    @Test
    void testRemoveObserver() {
        List<ShipEvent> events = new ArrayList<>();
        Observer<ShipEvent> observer = events::add;

        ship.addObserver(observer);
        ship.removeObserver(observer);

        ship.setHealth(50);
        assertTrue(events.isEmpty());
    }
}
