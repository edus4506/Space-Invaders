package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.state.inbetween.InBetweenOneTwoState;
import com.t04g06.spaceinvaders.model.state.inbetween.InBetweenThreeBossState;
import com.t04g06.spaceinvaders.model.state.inbetween.InBetweenTwoThreeState;
import com.t04g06.spaceinvaders.model.state.level.LevelBossState;
import com.t04g06.spaceinvaders.model.state.level.LevelOneState;
import com.t04g06.spaceinvaders.model.state.level.LevelThreeState;
import com.t04g06.spaceinvaders.model.state.level.LevelTwoState;
import com.t04g06.spaceinvaders.model.state.overlay.GameOverState;
import com.t04g06.spaceinvaders.model.state.overlay.GameWinState;
import com.t04g06.spaceinvaders.model.state.overlay.PauseState;
import com.t04g06.spaceinvaders.model.state.shell.InstructionsState;
import com.t04g06.spaceinvaders.model.state.shell.MenuState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;

class GameStateFactoryTest {

    @Test
    void create_menuState() {
        GameState state = GameStateFactory.create(StateType.MENU, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(MenuState.class, state);
    }

    @Test
    void create_instructionsState() {
        GameState state = GameStateFactory.create(StateType.INSTRUCTIONS, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(InstructionsState.class, state);
    }

    @Test
    void create_levelOneState() {
        GameState state = GameStateFactory.create(StateType.LEVELONE, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(LevelOneState.class, state);
    }

    @Test
    void create_levelTwoState() {
        GameState state = GameStateFactory.create(StateType.LEVELTWO, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(LevelTwoState.class, state);
    }

    @Test
    void create_levelThreeState() {
        GameState state = GameStateFactory.create(StateType.LEVELTHREE, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(LevelThreeState.class, state);
    }

    @Test
    void create_levelBossState() {
        GameState state = GameStateFactory.create(StateType.LEVELBOSS, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(LevelBossState.class, state);
    }

    @Test
    void create_pauseState() {
        GameState state = GameStateFactory.create(StateType.PAUSE, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(PauseState.class, state);
    }

    @Test
    void create_gameWinState() {
        GameState state = GameStateFactory.create(StateType.GAMEWIN, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(GameWinState.class, state);
    }

    @Test
    void create_gameOverState() {
        GameState state = GameStateFactory.create(StateType.GAMEOVER, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(GameOverState.class, state);
    }

    @Test
    void create_inBetweenOneTwoState() {
        GameState state = GameStateFactory.create(StateType.INBETWEENONETWO, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(InBetweenOneTwoState.class, state);
    }

    @Test
    void create_inBetweenTwoThreeState() {
        GameState state = GameStateFactory.create(StateType.INBETWEENTWOTHREE, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(InBetweenTwoThreeState.class, state);
    }

    @Test
    void create_inBetweenThreeBossState() {
        GameState state = GameStateFactory.create(StateType.INBETWEENTHREEBOSS, mock(Game.class), mock(ScoreManager.class));
        assertInstanceOf(InBetweenThreeBossState.class, state);
    }
}
