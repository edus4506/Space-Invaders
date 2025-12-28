package com.t04g06.spaceinvaders.model.state.levels;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.levels.LevelBossSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.state.level.LevelBossState;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LevelBossStateTest {

    private Game game;
    private ScreenViewLevel<LevelBossSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelBossState levelBossState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        screenView = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = mock(ScoreManager.class);
        graphics = mock(TextGraphics.class);

        levelBossState = new LevelBossState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateTypeReturnsLevelOne() {
        assertEquals(StateType.LEVELBOSS, levelBossState.getStateType());
    }

    @Test
    void restartLevelOne() {

        levelBossState.getLevelBossSpace().createEnemyLine(1);
        levelBossState.getLevelBossSpace().getBullets().add(new Bullet(10, 10));
        levelBossState.getLevelBossSpace().getShip().takeDamage(1);
        levelBossState.getLevelBossSpace().setCooldownPercent(10);
        levelBossState.getLevelBossSpace().setLastShotTime(10);

        levelBossState.restartLevel();

        assertEquals(3, levelBossState.getLevelBossSpace().getShip().getHealth());
        assertEquals(0, levelBossState.getLevelBossSpace().getBullets().size());
        assertEquals(0, levelBossState.getLevelBossSpace().getEnemies().size());
        assertEquals(0.0, levelBossState.getLevelBossSpace().getCooldownPercent());
        assertEquals(0, levelBossState.getLevelBossSpace().getLastShotTime());
    }

    @Test
    void handleInputExecutesCommandWithoutException() {
        KeyStroke leftArrow = mock(KeyStroke.class);
        KeyStroke rightArrow = mock(KeyStroke.class);

        when(leftArrow.getKeyType()).thenReturn(KeyType.ArrowLeft);
        when(rightArrow.getKeyType()).thenReturn(KeyType.ArrowRight);

        assertDoesNotThrow(() -> levelBossState.handleInput(leftArrow));
        assertDoesNotThrow(() -> levelBossState.handleInput(rightArrow));
    }

    @Test
    void updateEnemiesCreatesAllEnemyLines() {
        LevelBossSpace space = levelBossState.getLevelBossSpace();

        assertTrue(space.getEnemies().isEmpty());

        int[] enemyCount = {3, 1, 5};
        int totalExpected = 0;
        int totalWaves = space.getEnemyLineCount();

        assertEquals(3, totalWaves);

        for (int line = 0; line < enemyCount.length; line++) {
            space.createEnemyLine(line);
            totalExpected += enemyCount[line];
        }

        assertEquals(totalExpected, space.getEnemies().size());
    }

    @Test
    void updateTriggersGameOverWhenEnemyReachesShip() {
        LevelBossSpace space = levelBossState.getLevelBossSpace();

        for (Enemy e : space.getEnemies()) {
            e.setPosition(new Position(e.getPosition().x(), space.getShip().getPosition().y()));
        }

        levelBossState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.GAMEOVER), eq(false));
    }

    @Test
    void updateTriggersGameWinWhenEnemiesDie() {
        LevelBossSpace space = levelBossState.getLevelBossSpace();

        int totalWaves = space.getEnemyLineCount();

        for (int i = 0; i < totalWaves; i++) {
            levelBossState.update(graphics);

            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }

            levelBossState.update(graphics);
        }

        space.getEnemies().clear();

        levelBossState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.GAMEWIN), eq(false));
    }

    @Test
    void updateEnemies_decrementsCurrentYWhenEnemyMovesUp() {
        LevelBossSpace space = levelBossState.getLevelBossSpace();

        levelBossState.update(graphics);

        Enemy enemy = space.getEnemies().getFirst();
        int originalY = enemy.getPosition().y();

        enemy.setPosition(new Position(enemy.getPosition().x(), originalY - 5));

        levelBossState.update(graphics);

        assertTrue(enemy.getPosition().y() < originalY);
    }
}
