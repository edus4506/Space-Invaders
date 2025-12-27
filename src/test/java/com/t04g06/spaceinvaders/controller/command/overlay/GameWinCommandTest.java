package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class GameWinCommandTest {

    @Test
    void execute_changesStateToGameWin() {
        Game game = mock(Game.class);

        GameWinCommand command = new GameWinCommand(game);

        command.execute();

        verify(game).changeState(StateType.GAMEWIN, false);
    }
}
