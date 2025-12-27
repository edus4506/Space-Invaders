package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class PauseCommandTest {

    private Game game;
    private PauseCommand pauseCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        pauseCommand = new PauseCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        pauseCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.PAUSE, false);
    }
}
