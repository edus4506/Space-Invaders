package com.t04g06.spaceinvaders.controller.command.level;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class LevelTwoCommandTest {

    @Test
    void execute_changesStateToLevelTwoWithRestartFlag() {
        Game game = mock(Game.class);

        LevelTwoCommand command = new LevelTwoCommand(game);

        command.execute();

        verify(game).changeState(StateType.LEVELTWO, true);
    }
}
