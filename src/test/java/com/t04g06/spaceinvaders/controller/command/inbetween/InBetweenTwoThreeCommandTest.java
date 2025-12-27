package com.t04g06.spaceinvaders.controller.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InBetweenTwoThreeCommandTest {

    @Test
    void execute_changesStateToInBetweenTwoThree() {
        Game game = mock(Game.class);

        InBetweenTwoThreeCommand command = new InBetweenTwoThreeCommand(game);

        command.execute();

        verify(game).changeState(StateType.INBETWEENTWOTHREE, false);
    }
}
