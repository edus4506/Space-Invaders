package com.t04g06.spaceinvaders.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BulletTest {

    @Test
    void constructor_default_setsActiveSpeedAndFromEnemyFalse() {
        Bullet b = new Bullet(1, 2);
        assertEquals(1, b.getPosition().x());
        assertEquals(2, b.getPosition().y());
        assertTrue(b.isActive());
        assertEquals(2, b.getBullet_speed());
        assertFalse(b.isFromEnemy());
    }

    @Test
    void constructor_withFromEnemy_setsFlag() {
        Bullet b = new Bullet(1, 2, true);
        assertTrue(b.isFromEnemy());
    }

    @Test
    void setPosition_updatesPosition() {
        Bullet b = new Bullet(0, 0);
        b.setPosition(new Position(10, 20));
        assertEquals(10, b.getPosition().x());
        assertEquals(20, b.getPosition().y());
    }

    @Test
    void setSpeed_updatesSpeed() {
        Bullet b = new Bullet(0, 0);
        b.setSpeed(9);
        assertEquals(9, b.getBullet_speed());
    }

    @Test
    void setActive_deactivatesBullet() {
        Bullet b = new Bullet(0, 0);
        b.setActive();
        assertFalse(b.isActive());
    }
}
