package com.t04g06.spaceinvaders.controller.strategy.enemyshooting;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import com.t04g06.spaceinvaders.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoShootingTest {

    static class TestEnemy extends Enemy {
        TestEnemy() {
            super(0, 0, EnemyType.BASIC, 1, 7, 4);
        }
    }

    @Test
    void tryShoot_doesNothing_andDoesNotThrow() {
        EnemyShootingStrategy s = new NoShooting();
        Enemy e = new TestEnemy();

        assertDoesNotThrow(() -> s.tryShoot(e, null, 0L));
        assertEquals(new Position(0, 0), e.getPosition());
        assertEquals(1, e.getHp());
    }
}
