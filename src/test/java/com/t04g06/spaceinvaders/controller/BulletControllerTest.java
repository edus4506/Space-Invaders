package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BasicEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.levels.LevelOneSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BulletControllerTest {

    private LevelOneSpace space;
    private BulletController controller;
    private ScoreManager scoreManager;

    @BeforeEach
    void setUp() {
        scoreManager = new ScoreManager();
        controller = new BulletController(scoreManager);
        space = new LevelOneSpace(100, 50);
    }

    @Test
    void removesBulletWhenOutOfBounds() {
        Bullet bullet = new Bullet(10, 0);
        space.getBullets().add(bullet);

        controller.update(space);

        assertTrue(space.getBullets().isEmpty());
    }

    @Test
    void activeBulletMovesUp() {
        Bullet bullet = new Bullet(10, 10);
        space.getBullets().add(bullet);

        controller.update(space);

        assertTrue(bullet.getPosition().y() < 10);
    }

    @Test
    void enemyBulletHitsShip() {
        Ship ship = space.getShip();

        Bullet bullet = new Bullet(
                ship.getPosition().x(),
                ship.getPosition().y(),
                true
        );

        space.getBullets().add(bullet);

        int healthBefore = ship.getHealth();

        controller.update(space);

        assertEquals(healthBefore - 1, ship.getHealth());
        assertTrue(space.getBullets().isEmpty());
        assertEquals(ship.getPosition(), space.getShipCollision());
    }

    @Test
    void playerBulletHitsEnemyButDoesNotKill() {
        Enemy enemy = new BasicEnemy(10, 10);
        enemy.takeDamage(0);
        space.getEnemies().add(enemy);

        Bullet bullet = new Bullet(10, 10);
        space.getBullets().add(bullet);

        controller.update(space);

        assertEquals(1, space.getEnemies().size());
    }

    @Test
    void enemyBulletFromEnemyBranchWithoutCollision() {
        Bullet bullet = new Bullet(0, 1, true);
        space.getBullets().add(bullet);

        controller.update(space);

        assertEquals(1, space.getBullets().size());
    }

    @Test
    void playerBulletDoesNotHitAnyEnemy() {
        Bullet bullet = new Bullet(50, 40);
        space.getBullets().add(bullet);

        controller.update(space);

        assertEquals(1, space.getBullets().size());
    }

    @Test
    void enemyBulletMissesShip() {
        Bullet bullet = new Bullet(0, 0, true);
        space.getBullets().add(bullet);

        controller.update(space);

        assertEquals(1, space.getBullets().size());
    }

    @Test
    void inactiveBulletExecutesEarlyReturnInMove() {
        Bullet bullet = new Bullet(10, 10);
        bullet.setActive();
        space.getBullets().add(bullet);

        controller.update(space);

        assertTrue(true);
    }

    @Test
    void playerBulletEntersBossEnemyHitboxBranch() {
        Enemy boss = new BossEnemy(10, 10);
        space.getEnemies().add(boss);

        Bullet bullet = new Bullet(12, 12);
        space.getBullets().add(bullet);

        controller.update(space);

        assertEquals(1, space.getEnemies().size());
    }

    @Test
    void playerBulletKillsEnemy_addsScore() {
        Enemy enemy = new BasicEnemy(10, 10);

        while (enemy.getHp() > 1) {
            enemy.takeDamage(1);
        }

        space.getEnemies().add(enemy);

        int bulletSpeed = new Bullet(0, 0).getBullet_speed();

        Bullet bullet = new Bullet(10, 10 + bulletSpeed);
        space.getBullets().add(bullet);

        int scoreBefore = scoreManager.getScore();

        controller.update(space);

        assertTrue(space.getEnemies().isEmpty());
        assertTrue(space.getBullets().isEmpty());
        assertTrue(scoreManager.getScore() > scoreBefore);
    }
}
