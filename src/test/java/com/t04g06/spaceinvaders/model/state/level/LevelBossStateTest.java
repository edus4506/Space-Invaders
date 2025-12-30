package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.levels.wave.EnemyWaveManager;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class LevelBossStateTest {

    private Game game;
    private ScreenViewLevel<LevelBossSpace> view;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        view = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = new ScoreManager();
        when(game.getTerminalWidth()).thenReturn(128);
        when(game.getTerminalHeight()).thenReturn(96);
    }

    private static Object getPrivateField(Object target, String fieldName) {
        try {
            Field f = target.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            return f.get(target);
        } catch (Exception e) {
            fail("Failed to read field '" + fieldName + "': " + e.getMessage());
            return null;
        }
    }

    private static void setPrivateField(Object target, String fieldName, Object value) {
        try {
            Field f = target.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            f.set(target, value);
        } catch (Exception e) {
            fail("Failed to write field '" + fieldName + "': " + e.getMessage());
        }
    }

    @Test
    void getStateType_returnsLEVELBOSS() {
        LevelBossState state = new LevelBossState(game, view, powerUpManager, scoreManager);
        assertEquals(StateType.LEVELBOSS, state.getStateType());
    }

    @Test
    void getLevelBossSpace_isNotNull() {
        LevelBossState state = new LevelBossState(game, view, powerUpManager, scoreManager);
        assertNotNull(state.getLevelBossSpace());
    }

    @Test
    void setupObservers_addsPowerUpObservers_andReplaysUnlockedPowerUps() {
        LevelBossState state = new LevelBossState(game, view, powerUpManager, scoreManager);
        clearInvocations(powerUpManager);
        state.setupObservers(powerUpManager);
        verify(powerUpManager).addObserver(any(ShipPowerUpObserver.class));
        verify(powerUpManager).addObserver(any(EnemySlowDownObserver.class));
        verify(powerUpManager).replayUnlockedPowerUps();
        verifyNoMoreInteractions(powerUpManager);
    }

    @Test
    void update_drawsView_withCorrectDimensionsAndScoreManager() {
        LevelBossState state = new LevelBossState(game, view, powerUpManager, scoreManager);
        TextGraphics graphics = mock(TextGraphics.class);
        state.update(graphics);
        verify(view).draw(eq(graphics), eq(128), eq(96), eq(scoreManager), any(LevelBossSpace.class));
    }

    @Test
    void update_delegatesToWaveManagerUpdate() {
        LevelBossState state = new LevelBossState(game, view, powerUpManager, scoreManager);
        EnemyWaveManager original = (EnemyWaveManager) getPrivateField(state, "waveManager");
        EnemyWaveManager spyWaveManager = spy(original);
        setPrivateField(state, "waveManager", spyWaveManager);
        state.update(mock(TextGraphics.class));
        verify(spyWaveManager).update(any(LevelBossSpace.class), eq(game));
    }

    @Test
    void resetExtraState_callsWaveManagerReset() {
        LevelBossState state = new LevelBossState(game, view, powerUpManager, scoreManager);
        EnemyWaveManager original = (EnemyWaveManager) getPrivateField(state, "waveManager");
        EnemyWaveManager spyWaveManager = spy(original);
        setPrivateField(state, "waveManager", spyWaveManager);
        state.resetExtraState();
        verify(spyWaveManager).reset();
    }
}
