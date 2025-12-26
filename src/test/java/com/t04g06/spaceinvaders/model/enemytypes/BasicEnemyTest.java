package com.t04g06.spaceinvaders.model.enemytypes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BasicEnemyTest {

    @Test
    void constructor_setsTypePositionAndHp() {
        BasicEnemy e = new BasicEnemy(3, 4);
        assertEquals(3, e.getPosition().x());
        assertEquals(4, e.getPosition().y());
        assertEquals(EnemyType.BASIC, e.getType());
        assertEquals(1, e.getHp());
        assertFalse(e.isDead());
    }

    @Test
    void takeDamage_killsAtOne() {
        BasicEnemy e = new BasicEnemy(0, 0);
        e.takeDamage(1);
        assertTrue(e.isDead());
    }
}
