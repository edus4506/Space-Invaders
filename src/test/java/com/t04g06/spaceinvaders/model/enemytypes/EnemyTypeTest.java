package com.t04g06.spaceinvaders.model.enemytypes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemyTypeTest {

    @Test
    void scores_areCorrect() {
        assertEquals(10, EnemyType.BASIC.getScore());
        assertEquals(50, EnemyType.TANK.getScore());
        assertEquals(75, EnemyType.SHOOTER.getScore());
        assertEquals(500, EnemyType.BOSS.getScore());
    }
}
