package com.t04g06.spaceinvaders.model.state.levels;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.levels.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.state.level.LevelThreeState;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LevelThreeStateTest {

    private Game game;
    private ScreenViewLevel<LevelThreeSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelThreeState levelThreeState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        screenView = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = mock(ScoreManager.class);
        graphics = mock(TextGraphics.class);

        levelThreeState = new LevelThreeState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateTypeReturnsLevelOne() {
        assertEquals(StateType.LEVELTHREE, levelThreeState.getStateType());
    }

    @Test
    void restartLevelOne() {

        levelThreeState.getLevelThreeSpace().createEnemyLine(1);
        levelThreeState.getLevelThreeSpace().getBullets().add(new Bullet(10, 10));
        levelThreeState.getLevelThreeSpace().getShip().takeDamage(1);
        levelThreeState.getLevelThreeSpace().setCooldownPercent(10);
        levelThreeState.getLevelThreeSpace().setLastShotTime(10);

        levelThreeState.restartLevel();

        assertEquals(3, levelThreeState.getLevelThreeSpace().getShip().getHealth());
        assertEquals(0, levelThreeState.getLevelThreeSpace().getBullets().size());
        assertEquals(0, levelThreeState.getLevelThreeSpace().getEnemies().size());
        assertEquals(0.0, levelThreeState.getLevelThreeSpace().getCooldownPercent());
        assertEquals(0, levelThreeState.getLevelThreeSpace().getLastShotTime());
    }

    @Test
    void handleInputExecutesCommandWithoutException() {
        KeyStroke leftArrow = mock(KeyStroke.class);
        KeyStroke rightArrow = mock(KeyStroke.class);

        when(leftArrow.getKeyType()).thenReturn(KeyType.ArrowLeft);
        when(rightArrow.getKeyType()).thenReturn(KeyType.ArrowRight);

        assertDoesNotThrow(() -> levelThreeState.handleInput(leftArrow));
        assertDoesNotThrow(() -> levelThreeState.handleInput(rightArrow));
    }

    @Test
    void updateEnemiesCreatesAllEnemyLines() {
        LevelThreeSpace space = levelThreeState.getLevelThreeSpace();

        assertTrue(space.getEnemies().isEmpty());

        int enemyCount = 7;
        int totalWaves = space.getEnemyLineCount();

        assertEquals(4, totalWaves);

        for (int i = 0; i < totalWaves; i++) {
            levelThreeState.update(graphics);

            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }

            levelThreeState.update(graphics);
        }

        assertEquals(enemyCount * totalWaves, space.getEnemies().size());
    }

    @Test
    void updateTriggersGameOverWhenEnemyReachesShip() {
        LevelThreeSpace space = levelThreeState.getLevelThreeSpace();

        for (Enemy e : space.getEnemies()) {
            e.setPosition(new Position(e.getPosition().x(), space.getShip().getPosition().y()));
        }

        levelThreeState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.GAMEOVER), eq(false));
    }

    @Test
    void updateTriggersInBetweenThreeBossWhenEnemiesDie() {
        LevelThreeSpace space = levelThreeState.getLevelThreeSpace();

        int totalWaves = space.getEnemyLineCount();

        for (int i = 0; i < totalWaves; i++) {
            levelThreeState.update(graphics);

            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }

            levelThreeState.update(graphics);
        }

        space.getEnemies().clear();

        levelThreeState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.INBETWEENTHREEBOSS), eq(false));
    }

    @Test
    void updateEnemies_decrementsCurrentYWhenEnemyMovesUp() {
        LevelThreeSpace space = levelThreeState.getLevelThreeSpace();

        levelThreeState.update(graphics);

        Enemy enemy = space.getEnemies().getFirst();
        int originalY = enemy.getPosition().y();

        enemy.setPosition(new Position(enemy.getPosition().x(), originalY - 5));

        levelThreeState.update(graphics);

        assertTrue(enemy.getPosition().y() < originalY);
    }
}
