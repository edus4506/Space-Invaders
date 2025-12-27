package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.model.state.StateType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class GameOverCommandTest {

    private Game game;
    private GameOverCommand gameOverCommand;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        gameOverCommand = new GameOverCommand(game);
    }

    @Test
    void executesCallsLevelBoss() {
        gameOverCommand.execute();

        verify(game, atLeastOnce()).changeState(StateType.GAMEOVER, false);
    }
}
