package com.t04g06.spaceinvaders.controller.command.levels;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelTwoCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LevelTwoCommandTest {

    private Game game;
    private LevelTwoCommand levelTwoCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        levelTwoCommand = new LevelTwoCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        levelTwoCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.LEVELTWO, true);
    }
}
