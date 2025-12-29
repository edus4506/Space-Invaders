package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.LevelSpace;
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

    @Test
    void constructor_initializesFields() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        assertNotNull(state);
        assertNotNull(state.bulletController);
        assertEquals(game, state.game);
        assertEquals(levelSpace, state.levelSpace);
        assertEquals(scoreManager, state.scoreManager);
    }

    @Test
    void handleInput_withBoundKey_executesCommand() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        state.handleInput(new KeyStroke(KeyType.Escape));

        verify(game).changeState(StateType.PAUSE, false);
    }

    @Test
    void handleInput_withUnboundKey_doesNothing() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        state.handleInput(new KeyStroke('x', false, false));

        verifyNoInteractions(game);
    }

    @Test
    void handleInput_escapeChangesStateToPause() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        state.handleInput(new KeyStroke(KeyType.Escape));

        verify(game).changeState(eq(StateType.PAUSE), eq(false));
    }

    @Test
    void restartLevel_resetsLevelAndExtraState() {
        Game game = mock(Game.class);
        LevelSpace levelSpace = mock(LevelSpace.class);
        ScoreManager scoreManager = mock(ScoreManager.class);

        TestLevelState state = new TestLevelState(game, levelSpace, scoreManager);

        state.restartLevel();

        verify(levelSpace).resetLevel();
        assertTrue(state.resetExtraCalled);
    }
}
