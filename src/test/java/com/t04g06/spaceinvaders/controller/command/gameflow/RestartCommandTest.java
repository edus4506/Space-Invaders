package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class RestartCommandTest {
    
    private Game game;
    private RestartCommand restartCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        restartCommand = new RestartCommand(game);
    }

    @Test
    void executeCallsRestartGame() {
        restartCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.LEVELONE, true);
    }
}
