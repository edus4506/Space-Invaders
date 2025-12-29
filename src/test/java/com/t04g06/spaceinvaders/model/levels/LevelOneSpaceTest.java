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
    void testInitialStateFully() {
        Ship ship = level.getShip();

        assertAll(
                () -> assertEquals(0, level.getMinX()),
                () -> assertEquals(95, level.getMaxX()),
                () -> assertEquals(0, level.getMinY()),
                () -> assertEquals(49, level.getMaxY()),
                () -> assertEquals(3, level.getEnemyLineCount()),
                () -> assertTrue(level.getEnemies().isEmpty()),
                () -> assertTrue(level.getBullets().isEmpty()),
                () -> assertFalse(level.isShipHit()),
                () -> assertEquals(0, level.getLastShotTime()),
                () -> assertEquals(1.0, level.getCooldownPercent()),
                () -> assertEquals(0, level.getEnemyMoveDelayModifier()),
                () -> assertEquals(50, ship.getPosition().x()),
                () -> assertEquals(43, ship.getPosition().y())
        );
    }

    @Test
    void testCreateEnemyLineEvenLine() {
        level.createEnemyLine(0);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(7, enemies.size());

        Enemy first = enemies.getFirst();
        Enemy last = enemies.getLast();

        assertAll(
                () -> assertEquals(EnemyType.BASIC, first.getType()),
                () -> assertTrue(first.getPosition().x() > last.getPosition().x() - 100),
                () -> assertEquals(10, first.getPosition().y()),
                () -> assertEquals(10, last.getPosition().y())
        );
    }

    @Test
    void testCreateEnemyLineOddLine() {
        level.createEnemyLine(1);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(7, enemies.size());

        Enemy first = enemies.getFirst();

        assertAll(
                () -> assertEquals(EnemyType.BASIC, first.getType()),
                () -> assertEquals(5, first.getPosition().x()),
                () -> assertEquals(10, first.getPosition().y())
        );
    }

    @Test
    void testMultipleEnemyLinesAccumulateCorrectly() {
        level.createEnemyLine(0);
        level.createEnemyLine(1);
        level.createEnemyLine(2);

        assertEquals(21, level.getEnemies().size());
    }

    @Test
    void testCollisionObjectIdentity() {
        Position p1 = new Position(10, 20);
        Position p2 = new Position(30, 40);

        level.setCollision(p1);
        assertSame(p1, level.getCollisions());

        level.setCollision(p2);
        assertSame(p2, level.getCollisions());
        assertNotEquals(p1, level.getCollisions());
    }

    @Test
    void testShipCollisionObjectIdentity() {
        Position p = new Position(5, 6);
        level.setShipCollision(p);

        assertSame(p, level.getShipCollision());
    }

    @Test
    void testCooldownPercentBoundaries() {
        level.setCooldownPercent(0.0);
        assertEquals(0.0, level.getCooldownPercent());

        level.setCooldownPercent(0.75);
        assertEquals(0.75, level.getCooldownPercent());

        level.setCooldownPercent(1.0);
        assertEquals(1.0, level.getCooldownPercent());
    }

    @Test
    void testLastShotTimeMutationKill() {
        level.setLastShotTime(100);
        assertEquals(100, level.getLastShotTime());

        level.setLastShotTime(101);
        assertNotEquals(100, level.getLastShotTime());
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
        level.setEnemyMoveDelayModifier(200);
        assertEquals(200, level.getEnemyMoveDelayModifier());

        level.setEnemyMoveDelayModifier(0);
        assertEquals(0, level.getEnemyMoveDelayModifier());
    }

    @Test
    void testEnemyExactPositionsEvenLine() {
        level.createEnemyLine(0);
        List<Enemy> enemies = level.getEnemies();

        int expectedStartX = 100 - 10 - ((7 - 1) * 12);

        for (int i = 0; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            assertEquals(expectedStartX + i * 12, e.getPosition().x());
            assertEquals(10, e.getPosition().y());
        }
    }

    @Test
    void testShipExactInitialPosition() {
        Ship ship = level.getShip();

        assertEquals(100 / 2, ship.getPosition().x());
        assertEquals(50 - 7, ship.getPosition().y());
    }

    @Test
    void testWorldLimitsAreConsistent() {
        LevelOneSpace custom = new LevelOneSpace(80, 40);

        assertEquals(75, custom.getMaxX());
        assertEquals(39, custom.getMaxY());
    }

    @Test
    void testEvenAndOddLinesHaveDifferentStartX() {
        level.createEnemyLine(0);
        int evenX = level.getEnemies().getFirst().getPosition().x();

        level.getEnemies().clear();

        level.createEnemyLine(1);
        int oddX = level.getEnemies().getFirst().getPosition().y();

        assertNotEquals(evenX, oddX);
    }
}
