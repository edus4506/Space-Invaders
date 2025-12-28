package com.t04g06.spaceinvaders.controller.command.level;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class LevelThreeCommandTest {

    @Test
    void execute_changesStateToLevelThreeWithRestartFlag() {
        Game game = mock(Game.class);

        LevelThreeCommand command = new LevelThreeCommand(game);

        command.execute();

        verify(game).changeState(StateType.LEVELTHREE, true);
    }
}
