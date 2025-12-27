package com.t04g06.spaceinvaders.controller.command.shell;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InstructionsCommandTest {

    @Test
    void execute_changesStateToInstructions() {
        Game game = mock(Game.class);

        InstructionsCommand command = new InstructionsCommand(game);

        command.execute();

        verify(game).changeState(StateType.INSTRUCTIONS, false);
    }
}
