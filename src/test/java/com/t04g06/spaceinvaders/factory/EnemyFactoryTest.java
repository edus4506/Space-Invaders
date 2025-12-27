package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.BasicShooting;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.BossShooting;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.enemytypes.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemyFactoryTest {

    @Test
    void createEnemy_basicEnemy() {
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.BASIC, 1, 2, 10);

        assertInstanceOf(BasicEnemy.class, enemy);
        assertEquals(10, enemy.getMoveDelay());
    }

    @Test
    void createEnemy_tankEnemy() {
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.TANK, 3, 4, 20);

        assertInstanceOf(TankEnemy.class, enemy);
        assertEquals(20, enemy.getMoveDelay());
    }

    @Test
    void createEnemy_shooterEnemy() {
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.SHOOTER, 5, 6, 30);

        assertInstanceOf(ShooterEnemy.class, enemy);
        assertEquals(30, enemy.getMoveDelay());
        assertInstanceOf(BasicShooting.class, enemy.getShootingStrategy());
    }

    @Test
    void createEnemy_bossEnemy() {
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.BOSS, 7, 8, 40);

        assertInstanceOf(BossEnemy.class, enemy);
        assertEquals(40, enemy.getMoveDelay());
        assertInstanceOf(BossShooting.class, enemy.getShootingStrategy());
    }

    @Test
    void createEnemy_nullType_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                EnemyFactory.createEnemy(null, 0, 0, 0)
        );
    }
}
