package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.EnemyShootingStrategy;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.NoShooting;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemyTest {

    static class TestEnemy extends Enemy {
        TestEnemy(int x, int y, EnemyType type, int hp, int w, int h) {
            super(x, y, type, hp, w, h);
        }
    }

    @Test
    void constructor_setsPositionTypeHp_andDefaults() {
        Enemy e = new TestEnemy(3, 4, EnemyType.BASIC, 2, 7, 4);

        assertEquals(3, e.getPosition().x());
        assertEquals(4, e.getPosition().y());
        assertEquals(EnemyType.BASIC, e.getType());
        assertEquals(2, e.getHp());
        assertEquals(0, e.getLastMove());
        assertEquals(0, e.getLastShotTime());
        assertTrue(e.getShootingStrategy() instanceof NoShooting);
        assertFalse(e.isDead());
    }

    @Test
    void setPosition_updatesPosition() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7, 4);

        e.setPosition(new Position(9, 8));
        assertEquals(9, e.getPosition().x());
        assertEquals(8, e.getPosition().y());
    }

    @Test
    void setMoveDelay_setsMoveDelay() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7, 4);

        e.setMoveDelay(123L);
        assertEquals(123L, e.getMoveDelay());
    }

    @Test
    void setLastMove_setsLastMove() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7, 4);

        e.setLastMove(999L);
        assertEquals(999L, e.getLastMove());
    }

    @Test
    void setLastShotTime_setsLastShotTime() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7, 4);

        e.setLastShotTime(456L);
        assertEquals(456L, e.getLastShotTime());
    }

    @Test
    void takeDamage_reducesHp_andDeathIsHpLessOrEqualZero() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7, 4);

        e.takeDamage(1);
        assertEquals(0, e.getHp());
        assertTrue(e.isDead());
    }

    @Test
    void takeDamage_canGoNegative_butStillDead() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7 , 4);

        e.takeDamage(10);
        assertTrue(e.getHp() < 0);
        assertTrue(e.isDead());
    }

    @Test
    void setShootingStrategy_changesStrategy() {
        Enemy e = new TestEnemy(0, 0, EnemyType.BASIC, 1, 7, 4);

        EnemyShootingStrategy s = new NoShooting();
        e.setShootingStrategy(s);

        assertSame(s, e.getShootingStrategy());
    }
}
