package com.t04g06.spaceinvaders.model.state.level;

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
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelThreeStateTest {

    private Game game;
    private ScreenViewLevel<LevelThreeSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelThreeState state;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        screenView = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = new ScoreManager();
        graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(128);
        when(game.getTerminalHeight()).thenReturn(96);

        state = new LevelThreeState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateType_isLevelThree() {
        assertEquals(StateType.LEVELTHREE, state.getStateType());
    }

    @Test
    void restart_resetsState_andReplaysPowerUps() {
        LevelThreeSpace space = state.getLevelThreeSpace();

        space.createEnemyLine(0);
        space.getBullets().add(new Bullet(5, 5));
        space.getShip().takeDamage(1);
        space.setCooldownPercent(0.9);
        space.setLastShotTime(50);

        state.restartLevel();

        assertEquals(3, space.getShip().getHealth());
        assertTrue(space.getEnemies().isEmpty());
        assertTrue(space.getBullets().isEmpty());
        assertEquals(0.0, space.getCooldownPercent());
        assertEquals(0, space.getLastShotTime());

        verify(powerUpManager).replayUnlockedPowerUps();
    }

    @Test
    void handleInput_doesNotCrash() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowLeft);

        assertDoesNotThrow(() -> state.handleInput(key));
    }

    @Test
    void update_setsCooldownPercentInRange() {
        LevelThreeSpace space = state.getLevelThreeSpace();
        space.setLastShotTime(0);

        state.update(graphics);

        double p = space.getCooldownPercent();
        assertTrue(p >= 0.0 && p <= 1.0);
    }

    @Test
    void update_whenEnemiesEmpty_createsFirstWave() {
        LevelThreeSpace space = state.getLevelThreeSpace();

        assertTrue(space.getEnemies().isEmpty());

        state.update(graphics);

        assertFalse(space.getEnemies().isEmpty());
    }

    @Test
    void update_whenAllWavesFinished_transitionsToInBetween() {
        LevelThreeSpace space = state.getLevelThreeSpace();
        int waves = space.getEnemyLineCount();

        for (int i = 0; i < waves; i++) {
            state.update(graphics);
            space.getEnemies().clear();
        }

        state.update(graphics);

        verify(game).changeState(StateType.INBETWEENTHREEBOSS, false);
    }

    @Test
    void update_whenEnemyReachesShip_triggersGameOver() {
        LevelThreeSpace space = state.getLevelThreeSpace();

        state.update(graphics);

        for (Enemy e : space.getEnemies()) {
            e.setPosition(new Position(
                    e.getPosition().x(),
                    space.getShip().getPosition().y()
            ));
        }

        state.update(graphics);

        verify(game).changeState(StateType.GAMEOVER, false);
    }

    @Test
    void update_drawsScreen() {
        LevelThreeSpace space = state.getLevelThreeSpace();

        state.update(graphics);

        verify(screenView).draw(
                eq(graphics),
                eq(128),
                eq(96),
                eq(scoreManager),
                eq(space)
        );
    }
}
