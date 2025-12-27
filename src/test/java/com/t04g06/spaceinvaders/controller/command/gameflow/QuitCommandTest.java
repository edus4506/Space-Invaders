package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class QuitCommandTest {

    private Game game;
    private QuitCommand quitCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        quitCommand = new QuitCommand(game);
    }

    @Test
    void executeCallsGameExit() {
        quitCommand.execute();
        verify(game, atLeastOnce()).exit(0);
    }
}

