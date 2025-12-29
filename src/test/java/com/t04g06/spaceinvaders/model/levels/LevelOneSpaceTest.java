package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LevelOneSpaceTest {

    private LevelOneSpace level;

    @BeforeEach
    void setUp() {
        level = new LevelOneSpace(100, 50);
    }

    @Test
    void testResetLevel() {
        level.setShipHit(true);
        level.setCollision(new Position(5,5));
        level.setShipCollision(new Position(6,6));
        level.getShip().setShotCooldown(500);

        level.resetLevel();

        assertFalse(level.isShipHit());
        assertEquals(new Position(0, 0), level.getCollisions());
        assertEquals(new Position(0, 0), level.getShipCollision());
        assertEquals(1000, level.getShip().getShotCooldown());
        assertEquals(1000, level.getShip().getDefaultShotCooldown());
        assertTrue(level.getEnemies().isEmpty());
        assertTrue(level.getBullets().isEmpty());
    }

    @Test
    void testInitialDimensions() {
        assertEquals(0, level.getMinX());
        assertEquals(95, level.getMaxX());
        assertEquals(0, level.getMinY());
        assertEquals(49, level.getMaxY());
    }

    @Test
    void testEnemyLineCount() {
        assertEquals(3, level.getEnemyLineCount());
    }

    @Test
    void testCreateEnemyLineAddsEnemies() {
        level.createEnemyLine(0);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(7, enemies.size());
        assertEquals(EnemyType.BASIC, enemies.getFirst().getType());

        level.resetLevel();

        level.createEnemyLine(1);
        List<Enemy> enemies1 = level.getEnemies();

        assertEquals(7, enemies1.size());
        assertEquals(EnemyType.BASIC, enemies.get(1).getType());
    }

    @Test
    void testCollisionSetAndGet() {
        Position p = new Position(10, 20);
        level.setCollision(p);

        assertEquals(p, level.getCollisions());
    }

    @Test
    void testShipCollisionSetAndGet() {
        Position p = new Position(5, 6);
        level.setShipCollision(p);

        assertEquals(p, level.getShipCollision());
    }

    @Test
    void testShipHitFlag() {
        assertFalse(level.isShipHit());

        level.setShipHit(true);
        assertTrue(level.isShipHit());
    }

    @Test
    void testEnemyMoveDelayModifier() {
        level.setEnemyMoveDelayModifier(200);
        assertEquals(200, level.getEnemyMoveDelayModifier());
    }

    @Test
    void testShipExists() {
        assertNotNull(level.getShip());
    }

    @Test
    void testGetCooldownPercentDelegatesToShip() throws InterruptedException {
        assertTrue(level.getCooldownPercent() >= 1.0);

        level.getShip().shoot();
        assertTrue(level.getCooldownPercent() < 1.0);
        Thread.sleep(level.getShip().getShotCooldown() + 10);
        assertTrue(level.getCooldownPercent() >= 1.0);
    }
}
