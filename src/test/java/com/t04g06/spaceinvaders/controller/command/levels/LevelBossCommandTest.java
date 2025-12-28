package com.t04g06.spaceinvaders.controller.command.levels;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LevelBossCommandTest {

    private Game game;
    private LevelBossCommand levelBossCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        levelBossCommand = new LevelBossCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        levelBossCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.LEVELBOSS, true);
    }
}
