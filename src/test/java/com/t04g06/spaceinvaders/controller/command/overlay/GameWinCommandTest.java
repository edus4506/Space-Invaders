package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class GameWinCommandTest {

    private Game game;
    private GameWinCommand gameWinCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        gameWinCommand = new GameWinCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        gameWinCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.GAMEWIN, false);
    }
}
