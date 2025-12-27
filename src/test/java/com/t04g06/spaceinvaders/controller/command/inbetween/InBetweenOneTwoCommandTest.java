package com.t04g06.spaceinvaders.controller.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InBetweenOneTwoCommandTest {

    @Test
    void execute_changesStateToInBetweenOneTwo() {
        Game game = mock(Game.class);

        InBetweenOneTwoCommand command = new InBetweenOneTwoCommand(game);

        command.execute();

        verify(game).changeState(StateType.INBETWEENONETWO, false);
    }
}
