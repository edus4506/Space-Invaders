package com.t04g06.spaceinvaders.model.state.level;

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
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelTwoStateTest {

    private Game game;
    private ScreenViewLevel<LevelTwoSpace> screenView;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private LevelTwoState state;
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

        state = new LevelTwoState(game, screenView, powerUpManager, scoreManager);
    }

    @Test
    void getStateType_isLevelTwo() {
        assertEquals(StateType.LEVELTWO, state.getStateType());
    }

    @Test
    void restart_resetsState_andReplaysPowerUps() {
        LevelTwoSpace space = state.getLevelTwoSpace();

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
        LevelTwoSpace space = state.getLevelTwoSpace();
        space.setLastShotTime(0);

        state.update(graphics);

        double p = space.getCooldownPercent();
        assertTrue(p >= 0.0 && p <= 1.0);
    }

    @Test
    void update_whenEnemiesEmpty_createsFirstWave() {
        LevelTwoSpace space = state.getLevelTwoSpace();

        assertTrue(space.getEnemies().isEmpty());

        state.update(graphics);

        assertFalse(space.getEnemies().isEmpty());
    }

    @Test
    void update_whenAllWavesFinished_transitionsToInBetween() {
        LevelTwoSpace space = state.getLevelTwoSpace();
        int waves = space.getEnemyLineCount();

        for (int i = 0; i < waves; i++) {
            state.update(graphics);
            space.getEnemies().clear();
        }

        state.update(graphics);

        verify(game).changeState(StateType.INBETWEENTWOTHREE, false);
    }

    @Test
    void update_whenEnemyReachesShip_triggersGameOver() {
        LevelTwoSpace space = state.getLevelTwoSpace();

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
        LevelTwoSpace space = state.getLevelTwoSpace();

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
