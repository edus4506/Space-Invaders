package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LevelBossSpaceTest {

    private LevelBossSpace level;

    @BeforeEach
    void setUp() {
        level = new LevelBossSpace(100, 50);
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
        assertEquals(3, level.getEnemyLineCount());
    }

    @Test
    void testCreateEnemyLineFirstLine() {
        level.createEnemyLine(0);
        List<Enemy> enemies = level.getEnemies();
        assertEquals(3, enemies.size());
        assertEquals(EnemyType.TANK, enemies.getFirst().getType());
    }

    @Test
    void testCreateEnemyLineBossLine() {
        level.createEnemyLine(0);
        level.createEnemyLine(1);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(4, enemies.size());
        assertTrue(enemies.stream().anyMatch(e -> e instanceof BossEnemy));
    }

    @Test
    void testCreateEnemyLineLastLineRelativeToBoss() {
        level.createEnemyLine(0);
        level.createEnemyLine(1);
        level.createEnemyLine(2);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(9, enemies.size());
        assertEquals(EnemyType.SHOOTER, enemies.getLast().getType());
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
        Position p1 = new Position(3, 4);
        Position p2 = new Position(5, 6);
        level.setCollision(p1);
        level.setShipCollision(p2);
        assertEquals(p1, level.getCollisions());
        assertEquals(p2, level.getShipCollision());
    }

    @Test
    void testEnemyMoveDelayModifier() {
        level.setEnemyMoveDelayModifier(900);
        assertEquals(900, level.getEnemyMoveDelayModifier());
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
