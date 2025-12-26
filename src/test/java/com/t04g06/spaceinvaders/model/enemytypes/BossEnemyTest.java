package com.t04g06.spaceinvaders.model.enemytypes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BossEnemyTest {

    @Test
    void constructor_setsTypePositionAndHp() {
        BossEnemy e = new BossEnemy(5, 6);
        assertEquals(5, e.getPosition().x());
        assertEquals(6, e.getPosition().y());
        assertEquals(EnemyType.BOSS, e.getType());
        assertEquals(209, e.getHp());
        assertFalse(e.isDead());
    }

    @Test
    void takeDamage_reducesHp_andDiesAtZeroOrLess() {
        BossEnemy e = new BossEnemy(0, 0);
        e.takeDamage(209);
        assertEquals(0, e.getHp());
        assertTrue(e.isDead());
    }
}
