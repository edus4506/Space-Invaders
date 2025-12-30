package com.t04g06.spaceinvaders.model.levels;

import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import com.t04g06.spaceinvaders.model.levels.space.LevelThreeSpace;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class LevelThreeSpaceTest {

    @Test
    void constructor_initializesShipAndCooldowns() {
        int width = 160;
        int height = 90;

        LevelThreeSpace level = new LevelThreeSpace(width, height);

        assertNotNull(level.getShip());
        assertEquals(width / 2, level.getShip().getPosition().x());
        assertEquals(height - 7, level.getShip().getPosition().y());
        assertEquals(3, level.getShip().getHealth());

        assertEquals(1000, level.getShip().getDefaultShotCooldown());
        assertEquals(1000, level.getShip().getShotCooldown());
    }

    @Test
    void lineTypesAndEnemyCount_areCorrect() {
        LevelThreeSpace level = new LevelThreeSpace(120, 60);

        EnemyType[] types = level.getLineTypes();
        assertArrayEquals(
                new EnemyType[]{
                        EnemyType.TANK,
                        EnemyType.SHOOTER,
                        EnemyType.SHOOTER,
                        EnemyType.TANK,
                        EnemyType.SHOOTER
                },
                types
        );

        assertEquals(7, level.getEnemyCount(0));
        assertEquals(7, level.getEnemyCount(1));
        assertEquals(7, level.getEnemyCount(2));
        assertEquals(7, level.getEnemyCount(3));
        assertEquals(7, level.getEnemyCount(4));
        assertEquals(5, level.getEnemyLineCount());
    }

    @Test
    void createEnemyLine_evenLine_usesRightAlignedStartX() {
        int width = 160;
        LevelThreeSpace level = new LevelThreeSpace(width, 70);

        level.createEnemyLine(0);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(7, enemies.size());

        int startX = width - 10 - ((7 - 1) * 12);

        for (int i = 0; i < 7; i++) {
            assertEquals(startX + i * 12, enemies.get(i).getPosition().x());
            assertEquals(10, enemies.get(i).getPosition().y());
        }
    }

    @Test
    void createEnemyLine_oddLine_usesLeftAlignedStartX() {
        LevelThreeSpace level = new LevelThreeSpace(160, 70);

        level.createEnemyLine(1);

        List<Enemy> enemies = level.getEnemies();
        assertEquals(7, enemies.size());

        int startX = 5;

        for (int i = 0; i < 7; i++) {
            assertEquals(startX + i * 12, enemies.get(i).getPosition().x());
            assertEquals(10, enemies.get(i).getPosition().y());
        }
    }

    @Test
    void multipleEnemyLines_accumulateEnemiesCorrectly() {
        LevelThreeSpace level = new LevelThreeSpace(160, 70);

        level.createEnemyLine(0);
        level.createEnemyLine(1);
        level.createEnemyLine(2);
        level.createEnemyLine(3);
        level.createEnemyLine(4);

        assertEquals(35, level.getEnemies().size());
    }

    @Test
    void enemyTypes_matchLineDefinition() {
        LevelThreeSpace level = new LevelThreeSpace(160, 70);

        level.createEnemyLine(0);
        level.createEnemyLine(1);
        level.createEnemyLine(2);
        level.createEnemyLine(3);
        level.createEnemyLine(4);

        List<Enemy> enemies = level.getEnemies();

        for (int i = 0; i < 7; i++)
            assertEquals(EnemyType.TANK, enemies.get(i).getType());

        for (int i = 7; i < 14; i++)
            assertEquals(EnemyType.SHOOTER, enemies.get(i).getType());

        for (int i = 14; i < 21; i++)
            assertEquals(EnemyType.SHOOTER, enemies.get(i).getType());

        for (int i = 21; i < 28; i++)
            assertEquals(EnemyType.TANK, enemies.get(i).getType());

        for (int i = 28; i < 35; i++)
            assertEquals(EnemyType.SHOOTER, enemies.get(i).getType());
    }

    @Test
    void resetLevel_clearsStateAndResetsFlags() {
        LevelThreeSpace level = new LevelThreeSpace(160, 70);

        level.createEnemyLine(0);
        level.getBullets().add(mock(Bullet.class));

        level.setCollision(new Position(3, 4));
        level.setShipCollision(new Position(5, 6));
        level.setShipHit(true);
        level.setEnemyMoveDelayModifier(500);

        level.resetLevel();

        assertEquals(0, level.getEnemies().size());
        assertEquals(0, level.getBullets().size());

        assertEquals(0, level.getCollisions().x());
        assertEquals(0, level.getCollisions().y());

        assertEquals(0, level.getShipCollision().x());
        assertEquals(0, level.getShipCollision().y());

        assertFalse(level.isShipHit());

        assertEquals(1000, level.getShip().getDefaultShotCooldown());
        assertEquals(1000, level.getShip().getShotCooldown());
        assertEquals(3, level.getShip().getHealth());
    }

    @Test
    void boundsAndCooldownPercent_areValid() {
        int width = 160;
        int height = 90;

        LevelThreeSpace level = new LevelThreeSpace(width, height);

        assertEquals(0, level.getMinX());
        assertEquals(width - 5, level.getMaxX());
        assertEquals(0, level.getMinY());
        assertEquals(height - 1, level.getMaxY());

        double percent = level.getCooldownPercent();
        assertTrue(percent >= 0.0);
        assertTrue(percent <= 1.0);
    }
}
