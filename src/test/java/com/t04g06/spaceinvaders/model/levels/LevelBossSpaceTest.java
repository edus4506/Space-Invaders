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
    void testInitialStateFully() {
        Ship ship = level.getShip();

        assertAll(
                () -> assertEquals(50, ship.getPosition().x()),
                () -> assertEquals(43, ship.getPosition().y()),
                () -> assertEquals(3, level.getEnemyLineCount()),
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
        LevelBossSpace custom = new LevelBossSpace(80, 40);

        assertEquals(0, custom.getMinX());
        assertEquals(75, custom.getMaxX());
        assertEquals(0, custom.getMinY());
        assertEquals(39, custom.getMaxY());
    }

    @Test
    void testFirstLineTankExactPositions() {
        level.createEnemyLine(0);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(3, enemies.size());

        int startX = 100 - 10 - ((3 - 1) * 12);

        for (int i = 0; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            assertEquals(EnemyType.TANK, e.getType());
            assertEquals(startX + i * 12 + 12, e.getPosition().x());
            assertEquals(22, e.getPosition().y());
        }
    }

    @Test
    void testBossLineCreatesSingleBossWithExactPosition() {
        level.createEnemyLine(0);
        level.createEnemyLine(1);

        List<Enemy> enemies = level.getEnemies();

        assertEquals(4, enemies.size());

        Enemy boss = enemies.stream()
                .filter(e -> e instanceof BossEnemy)
                .findFirst()
                .orElseThrow();

        assertEquals(EnemyType.BOSS, boss.getType());
        assertEquals(20, boss.getPosition().y());

        int startX = 5;
        int expectedX = startX + (enemies.size() - 2) * 6;

        assertEquals(expectedX, boss.getPosition().x());
    }

    @Test
    void testShooterLinePositionedRelativeToBoss() {
        level.createEnemyLine(0);
        level.createEnemyLine(1);

        Enemy boss = level.getEnemies().stream()
                .filter(e -> e instanceof BossEnemy)
                .findFirst()
                .orElseThrow();

        int bossX = boss.getPosition().x();

        level.createEnemyLine(2);
        List<Enemy> enemies = level.getEnemies();

        assertEquals(9, enemies.size());

        for (int i = 4; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            assertEquals(EnemyType.SHOOTER, e.getType());
            assertEquals(bossX - 21 + (i - 4) * 12, e.getPosition().x());
            assertEquals(20, e.getPosition().y());
        }
    }

    @Test
    void testEvenAndOddStartXAreDifferent() {
        level.createEnemyLine(0);
        int evenX = level.getEnemies().getFirst().getPosition().x();

    @Test
    void testBounds() {
        assertEquals(0, level.getMinX());
        assertEquals(95, level.getMaxX());
        assertEquals(0, level.getMinY());
        assertEquals(49, level.getMaxY());
    }
        level.getEnemies().clear();

        level.createEnemyLine(1);
        int oddX = level.getEnemies().getFirst().getPosition().x();

        assertNotEquals(evenX, oddX);
    }

    @Test
    void testCollisionIdentity() {
        Position p1 = new Position(3, 4);
        Position p2 = new Position(5, 6);

        level.setCollision(p1);
        assertSame(p1, level.getCollisions());

        level.setCollision(p2);
        assertSame(p2, level.getCollisions());
    }

    @Test
    void testShipCollisionIdentity() {
        Position p = new Position(7, 8);
        level.setShipCollision(p);

        assertSame(p, level.getShipCollision());
    }

    @Test
    void testLastShotTimeMutationKill() {
        level.setLastShotTime(777);
        assertEquals(777, level.getLastShotTime());

        level.setLastShotTime(778);
        assertNotEquals(777, level.getLastShotTime());
    }

    @Test
    void testCooldownPercentBoundaries() {
        level.setCooldownPercent(0.0);
        assertEquals(0.0, level.getCooldownPercent());

        level.setCooldownPercent(0.8);
        assertEquals(0.8, level.getCooldownPercent());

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
        level.setEnemyMoveDelayModifier(900);
        assertEquals(900, level.getEnemyMoveDelayModifier());

        level.setEnemyMoveDelayModifier(0);
        assertEquals(0, level.getEnemyMoveDelayModifier());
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
