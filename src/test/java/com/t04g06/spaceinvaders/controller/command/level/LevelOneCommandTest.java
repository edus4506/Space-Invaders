package com.t04g06.spaceinvaders.controller.command.level;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class LevelOneCommandTest {

    @Test
    void execute_changesStateToLevelOneWithRestartFlag() {
        Game game = mock(Game.class);

        LevelOneCommand command = new LevelOneCommand(game);

        command.execute();

        verify(game).changeState(StateType.LEVELONE, true);
    }
}
