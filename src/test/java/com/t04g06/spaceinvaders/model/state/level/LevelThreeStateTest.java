package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.levels.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.Observer;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelThreeStateTest {

    private Game game;
    private ScreenViewLevel<LevelThreeSpace> view;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        view = mock(ScreenViewLevel.class);
        powerUpManager = mock(PowerUpManager.class);
        scoreManager = new ScoreManager();
        graphics = mock(TextGraphics.class);

        when(game.getTerminalWidth()).thenReturn(128);
        when(game.getTerminalHeight()).thenReturn(96);
    }

    @Test
    void getStateType_returnsLEVELTHREE() {
        LevelThreeState state = new LevelThreeState(game, view, powerUpManager, scoreManager);
        assertEquals(StateType.LEVELTHREE, state.getStateType());
    }

    @Test
    void getLevelThreeSpace_isNotNull() {
        LevelThreeState state = new LevelThreeState(game, view, powerUpManager, scoreManager);
        assertNotNull(state.getLevelThreeSpace());
    }

    @Test
    void constructor_registersPowerUpObservers_andReplaysUnlockedPowerUps_inOrder() {
        new LevelThreeState(game, view, powerUpManager, scoreManager);

        @SuppressWarnings("rawtypes")
        ArgumentCaptor<Observer> captor = ArgumentCaptor.forClass(Observer.class);

        verify(powerUpManager, times(2)).addObserver(captor.capture());

        assertTrue(captor.getAllValues().stream().anyMatch(o -> o instanceof ShipPowerUpObserver));
        assertTrue(captor.getAllValues().stream().anyMatch(o -> o instanceof EnemySlowDownObserver));

        InOrder inOrder = inOrder(powerUpManager);
        inOrder.verify(powerUpManager, times(2)).addObserver(any());
        inOrder.verify(powerUpManager).replayUnlockedPowerUps();
    }

    @Test
    void update_drawsView_withCorrectArgs() {
        LevelThreeState state = new LevelThreeState(game, view, powerUpManager, scoreManager);
        LevelThreeSpace space = state.getLevelThreeSpace();

        state.update(graphics);

        verify(view).draw(eq(graphics), eq(128), eq(96), eq(scoreManager), eq(space));
    }

    @Test
    void update_whenEnemiesEmpty_createsWave() {
        LevelThreeState state = new LevelThreeState(game, view, powerUpManager, scoreManager);
        LevelThreeSpace space = state.getLevelThreeSpace();

        space.getEnemies().clear();
        assertTrue(space.getEnemies().isEmpty());

        state.update(graphics);

        assertFalse(space.getEnemies().isEmpty());
    }

    @Test
    void update_whenEnemyReachesShip_triggersGameOver() {
        LevelThreeState state = new LevelThreeState(game, view, powerUpManager, scoreManager);
        LevelThreeSpace space = state.getLevelThreeSpace();

        state.update(graphics);

        int shipY = space.getShip().getPosition().y();
        for (Enemy e : space.getEnemies()) {
            e.setPosition(new Position(e.getPosition().x(), shipY));
        }

        state.update(graphics);

        verify(game).changeState(StateType.GAMEOVER, false);
    }

    @Test
    void update_whenAllWavesFinished_transitionsToInBetweenThreeBoss() {
        LevelThreeState state = new LevelThreeState(game, view, powerUpManager, scoreManager);
        LevelThreeSpace space = state.getLevelThreeSpace();

        int waves = space.getEnemyLineCount();

        for (int i = 0; i < waves; i++) {
            state.update(graphics);
            space.getEnemies().clear();
        }

        state.update(graphics);

        verify(game).changeState(StateType.INBETWEENTHREEBOSS, false);
    }
}
