package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ContinueCommandTest {

    private Game game;
    private ContinueCommand continueCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        continueCommand = new ContinueCommand(game);
    }

    @Test
    void executeWithAnteriorLevelStateChangesGameState() {
        LevelState previousLevel = mock(LevelState.class);
        when(previousLevel.getStateType()).thenReturn(StateType.LEVELONE);
        when(game.getAnteriorLevelState()).thenReturn(previousLevel);

        continueCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.LEVELONE, false);
    }

    @Test
    void executeWithNoAnteriorLevelStateDoesNothing() {
        when(game.getAnteriorLevelState()).thenReturn(null);

        continueCommand.execute();

        verify(game, never()).changeState(any(), anyBoolean());
    }
}

