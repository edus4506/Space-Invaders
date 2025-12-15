package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import com.t04g06.spaceinvaders.model.Levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.state.level.*;
import com.t04g06.spaceinvaders.state.overlay.*;
import com.t04g06.spaceinvaders.state.shell.*;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public final class GameStateFactory {

    private GameStateFactory() {}

    public static GameState create(StateType type, Game game) {

        return switch (type) {

            case MENU -> new MenuState(game, ScreenFactory.create(StateType.MENU, game));
            case INSTRUCTIONS -> new InstructionsState(game, ScreenFactory.create(StateType.INSTRUCTIONS, game));
            case LEVELONE -> {
                ScreenViewLevel<LevelOneSpace> levelOneScreen = ScreenFactory.createLevelOneScreen(game);
                yield new LevelOneState(game, levelOneScreen);
            }
            case LEVELTWO -> {
                ScreenViewLevel<LevelTwoSpace> levelTwoScreen = ScreenFactory.createLevelTwoScreen(game);
                yield new LevelTwoState(game, levelTwoScreen);
            }
            case PAUSE -> new PauseState(game, ScreenFactory.create(StateType.PAUSE, game));
            case GAMEWIN -> new GameWinState(game, ScreenFactory.create(StateType.GAMEWIN, game));
            case GAMEOVER -> new GameOverState(game, ScreenFactory.create(StateType.GAMEOVER, game));
        };
    }
}
