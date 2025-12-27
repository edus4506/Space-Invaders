package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class GameOverCommandTest {

    @Test
    void execute_changesStateToGameOver() {
        Game game = mock(Game.class);

        GameOverCommand command = new GameOverCommand(game);

        command.execute();

        verify(game).changeState(StateType.GAMEOVER, false);
    }
}
