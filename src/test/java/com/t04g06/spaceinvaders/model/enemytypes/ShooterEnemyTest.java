package com.t04g06.spaceinvaders.model.enemytypes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShooterEnemyTest {

    @Test
    void constructor_setsTypePositionAndHp() {
        ShooterEnemy e = new ShooterEnemy(5, 6);
        assertEquals(5, e.getPosition().x());
        assertEquals(6, e.getPosition().y());
        assertEquals(EnemyType.SHOOTER, e.getType());
        assertEquals(1, e.getHp());
        assertFalse(e.isDead());
    }

    @Test
    void takeDamage_killsAtOne() {
        ShooterEnemy e = new ShooterEnemy(0, 0);
        e.takeDamage(1);
        assertTrue(e.isDead());
    }
}
