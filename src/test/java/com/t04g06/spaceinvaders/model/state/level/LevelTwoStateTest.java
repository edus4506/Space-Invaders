package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.BulletController;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;
import com.t04g06.spaceinvaders.model.levels.EnemyWaveManager;
import com.t04g06.spaceinvaders.model.levels.LevelOneSpace;
import com.t04g06.spaceinvaders.model.levels.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.observer.Observer;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

import java.lang.reflect.Field;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class LevelTwoStateTest {

    private Game game;
    private ScreenViewLevel<LevelTwoSpace> view;
    private PowerUpManager powerUpManager;
    private ScoreManager scoreManager;
    private TextGraphics graphics;

    private BulletController bulletControllerMock;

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

    // Minimal concrete Enemy for testing
    static class TestEnemy extends Enemy {
        public TestEnemy(int x, int y) {
            super(x, y, EnemyType.BASIC, 1, 1, 1);
        }
    }

    // Create LevelOneState with bulletController mocked
    private LevelTwoState createStateWithBulletMock() throws Exception {
        LevelTwoState state = new LevelTwoState(game, view, powerUpManager, scoreManager);

        // Replace protected bulletController
        bulletControllerMock = mock(BulletController.class);
        Field bulletField = LevelTwoState.class.getSuperclass().getDeclaredField("bulletController");
        bulletField.setAccessible(true);
        bulletField.set(state, bulletControllerMock);

        return state;
    }

    @Test
    void getStateType_returnsLEVELTWO() throws Exception {
        LevelTwoState state = createStateWithBulletMock();
        assertEquals(StateType.LEVELTWO, state.getStateType());
    }

    @Test
    void getLevelTwoSpace_isNotNull() throws Exception {
        LevelTwoState state = createStateWithBulletMock();
        assertNotNull(state.getLevelTwoSpace());
    }

    @Test
    void constructor_registersPowerUpObservers_andReplaysUnlockedPowerUps_inOrder() throws Exception {
        createStateWithBulletMock();

        ArgumentCaptor<Observer> captor = ArgumentCaptor.forClass(Observer.class);

        verify(powerUpManager, times(2)).addObserver(captor.capture());

        assertTrue(captor.getAllValues().stream().anyMatch(o -> o instanceof ShipPowerUpObserver));
        assertTrue(captor.getAllValues().stream().anyMatch(o -> o instanceof EnemySlowDownObserver));

        InOrder inOrder = inOrder(powerUpManager);
        inOrder.verify(powerUpManager, times(2)).addObserver(any());
        inOrder.verify(powerUpManager).replayUnlockedPowerUps();
    }

    @Test
    void update_callsBulletController_andDraw() throws Exception {
        LevelTwoState state = createStateWithBulletMock();
        LevelTwoSpace space = state.getLevelTwoSpace();

        state.update(graphics);

        verify(bulletControllerMock).update(space);
        verify(view).draw(eq(graphics), eq(128), eq(96), eq(scoreManager), eq(space));
    }

    @Test
    void update_enemyReachesShip_triggersGameOver() throws Exception {
        // Use real waveManager for this test
        LevelTwoState state = createStateWithBulletMock();
        LevelTwoSpace space = state.getLevelTwoSpace();

        // Add enemy at ship's Y position
        int shipY = space.getShip().getPosition().y();
        TestEnemy enemy = new TestEnemy(0, shipY);
        space.getEnemies().add(enemy);

        state.update(graphics);

        verify(game).changeState(StateType.GAMEOVER, false);
    }

    @Test
    void resetExtraState_callsWaveManagerReset() throws Exception {
        LevelTwoState state = createStateWithBulletMock();

        // Access waveManager via reflection
        Field waveField = LevelTwoState.class.getDeclaredField("waveManager");
        waveField.setAccessible(true);
        Object waveManager = waveField.get(state);

        // Spy on the real waveManager
        Object waveManagerSpy = spy(waveManager);
        waveField.set(state, waveManagerSpy);

        state.resetExtraState();
        verify((EnemyWaveManager) waveManagerSpy).reset();
    }

    @Test
    void update_allWavesFinished_triggersInBetweenOneTwo() throws Exception {
        // Use real waveManager for this test
        LevelTwoState state = createStateWithBulletMock();
        LevelTwoSpace space = state.getLevelTwoSpace();

        Field lineTypesField = LevelTwoSpace.class.getDeclaredField("lineTypes");
        lineTypesField.setAccessible(true);
        lineTypesField.set(space, new EnemyType[0]);

        // Clear enemies and set wave count to 0 to simulate all waves finished
        space.getEnemies().clear();

        state.update(graphics);

        verify(game).changeState(StateType.INBETWEENTWOTHREE, false);
    }
}
