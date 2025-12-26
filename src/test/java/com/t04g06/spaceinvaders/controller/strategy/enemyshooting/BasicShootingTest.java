package com.t04g06.spaceinvaders.controller.strategy.enemyshooting;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.enemytypes.BasicEnemy;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BasicShootingTest {

    static class FixedRandom extends Random {
        private final int value;
        FixedRandom(int value) { this.value = value; }
        @Override public int nextInt(int bound) { return value; }
    }

    static void setRng(Object strategy, Random rng) {
        try {
            Field f = strategy.getClass().getDeclaredField("rng");
            f.setAccessible(true);
            f.set(strategy, rng);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tryShoot_whenCooldownNotPassed_doesNothing() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        List<Bullet> bullets = new ArrayList<>();
        when(space.getBullets()).thenReturn(bullets);

        BasicEnemy enemy = new BasicEnemy(10, 20);
        long now = 1000L;
        enemy.setLastShotTime(now);

        new BasicShooting().tryShoot(enemy, space, now);

        assertEquals(0, bullets.size());
        assertEquals(now, enemy.getLastShotTime());
        verifyNoMoreInteractions(space);
    }

    @Test
    void tryShoot_whenCooldownPassed_andRngHits_addsBullet_andUpdatesLastShotTime() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        List<Bullet> bullets = new ArrayList<>();
        when(space.getBullets()).thenReturn(bullets);

        BasicEnemy enemy = new BasicEnemy(10, 20);
        long now = 100000L;
        enemy.setLastShotTime(0L);

        BasicShooting s = new BasicShooting();
        setRng(s, new FixedRandom(0));

        s.tryShoot(enemy, space, now);

        assertEquals(1, bullets.size());
        Bullet b = bullets.getFirst();
        assertTrue(b.isFromEnemy());
        assertEquals(1, b.getBullet_speed());
        assertEquals(enemy.getPosition().x() + 3, b.getPosition().x());
        assertEquals(enemy.getPosition().y() + 4, b.getPosition().y());
        assertEquals(now, enemy.getLastShotTime());

        verify(space).getBullets();
        verifyNoMoreInteractions(space);
    }

    @Test
    void tryShoot_whenCooldownPassed_andRngMisses_doesNothing() {
        EnemyLevelSpace space = mock(EnemyLevelSpace.class);
        List<Bullet> bullets = new ArrayList<>();
        when(space.getBullets()).thenReturn(bullets);

        BasicEnemy enemy = new BasicEnemy(10, 20);
        long now = 100000L;
        enemy.setLastShotTime(0L);
        long beforeLastShot = enemy.getLastShotTime();

        BasicShooting s = new BasicShooting();
        setRng(s, new FixedRandom(249));

        s.tryShoot(enemy, space, now);

        assertEquals(0, bullets.size());
        assertEquals(beforeLastShot, enemy.getLastShotTime());

        verifyNoInteractions(space);
    }
}
