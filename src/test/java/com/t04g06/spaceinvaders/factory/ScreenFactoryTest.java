package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;
import com.t04g06.spaceinvaders.view.inbetween.InBetweenOneTwoScreen;
import com.t04g06.spaceinvaders.view.inbetween.InBetweenThreeBossScreen;
import com.t04g06.spaceinvaders.view.inbetween.InBetweenTwoThreeScreen;
import com.t04g06.spaceinvaders.view.level.LevelBossScreen;
import com.t04g06.spaceinvaders.view.level.LevelOneScreen;
import com.t04g06.spaceinvaders.view.level.LevelThreeScreen;
import com.t04g06.spaceinvaders.view.level.LevelTwoScreen;
import com.t04g06.spaceinvaders.view.overlay.GameOverScreen;
import com.t04g06.spaceinvaders.view.overlay.GameWinScreen;
import com.t04g06.spaceinvaders.view.overlay.PauseScreen;
import com.t04g06.spaceinvaders.view.shell.InstructionsScreen;
import com.t04g06.spaceinvaders.view.shell.MenuScreen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class ScreenFactoryTest {

    @Test
    void create_menuScreen() {
        ScreenView view = ScreenFactory.create(StateType.MENU, mock(Game.class));
        assertInstanceOf(MenuScreen.class, view);
    }

    @Test
    void create_instructionsScreen() {
        ScreenView view = ScreenFactory.create(StateType.INSTRUCTIONS, mock(Game.class));
        assertInstanceOf(InstructionsScreen.class, view);
    }

    @Test
    void create_pauseScreen() {
        ScreenView view = ScreenFactory.create(StateType.PAUSE, mock(Game.class));
        assertInstanceOf(PauseScreen.class, view);
    }

    @Test
    void create_gameWinScreen() {
        ScreenView view = ScreenFactory.create(StateType.GAMEWIN, mock(Game.class));
        assertInstanceOf(GameWinScreen.class, view);
    }

    @Test
    void create_gameOverScreen() {
        ScreenView view = ScreenFactory.create(StateType.GAMEOVER, mock(Game.class));
        assertInstanceOf(GameOverScreen.class, view);
    }

    @Test
    void create_inBetweenOneTwoScreen() {
        ScreenView view = ScreenFactory.create(StateType.INBETWEENONETWO, mock(Game.class));
        assertInstanceOf(InBetweenOneTwoScreen.class, view);
    }

    @Test
    void create_inBetweenTwoThreeScreen() {
        ScreenView view = ScreenFactory.create(StateType.INBETWEENTWOTHREE, mock(Game.class));
        assertInstanceOf(InBetweenTwoThreeScreen.class, view);
    }

    @Test
    void create_inBetweenThreeBossScreen() {
        ScreenView view = ScreenFactory.create(StateType.INBETWEENTHREEBOSS, mock(Game.class));
        assertInstanceOf(InBetweenThreeBossScreen.class, view);
    }

    @Test
    void create_nullType_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                ScreenFactory.create(null, mock(Game.class))
        );
    }

    @Test
    void create_levelState_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                ScreenFactory.create(StateType.LEVELONE, mock(Game.class))
        );

        assertThrows(IllegalArgumentException.class, () ->
                ScreenFactory.create(StateType.LEVELTWO, mock(Game.class))
        );

        assertThrows(IllegalArgumentException.class, () ->
                ScreenFactory.create(StateType.LEVELTHREE, mock(Game.class))
        );

        assertThrows(IllegalArgumentException.class, () ->
                ScreenFactory.create(StateType.LEVELBOSS, mock(Game.class))
        );
    }

    @Test
    void create_levelOneScreen() {
        ScreenViewLevel<LevelOneSpace> view = ScreenFactory.createLevelOneScreen(mock(Game.class));
        assertInstanceOf(LevelOneScreen.class, view);
    }

    @Test
    void create_levelTwoScreen() {
        ScreenViewLevel<LevelTwoSpace> view = ScreenFactory.createLevelTwoScreen(mock(Game.class));
        assertInstanceOf(LevelTwoScreen.class, view);
    }

    @Test
    void create_levelThreeScreen() {
        ScreenViewLevel<LevelThreeSpace> view = ScreenFactory.createLevelThreeScreen(mock(Game.class));
        assertInstanceOf(LevelThreeScreen.class, view);
    }

    @Test
    void create_levelBossScreen() {
        ScreenViewLevel<LevelBossSpace> view = ScreenFactory.createLevelBossScreen(mock(Game.class));
        assertInstanceOf(LevelBossScreen.class, view);
    }
}
