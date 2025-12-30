package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class LevelBossSpaceTest {

    @Test
    void constructor_setsShipPositionLivesAndCooldowns() {
        int width = 120;
        int height = 60;

        LevelBossSpace level = new LevelBossSpace(width, height);

        assertNotNull(level.getShip());
        assertEquals(width / 2, level.getShip().getPosition().x());
        assertEquals(height - 7, level.getShip().getPosition().y());
        assertEquals(3, level.getShip().getHealth());

        assertEquals(1000, level.getShip().getDefaultShotCooldown());
        assertEquals(1000, level.getShip().getShotCooldown());
        assertEquals(0, level.getEnemies().size());
        assertEquals(0, level.getBullets().size());
    }

    @Test
    void lineTypesAndCounts_matchExpected() {
        LevelBossSpace level = new LevelBossSpace(120, 60);

        EnemyType[] types = level.getLineTypes();
        assertArrayEquals(new EnemyType[]{EnemyType.TANK, EnemyType.BOSS, EnemyType.SHOOTER}, types);

        assertEquals(3, level.getEnemyCount(0));
        assertEquals(1, level.getEnemyCount(1));
        assertEquals(5, level.getEnemyCount(2));
        assertEquals(3, level.getEnemyLineCount());
    }

    @Test
    void createEnemyLine_line0_placesThreeTanksWithExpectedPositions() {
        int width = 120;
        LevelBossSpace level = new LevelBossSpace(width, 60);

        level.createEnemyLine(0);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(3, enemies.size());

        int startX = width - 10 - ((level.getEnemyCount(0) - 1) * 12);

        assertEquals(startX + 12, enemies.get(0).getPosition().x());
        assertEquals(22, enemies.get(0).getPosition().y());

        assertEquals(startX + 24, enemies.get(1).getPosition().x());
        assertEquals(22, enemies.get(1).getPosition().y());

        assertEquals(startX + 36, enemies.get(2).getPosition().x());
        assertEquals(22, enemies.get(2).getPosition().y());
    }

    @Test
    void createEnemyLine_line1_placesBossUsingEnemiesSizeOffset() {
        LevelBossSpace level = new LevelBossSpace(120, 60);

        level.createEnemyLine(0);
        assertEquals(3, level.getEnemies().size());

        level.createEnemyLine(1);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(4, enemies.size());

        Enemy boss = enemies.get(3);
        assertTrue(boss instanceof BossEnemy);

        int startX = 5;
        int expectedX = startX + 0 * 12 + (3 - 1) * 6;

        assertEquals(expectedX, boss.getPosition().x());
        assertEquals(20, boss.getPosition().y());
    }

    @Test
    void createEnemyLine_line2_placesShootersRelativeToBossPosition() {
        LevelBossSpace level = new LevelBossSpace(120, 60);

        level.createEnemyLine(0);
        level.createEnemyLine(1);

        BossEnemy boss = (BossEnemy) level.getEnemies().stream()
                .filter(e -> e instanceof BossEnemy)
                .findFirst()
                .orElseThrow();

        int bossX = boss.getPosition().x();

        level.createEnemyLine(2);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(3 + 1 + 5, enemies.size());

        for (int i = 0; i < 5; i++) {
            Enemy shooter = enemies.get(4 + i);
            int expectedX = bossX - 21 + i * 12;

            assertEquals(expectedX, shooter.getPosition().x());
            assertEquals(20, shooter.getPosition().y());
        }
    }

    @Test
    void resetLevel_clearsStateAndResetsFlagsAndCollisions() {
        LevelBossSpace level = new LevelBossSpace(120, 60);

        level.createEnemyLine(0);
        level.createEnemyLine(1);

        level.getBullets().add(mock(Bullet.class));

        level.setCollision(new Position(7, 8));
        level.setShipCollision(new Position(9, 10));
        level.setShipHit(true);
        level.setEnemyMoveDelayModifier(123);

        assertFalse(level.getEnemies().isEmpty());
        assertFalse(level.getBullets().isEmpty());
        assertTrue(level.isShipHit());

        level.resetLevel();

        assertEquals(0, level.getEnemies().size());
        assertEquals(0, level.getBullets().size());

        assertEquals(0, level.getCollisions().x());
        assertEquals(0, level.getCollisions().y());

        assertEquals(0, level.getShipCollision().x());
        assertEquals(0, level.getShipCollision().y());

        assertFalse(level.isShipHit());
    }

    @Test
    void boundsAndCooldownPercent_areConsistent() {
        int width = 120;
        int height = 60;
        LevelBossSpace level = new LevelBossSpace(width, height);

        assertEquals(0, level.getMinX());
        assertEquals(width - 5, level.getMaxX());
        assertEquals(0, level.getMinY());
        assertEquals(height - 1, level.getMaxY());

        double p = level.getCooldownPercent();
        assertTrue(p >= 0.0 && p <= 1.0);
    }
}
