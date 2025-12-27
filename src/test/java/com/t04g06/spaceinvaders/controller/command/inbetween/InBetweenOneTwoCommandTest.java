package com.t04g06.spaceinvaders.controller.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class InBetweenOneTwoCommandTest {

    private Game game;
    private InBetweenOneTwoCommand inBetweenOneTwoCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        inBetweenOneTwoCommand = new InBetweenOneTwoCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        inBetweenOneTwoCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.INBETWEENONETWO, false);
    }
}
