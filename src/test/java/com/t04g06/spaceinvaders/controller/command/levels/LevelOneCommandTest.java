package com.t04g06.spaceinvaders.controller.command.levels;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelOneCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LevelOneCommandTest {

    private Game game;
    private LevelOneCommand levelOneCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        levelOneCommand = new LevelOneCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        levelOneCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.LEVELONE, true);
    }
}
