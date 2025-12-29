package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LevelThreeSpaceTest {

    private LevelThreeSpace level;

    @BeforeEach
    void setUp() {
        level = new LevelThreeSpace(100, 50);
    }

    @Test
    void testInitialStateFully() {
        Ship ship = level.getShip();

        assertAll(
                () -> assertEquals(50, ship.getPosition().x()),
                () -> assertEquals(43, ship.getPosition().y()),
                () -> assertEquals(4, level.getEnemyLineCount()),
                () -> assertTrue(level.getEnemies().isEmpty()),
                () -> assertTrue(level.getBullets().isEmpty()),
                () -> assertFalse(level.isShipHit()),
                () -> assertEquals(0, level.getLastShotTime()),
                () -> assertEquals(1.0, level.getCooldownPercent()),
                () -> assertEquals(0, level.getEnemyMoveDelayModifier())
        );
    }

    @Test
    void testWorldBoundsExact() {
        LevelThreeSpace custom = new LevelThreeSpace(80, 40);

        assertEquals(0, custom.getMinX());
        assertEquals(75, custom.getMaxX());
        assertEquals(0, custom.getMinY());
        assertEquals(39, custom.getMaxY());
    }

    @Test
    void testCreateEnemyLineEvenIndexExactPositions() {
        level.createEnemyLine(0);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(7, enemies.size());

        int expectedStartX = 100 - 10 - ((7 - 1) * 12);

        for (int i = 0; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            assertEquals(EnemyType.TANK, e.getType());
            assertEquals(expectedStartX + i * 12, e.getPosition().x());
            assertEquals(10, e.getPosition().y());
        }
    }

    @Test
    void testCreateEnemyLineOddIndexExactPositions() {
        level.createEnemyLine(1);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(7, enemies.size());

        for (int i = 0; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            assertEquals(EnemyType.SHOOTER, e.getType());
            assertEquals(5 + i * 12, e.getPosition().x());
            assertEquals(10, e.getPosition().y());
        }
    }

    @Test
    void testAllEnemyLineTypesCorrect() {
        level.createEnemyLine(0);
        level.createEnemyLine(1);
        level.createEnemyLine(2);
        level.createEnemyLine(3);

        List<Enemy> enemies = level.getEnemies();

        assertEquals(28, enemies.size());

        assertEquals(EnemyType.TANK, enemies.get(0).getType());
        assertEquals(EnemyType.SHOOTER, enemies.get(7).getType());
        assertEquals(EnemyType.TANK, enemies.get(14).getType());
        assertEquals(EnemyType.SHOOTER, enemies.get(21).getType());
    }

    @Test
    void testEvenAndOddLinesStartDifferently() {
        level.createEnemyLine(0);
        int evenX = level.getEnemies().getFirst().getPosition().x();

        level.getEnemies().clear();

        level.createEnemyLine(1);
        int oddX = level.getEnemies().getFirst().getPosition().x();

        assertNotEquals(evenX, oddX);
    }

    @Test
    void testCollisionIdentity() {
        Position p1 = new Position(2, 3);
        Position p2 = new Position(4, 5);

        level.setCollision(p1);
        assertSame(p1, level.getCollisions());

        level.setCollision(p2);
        assertSame(p2, level.getCollisions());
    }

    @Test
    void testShipCollisionIdentity() {
        Position p = new Position(6, 7);
        level.setShipCollision(p);

        assertSame(p, level.getShipCollision());
    }

    @Test
    void testLastShotTimeMutationKill() {
        level.setLastShotTime(100);
        assertEquals(100, level.getLastShotTime());

        level.setLastShotTime(101);
        assertNotEquals(100, level.getLastShotTime());
    }

    @Test
    void testCooldownPercentBoundaries() {
        level.setCooldownPercent(0.0);
        assertEquals(0.0, level.getCooldownPercent());

        level.setCooldownPercent(0.6);
        assertEquals(0.6, level.getCooldownPercent());

        level.setCooldownPercent(1.0);
        assertEquals(1.0, level.getCooldownPercent());
    }

    @Test
    void testShipHitToggle() {
        level.setShipHit(true);
        assertTrue(level.isShipHit());

        level.setShipHit(false);
        assertFalse(level.isShipHit());
    }

    @Test
    void testEnemyMoveDelayModifierMutationKill() {
        level.setEnemyMoveDelayModifier(300);
        assertEquals(300, level.getEnemyMoveDelayModifier());

        level.setEnemyMoveDelayModifier(0);
        assertEquals(0, level.getEnemyMoveDelayModifier());
    }
}
