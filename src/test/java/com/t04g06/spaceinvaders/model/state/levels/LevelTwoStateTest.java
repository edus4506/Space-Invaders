package com.t04g06.spaceinvaders.model.state.levels;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.state.level.LevelTwoState;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LevelTwoStateTest {

    private Game game;
    private ScreenViewLevel<LevelTwoSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelTwoState levelTwoState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        screenView = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = mock(ScoreManager.class);
        graphics = mock(TextGraphics.class);

        levelTwoState = new LevelTwoState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateTypeReturnsLevelOne() {
        assertEquals(StateType.LEVELTWO, levelTwoState.getStateType());
    }

    @Test
    void restartLevelOne() {

        levelTwoState.getLevelTwoSpace().createEnemyLine(1);
        levelTwoState.getLevelTwoSpace().getBullets().add(new Bullet(10, 10));
        levelTwoState.getLevelTwoSpace().getShip().takeDamage(1);
        levelTwoState.getLevelTwoSpace().setCooldownPercent(10);
        levelTwoState.getLevelTwoSpace().setLastShotTime(10);

        levelTwoState.restartLevel();

        assertEquals(3, levelTwoState.getLevelTwoSpace().getShip().getHealth());
        assertEquals(0, levelTwoState.getLevelTwoSpace().getBullets().size());
        assertEquals(0, levelTwoState.getLevelTwoSpace().getEnemies().size());
        assertEquals(0.0, levelTwoState.getLevelTwoSpace().getCooldownPercent());
        assertEquals(0, levelTwoState.getLevelTwoSpace().getLastShotTime());
    }

    @Test
    void handleInputExecutesCommandWithoutException() {
        KeyStroke leftArrow = mock(KeyStroke.class);
        KeyStroke rightArrow = mock(KeyStroke.class);

        when(leftArrow.getKeyType()).thenReturn(KeyType.ArrowLeft);
        when(rightArrow.getKeyType()).thenReturn(KeyType.ArrowRight);

        assertDoesNotThrow(() -> levelTwoState.handleInput(leftArrow));
        assertDoesNotThrow(() -> levelTwoState.handleInput(rightArrow));
    }

    @Test
    void updateEnemiesCreatesAllEnemyLines() {
        LevelTwoSpace space = levelTwoState.getLevelTwoSpace();

        assertTrue(space.getEnemies().isEmpty());

        int enemyCount = 7;
        int totalWaves = space.getEnemyLineCount();

        assertEquals(4, totalWaves);

        for (int i = 0; i < totalWaves; i++) {
            levelTwoState.update(graphics);

            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }

            levelTwoState.update(graphics);
        }

        assertEquals(enemyCount * totalWaves, space.getEnemies().size());
    }

    @Test
    void updateTriggersGameOverWhenEnemyReachesShip() {
        LevelTwoSpace space = levelTwoState.getLevelTwoSpace();

        for (Enemy e : space.getEnemies()) {
            e.setPosition(new Position(e.getPosition().x(), space.getShip().getPosition().y()));
        }

        levelTwoState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.GAMEOVER), eq(false));
    }

    @Test
    void updateTriggersInBetweenTwoThreeWhenEnemiesDie() {
        LevelTwoSpace space = levelTwoState.getLevelTwoSpace();

        int totalWaves = space.getEnemyLineCount();

        for (int i = 0; i < totalWaves; i++) {
            levelTwoState.update(graphics);
            for (Enemy e : space.getEnemies()) {
                e.setPosition(new Position(e.getPosition().x(), e.getPosition().y() + 10));
            }
            levelTwoState.update(graphics);
        }

        space.getEnemies().clear();

        levelTwoState.update(graphics);

        verify(game, atLeastOnce()).changeState(eq(StateType.INBETWEENTWOTHREE), eq(false));
    }

    @Test
    void updateEnemies_decrementsCurrentYWhenEnemyMovesUp() {
        LevelTwoSpace space = levelTwoState.getLevelTwoSpace();

        levelTwoState.update(graphics);

        Enemy enemy = space.getEnemies().getFirst();
        int originalY = enemy.getPosition().y();

        enemy.setPosition(new Position(enemy.getPosition().x(), originalY - 5));

        levelTwoState.update(graphics);

        assertTrue(enemy.getPosition().y() < originalY);
    }
}
