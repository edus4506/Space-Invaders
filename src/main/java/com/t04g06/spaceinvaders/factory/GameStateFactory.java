package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.Levels.LevelBossSpace;
import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import com.t04g06.spaceinvaders.model.Levels.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.Levels.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.state.inbetween.InBetweenOneTwoState;
import com.t04g06.spaceinvaders.state.inbetween.InBetweenThreeBossState;
import com.t04g06.spaceinvaders.state.inbetween.InBetweenTwoThreeState;
import com.t04g06.spaceinvaders.state.level.*;
import com.t04g06.spaceinvaders.state.overlay.*;
import com.t04g06.spaceinvaders.state.shell.*;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public final class GameStateFactory {

    private GameStateFactory() {}
    private static final PowerUpManager powerUpManager = new PowerUpManager();

    public static GameState create(StateType type, Game game) {

        return switch (type) {

            case MENU -> new MenuState(game, ScreenFactory.create(StateType.MENU, game));
            case INSTRUCTIONS -> new InstructionsState(game, ScreenFactory.create(StateType.INSTRUCTIONS, game));
            case LEVELONE -> {
                ScreenViewLevel<LevelOneSpace> screen = ScreenFactory.createLevelOneScreen(game);
                yield new LevelOneState(game, screen, powerUpManager);
            }
            case LEVELTWO -> {
                ScreenViewLevel<LevelTwoSpace> screen = ScreenFactory.createLevelTwoScreen(game);
                yield new LevelTwoState(game, screen, powerUpManager);
            }
            case LEVELTHREE -> {
                ScreenViewLevel<LevelThreeSpace> screen = ScreenFactory.createLevelThreeScreen(game);
                yield new LevelThreeState(game, screen, powerUpManager);
            }
            case LEVELBOSS -> {
                ScreenViewLevel<LevelBossSpace> screen = ScreenFactory.createLevelBossScreen(game);
                yield new LevelBossState(game, screen, powerUpManager);
            }
            case PAUSE -> new PauseState(game, ScreenFactory.create(StateType.PAUSE, game));
            case GAMEWIN -> new GameWinState(game, ScreenFactory.create(StateType.GAMEWIN, game));
            case GAMEOVER -> new GameOverState(game, ScreenFactory.create(StateType.GAMEOVER, game));
            case INBETWEENONETWO -> new InBetweenOneTwoState(game, ScreenFactory.create(StateType.INBETWEENONETWO, game));
            case INBETWEENTWOTHREE -> new InBetweenTwoThreeState(game, ScreenFactory.create(StateType.INBETWEENTWOTHREE, game));
            case INBETWEENTHREEBOSS -> new InBetweenThreeBossState(game, ScreenFactory.create(StateType.INBETWEENTHREEBOSS, game));
        };
    }

    public static PowerUpManager getPowerUpManager() {
        return powerUpManager;
    }
}
