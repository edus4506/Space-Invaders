package com.t04g06.spaceinvaders.controller.command.levels;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelThreeCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LevelThreeCommandTest {

    private Game game;
    private LevelThreeCommand levelThreeCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        levelThreeCommand = new LevelThreeCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        levelThreeCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.LEVELTHREE, true);
    }
}
