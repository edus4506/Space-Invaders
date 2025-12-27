package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PauseCommandTest {

    @Test
    void execute_changesStateToPause() {
        Game game = mock(Game.class);

        PauseCommand command = new PauseCommand(game);

        command.execute();

        verify(game).changeState(StateType.PAUSE, false);
    }
}
