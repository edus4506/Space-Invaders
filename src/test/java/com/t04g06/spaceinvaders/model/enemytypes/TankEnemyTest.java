package com.t04g06.spaceinvaders.model.enemytypes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TankEnemyTest {

    @Test
    void constructor_setsTypePositionAndHp() {
        TankEnemy e = new TankEnemy(3, 4);
        assertEquals(3, e.getPosition().x());
        assertEquals(4, e.getPosition().y());
        assertEquals(EnemyType.TANK, e.getType());
        assertEquals(2, e.getHp());
        assertFalse(e.isDead());
    }

    @Test
    void takeDamage_reducesHp_andDiesAtZeroOrLess() {
        TankEnemy e = new TankEnemy(0, 0);
        e.takeDamage(1);
        assertEquals(1, e.getHp());
        assertFalse(e.isDead());
        e.takeDamage(1);
        assertTrue(e.isDead());
    }
}
