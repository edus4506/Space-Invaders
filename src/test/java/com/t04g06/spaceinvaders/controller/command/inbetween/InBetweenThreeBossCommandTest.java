package com.t04g06.spaceinvaders.controller.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class InBetweenThreeBossCommandTest {

    private Game game;
    private InBetweenThreeBossCommand inBetweenThreeBossCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        inBetweenThreeBossCommand = new InBetweenThreeBossCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        inBetweenThreeBossCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.INBETWEENTHREEBOSS, false);
    }
}
