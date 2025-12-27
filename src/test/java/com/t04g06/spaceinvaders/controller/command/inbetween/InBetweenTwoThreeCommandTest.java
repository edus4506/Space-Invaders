package com.t04g06.spaceinvaders.controller.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class InBetweenTwoThreeCommandTest {

    private Game game;
    private InBetweenTwoThreeCommand inBetweenTwoThreeCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        inBetweenTwoThreeCommand = new InBetweenTwoThreeCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        inBetweenTwoThreeCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.INBETWEENTWOTHREE, false);
    }
}
