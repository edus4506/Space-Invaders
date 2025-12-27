package com.t04g06.spaceinvaders.controller.command.shell;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class MenuCommandTest {

    private Game game;
    private MenuCommand menuCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        menuCommand = new MenuCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        menuCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.MENU, true);
    }
}
