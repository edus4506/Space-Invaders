package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.LevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ContinueCommandTest {

    @Test
    void execute_changesStateWhenLastLevelExists() {
        Game game = mock(Game.class);
        LevelState levelState = mock(LevelState.class);
        StateType stateType = mock(StateType.class);

        when(game.getAnteriorLevelState()).thenReturn(levelState);
        when(levelState.getStateType()).thenReturn(stateType);

        ContinueCommand command = new ContinueCommand(game);

        command.execute();

        verify(game).changeState(stateType, false);
    }

    @Test
    void execute_doesNothingWhenLastLevelIsNull() {
        Game game = mock(Game.class);

        when(game.getAnteriorLevelState()).thenReturn(null);

        ContinueCommand command = new ContinueCommand(game);

        command.execute();

        verify(game, never()).changeState(any(), anyBoolean());
    }
}
