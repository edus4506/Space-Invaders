package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LevelTwoSpaceTest {

    private LevelTwoSpace level;

    @BeforeEach
    void setUp() {
        level = new LevelTwoSpace(100, 50);
    }

    @Test
    void testResetLevel() {
        level.setShipHit(true);
        level.setCollision(new Position(5,5));
        level.setShipCollision(new Position(6,6));

        level.resetLevel();

        assertFalse(level.isShipHit());
        assertEquals(new Position(0, 0), level.getCollisions());
        assertEquals(new Position(0, 0), level.getShipCollision());
        assertTrue(level.getEnemies().isEmpty());
        assertTrue(level.getBullets().isEmpty());
    }

    @Test
    void testShipIsCreatedInCorrectPosition() {
        Ship ship = level.getShip();

        assertNotNull(ship);
        assertEquals(50, ship.getPosition().x());
        assertEquals(43, ship.getPosition().y());
    }

    @Test
    void testEnemyLineCount() {
        assertEquals(4, level.getEnemyLineCount());
    }

    @Test
    void testCreateEnemyLineCreatesCorrectEnemyType() {
        level.createEnemyLine(0);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(7, enemies.size());
        assertEquals(EnemyType.TANK, enemies.getFirst().getType());

        level.resetLevel();

        level.createEnemyLine(1);
        List<Enemy> enemies1 = level.getEnemies();

        assertEquals(7, enemies1.size());
        assertEquals(EnemyType.BASIC, enemies1.get(1).getType());
    }

    @Test
    void testShipHitFlag() {
        assertFalse(level.isShipHit());

        level.setShipHit(true);
        assertTrue(level.isShipHit());
    }

    @Test
    void testBounds() {
        assertEquals(0, level.getMinX());
        assertEquals(95, level.getMaxX());
        assertEquals(0, level.getMinY());
        assertEquals(49, level.getMaxY());
    }

    @Test
    void testBulletsListStartsEmpty() {
        assertTrue(level.getBullets().isEmpty());
    }

    @Test
    void testCollisionAndShipCollision() {
        Position p1 = new Position(1, 2);
        Position p2 = new Position(3, 4);

        level.setCollision(p1);
        level.setShipCollision(p2);

        assertEquals(p1, level.getCollisions());
        assertEquals(p2, level.getShipCollision());
    }

    @Test
    void testEnemyMoveDelayModifier() {
        level.setEnemyMoveDelayModifier(500);
        assertEquals(500, level.getEnemyMoveDelayModifier());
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
