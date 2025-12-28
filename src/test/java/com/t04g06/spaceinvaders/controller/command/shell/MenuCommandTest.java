package com.t04g06.spaceinvaders.controller.command.shell;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MenuCommandTest {

    @Test
    void execute_changesStateToMenuWithRestartFlag() {
        Game game = mock(Game.class);

        MenuCommand command = new MenuCommand(game);

        command.execute();

        verify(game).changeState(StateType.MENU, true);
    }
}
