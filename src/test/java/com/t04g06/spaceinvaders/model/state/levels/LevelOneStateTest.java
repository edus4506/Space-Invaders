package com.t04g06.spaceinvaders.model.state.levels;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.levels.LevelOneSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.state.level.LevelOneState;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LevelOneStateTest {

    private Game game;
    private ScreenViewLevel<LevelOneSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelOneState levelOneState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        screenView = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = mock(ScoreManager.class);
        graphics = mock(TextGraphics.class);

        levelOneState = new LevelOneState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateTypeReturnsLevelOne() {
        assertEquals(StateType.LEVELONE, levelOneState.getStateType());
    }

    @Test
    void restartLevelOne() {

        levelOneState.getLevelOneSpace().createEnemyLine(1);
        levelOneState.getLevelOneSpace().getBullets().add(new Bullet(10, 10));
        levelOneState.getLevelOneSpace().getShip().takeDamage(1);
        levelOneState.getLevelOneSpace().setCooldownPercent(10);
        levelOneState.getLevelOneSpace().setLastShotTime(10);

        levelOneState.restartLevel();

        assertEquals(3, levelOneState.getLevelOneSpace().getShip().getHealth());
        assertEquals(0, levelOneState.getLevelOneSpace().getBullets().size());
        assertEquals(0, levelOneState.getLevelOneSpace().getEnemies().size());
        assertEquals(0.0, levelOneState.getLevelOneSpace().getCooldownPercent());
        assertEquals(0, levelOneState.getLevelOneSpace().getLastShotTime());
    }

    @Test
    void handleInputExecutesCommandWithoutException() {
        KeyStroke leftArrow = mock(KeyStroke.class);
        KeyStroke rightArrow = mock(KeyStroke.class);

        when(leftArrow.getKeyType()).thenReturn(KeyType.ArrowLeft);
        when(rightArrow.getKeyType()).thenReturn(KeyType.ArrowRight);

        assertDoesNotThrow(() -> levelOneState.handleInput(leftArrow));
        assertDoesNotThrow(() -> levelOneState.handleInput(rightArrow));
    }

    @Test
    void updateEnemiesCreatesAllEnemyLines() {
        LevelOneSpace space = levelOneState.getLevelOneSpace();

        assertTrue(space.getEnemies().isEmpty());

        int enemyCount = 7;
        int totalWave = space.getEnemyLineCount();

        assertEquals(3, totalWave);

        for (int i = 0; i < totalWave; i++) {
            levelOneState.update(graphics);

            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }

            levelOneState.update(graphics);
        }

        assertEquals(enemyCount * totalWave, space.getEnemies().size());
    }

    @Test
    void updateTriggersGameOverWhenEnemyReachesShip() {
        LevelOneSpace space = levelOneState.getLevelOneSpace();

        for (Enemy e : space.getEnemies()) {
            e.setPosition(new Position(e.getPosition().x(), space.getShip().getPosition().y()));
        }

        levelOneState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.GAMEOVER), eq(false));
    }

    @Test
    void updateTriggersInBetweenOneTwoWhenEnemiesDie() {
        LevelOneSpace space = levelOneState.getLevelOneSpace();

        int totalWaves = space.getEnemyLineCount();

        for (int i = 0; i < totalWaves; i++) {
            levelOneState.update(graphics);

            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }

            levelOneState.update(graphics);
        }

        space.getEnemies().clear();

        levelOneState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.INBETWEENONETWO), eq(false));
    }

    @Test
    void updateEnemies_decrementsCurrentYWhenEnemyMovesUp() {
        LevelOneSpace space = levelOneState.getLevelOneSpace();

        levelOneState.update(graphics);

        Enemy enemy = space.getEnemies().getFirst();
        int originalY = enemy.getPosition().y();

        enemy.setPosition(new Position(enemy.getPosition().x(), originalY - 5));

        levelOneState.update(graphics);

        assertTrue(enemy.getPosition().y() < originalY);
    }
}
