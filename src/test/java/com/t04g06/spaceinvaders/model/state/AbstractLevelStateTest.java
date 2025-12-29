package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AbstractLevelStateTest {

    static class TestLevelState extends AbstractLevelState<LevelSpace> {

        boolean resetExtraCalled = false;

        TestLevelState(Game game, LevelSpace levelSpace, ScoreManager scoreManager) {
            super(game, levelSpace, scoreManager);
        }

        @Override
        protected void resetExtraState() {
            resetExtraCalled = true;
        }

        @Override
        public void setupObservers(PowerUpManager powerUpManager) {}

        @Override
        protected void updateEnemies() {}

        @Override
        public void update(TextGraphics graphics) {}

        @Override
        public StateType getStateType() {
            return StateType.LEVELONE;
        }
    }

    private TestLevelState createState(Game game, LevelSpace levelSpace) {
        return new TestLevelState(game, levelSpace, mock(ScoreManager.class));
    }

    @Test
    void constructor_initializesAllCoreFields() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        assertSame(game, state.game);
        assertSame(levelSpace, state.levelSpace);
        assertSame(scoreManager, state.scoreManager);
        assertNotNull(state.bulletController);
    }

    @Test
    void handleInput_escapeKey_executesPauseCommand() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);

        TestLevelState state = createState(game, levelSpace);

        state.handleInput(new KeyStroke(KeyType.Escape));

        verify(game, times(1)).changeState(StateType.PAUSE, false);
    }

    @Test
    void handleInput_multipleMoveLeftBindings_movesShipLeft() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        Ship ship = new Ship(10, 5, 3);
        when(levelSpace.getShip()).thenReturn(ship);

        // caso o ShipController use limites
        when(levelSpace.getMinX()).thenReturn(0);
        when(levelSpace.getMaxX()).thenReturn(200);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        int x0 = ship.getPosition().x();

        state.handleInput(new KeyStroke('a', false, false));
        int x1 = ship.getPosition().x();
        assertTrue(x1 < x0);

        state.handleInput(new KeyStroke('A', false, false));
        int x2 = ship.getPosition().x();
        assertTrue(x2 < x1);

        state.handleInput(new KeyStroke(KeyType.ArrowLeft));
        int x3 = ship.getPosition().x();
        assertTrue(x3 < x2);
    }

    @Test
    void handleInput_multipleMoveRightBindings_movesShipRight() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        Ship ship = new Ship(10, 5, 3);
        when(levelSpace.getShip()).thenReturn(ship);

        when(levelSpace.getMinX()).thenReturn(0);
        when(levelSpace.getMaxX()).thenReturn(200);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        int x0 = ship.getPosition().x();

        state.handleInput(new KeyStroke('d', false, false));
        int x1 = ship.getPosition().x();
        assertTrue(x1 > x0);

        state.handleInput(new KeyStroke('D', false, false));
        int x2 = ship.getPosition().x();
        assertTrue(x2 > x1);

        state.handleInput(new KeyStroke(KeyType.ArrowRight));
        int x3 = ship.getPosition().x();
        assertTrue(x3 > x2);
    }

    @Test
    void handleInput_unboundKey_doesNothing() {
        LevelSpace levelSpace = mock(LevelSpace.class);
        Game game = mock(Game.class);

        TestLevelState state = createState(game, levelSpace);

        state.handleInput(new KeyStroke('x', false, false));

        verifyNoInteractions(game, levelSpace);
    }

    @Test
    void restartLevel_resetsLevelAndExtraState() {
        LevelSpace levelSpace = mock(LevelSpace.class);
        Game game = mock(Game.class);

        TestLevelState state = createState(game, levelSpace);

        state.restartLevel();

        verify(levelSpace, times(1)).resetLevel();
        assertTrue(state.resetExtraCalled);
    }
}
