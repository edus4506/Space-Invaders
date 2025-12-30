package com.t04g06.spaceinvaders.view.level;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

class LevelBossScreenTest {

    @Test
    void drawBackground_executesWithoutThrowing() {
        TextGraphics graphics = mock(TextGraphics.class);
        LevelBossScreen screen = new LevelBossScreen();

        assertDoesNotThrow(() ->
                screen.drawBackground(graphics, 200, 100)
        );
    }

    @Test
    void drawEnemies_withBossEnemy_hpAboveZero_coversBossBarBranch() {
        TextGraphics graphics = mock(TextGraphics.class);
        LevelBossScreen screen = new LevelBossScreen();

        BossEnemy boss = new BossEnemy(10, 10);
        boss.takeDamage(1);

        assertDoesNotThrow(() ->
                screen.drawEnemies(
                        java.util.List.of(boss),
                        graphics
                )
        );

        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void drawEnemies_withBossEnemy_hpZero_coversDeadBossBranch() {
        TextGraphics graphics = mock(TextGraphics.class);
        LevelBossScreen screen = new LevelBossScreen();

        BossEnemy boss = new BossEnemy(10, 10);
        while (boss.getHp() > 0) {
            boss.takeDamage(1);
        }

        assertDoesNotThrow(() ->
                screen.drawEnemies(
                        java.util.List.of(boss),
                        graphics
                )
        );
    }

    @Test
    void fullDraw_executesAllPaths() {
        TextGraphics graphics = mock(TextGraphics.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        LevelBossSpace space = new LevelBossSpace(200, 100);
        space.getEnemies().add(new BossEnemy(10, 10));
        space.getBullets().add(new Bullet(20, 20));
        space.setCollision(new Position(30, 30));
        space.setShipCollision(new Position(40, 40));

        LevelBossScreen screen = new LevelBossScreen();

        assertDoesNotThrow(() ->
                screen.draw(graphics, 200, 100, scoreManager, space)
        );

        verify(graphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }
}
