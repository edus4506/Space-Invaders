package com.t04g06.spaceinvaders.controller.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InBetweenThreeBossCommandTest {

    @Test
    void execute_changesStateToInBetweenThreeBoss() {
        Game game = mock(Game.class);

        InBetweenThreeBossCommand command = new InBetweenThreeBossCommand(game);

        command.execute();

        verify(game).changeState(StateType.INBETWEENTHREEBOSS, false);
    }
}
