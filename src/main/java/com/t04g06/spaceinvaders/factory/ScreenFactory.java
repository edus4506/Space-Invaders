package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.view.inbetween.InBetweenOneTwoScreen;
import com.t04g06.spaceinvaders.view.inbetween.InBetweenThreeBossScreen;
import com.t04g06.spaceinvaders.view.inbetween.InBetweenTwoThreeScreen;
import com.t04g06.spaceinvaders.view.shell.*;
import com.t04g06.spaceinvaders.view.overlay.*;
import com.t04g06.spaceinvaders.view.level.*;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class ScreenFactory {

    public static ScreenView create(StateType type, Game game) {
        if (type == null) {
            throw new IllegalArgumentException();
        }

        return switch (type) {
            case MENU -> new MenuScreen();
            case INSTRUCTIONS -> new InstructionsScreen();
            case PAUSE -> new PauseScreen();
            case GAMEWIN -> new GameWinScreen();
            case GAMEOVER -> new GameOverScreen();
            case INBETWEENONETWO -> new InBetweenOneTwoScreen();
            case INBETWEENTWOTHREE -> new InBetweenTwoThreeScreen();
            case INBETWEENTHREEBOSS -> new InBetweenThreeBossScreen();

            case LEVELONE,
                 LEVELTWO,
                 LEVELTHREE,
                 LEVELBOSS ->
                    throw new IllegalArgumentException();
        };
    }

    public static ScreenViewLevel<LevelOneSpace> createLevelOneScreen(Game game) {
        return new LevelOneScreen();
    }

    public static ScreenViewLevel<LevelTwoSpace> createLevelTwoScreen(Game game) {
        return new LevelTwoScreen();
    }

    public static ScreenViewLevel<LevelThreeSpace> createLevelThreeScreen(Game game) {
        return new LevelThreeScreen();
    }

    public static ScreenViewLevel<LevelBossSpace> createLevelBossScreen(Game game) {
        return new LevelBossScreen();
    }
}
