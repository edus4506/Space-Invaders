package com.t04g06.spaceinvaders.controller.command.shell;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class InstructionsCommandTest {

    private Game game;
    private InstructionsCommand instructionsCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        instructionsCommand = new InstructionsCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        instructionsCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.INSTRUCTIONS, false);
    }
}
