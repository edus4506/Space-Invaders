package com.t04g06.spaceinvaders.controller.command.level;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class LevelBossCommandTest {

    @Test
    void execute_changesStateToLevelBossWithRestartFlag() {
        Game game = mock(Game.class);

        LevelBossCommand command = new LevelBossCommand(game);

        command.execute();

        verify(game).changeState(StateType.LEVELBOSS, true);
    }
}
