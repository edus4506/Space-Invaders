package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import com.t04g06.spaceinvaders.model.Levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.view.shell.*;
import com.t04g06.spaceinvaders.view.overlay.*;
import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.view.level.*;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class ScreenFactory {

    public static ScreenView create(StateType type, Game game) {
        return switch (type) {
            case MENU -> new MenuScreen();
            case INSTRUCTIONS -> new InstructionsScreen();
            case PAUSE -> new PauseScreen();
            case GAMEWIN -> new GameWinScreen();
            case GAMEOVER -> new GameOverScreen();
            default -> throw new IllegalArgumentException();
        };
    }

    public static ScreenViewLevel<LevelOneSpace> createLevelOneScreen(Game game) {
        return new LevelOneScreen();
    }

    public static ScreenViewLevel<LevelTwoSpace> createLevelTwoScreen(Game game) {
        return new LevelTwoScreen();
    }
}
