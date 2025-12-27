package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class RestartCommandTest {

    @Test
    void execute_changesStateToLevelOneWithRestartFlag() {
        Game game = mock(Game.class);

        RestartCommand command = new RestartCommand(game);

        command.execute();

        verify(game).changeState(StateType.LEVELONE, true);
    }
}
