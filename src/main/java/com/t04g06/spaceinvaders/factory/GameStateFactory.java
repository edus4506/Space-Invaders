package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.model.levels.space.LevelBossSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.levels.space.LevelTwoSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.state.level.LevelBossState;
import com.t04g06.spaceinvaders.model.state.level.LevelOneState;
import com.t04g06.spaceinvaders.model.state.level.LevelThreeState;
import com.t04g06.spaceinvaders.model.state.level.LevelTwoState;
import com.t04g06.spaceinvaders.model.state.overlay.GameOverState;
import com.t04g06.spaceinvaders.model.state.overlay.GameWinState;
import com.t04g06.spaceinvaders.model.state.overlay.PauseState;
import com.t04g06.spaceinvaders.model.state.shell.InstructionsState;
import com.t04g06.spaceinvaders.model.state.shell.MenuState;
import com.t04g06.spaceinvaders.model.state.inbetween.InBetweenOneTwoState;
import com.t04g06.spaceinvaders.model.state.inbetween.InBetweenThreeBossState;
import com.t04g06.spaceinvaders.model.state.inbetween.InBetweenTwoThreeState;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public final class GameStateFactory {

    private GameStateFactory() {}
    private static final PowerUpManager powerUpManager = new PowerUpManager();

    public static GameState create(StateType type, Game game, ScoreManager scoreManager) {

        return switch (type) {

            case MENU -> new MenuState(game, ScreenFactory.create(StateType.MENU, game), scoreManager);
            case INSTRUCTIONS -> new InstructionsState(game, ScreenFactory.create(StateType.INSTRUCTIONS, game));
            case LEVELONE -> {
                ScreenViewLevel<LevelOneSpace> screen = ScreenFactory.createLevelOneScreen(game);
                yield new LevelOneState(game, screen, powerUpManager, scoreManager);
            }
            case LEVELTWO -> {
                ScreenViewLevel<LevelTwoSpace> screen = ScreenFactory.createLevelTwoScreen(game);
                yield new LevelTwoState(game, screen, powerUpManager, scoreManager);
            }
            case LEVELTHREE -> {
                ScreenViewLevel<LevelThreeSpace> screen = ScreenFactory.createLevelThreeScreen(game);
                yield new LevelThreeState(game, screen, powerUpManager, scoreManager);
            }
            case LEVELBOSS -> {
                ScreenViewLevel<LevelBossSpace> screen = ScreenFactory.createLevelBossScreen(game);
                yield new LevelBossState(game, screen, powerUpManager, scoreManager);
            }
            case PAUSE -> new PauseState(game, ScreenFactory.create(StateType.PAUSE, game), scoreManager);
            case GAMEWIN -> new GameWinState(game, ScreenFactory.create(StateType.GAMEWIN, game));
            case GAMEOVER -> new GameOverState(game, ScreenFactory.create(StateType.GAMEOVER, game), scoreManager);
            case INBETWEENONETWO -> new InBetweenOneTwoState(game, ScreenFactory.create(StateType.INBETWEENONETWO, game));
            case INBETWEENTWOTHREE -> new InBetweenTwoThreeState(game, ScreenFactory.create(StateType.INBETWEENTWOTHREE, game));
            case INBETWEENTHREEBOSS -> new InBetweenThreeBossState(game, ScreenFactory.create(StateType.INBETWEENTHREEBOSS, game));
        };
    }

    public static PowerUpManager getPowerUpManager() {
        return powerUpManager;
    }
}
