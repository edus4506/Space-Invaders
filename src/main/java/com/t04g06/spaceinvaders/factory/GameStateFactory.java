package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.state.*;
import com.t04g06.spaceinvaders.state.level.*;
import com.t04g06.spaceinvaders.state.overlay.*;
import com.t04g06.spaceinvaders.state.shell.*;
import com.t04g06.spaceinvaders.view.level.*;
import com.t04g06.spaceinvaders.view.overlay.*;
import com.t04g06.spaceinvaders.view.shell.*;
import com.t04g06.spaceinvaders.Game;

public final class GameStateFactory {

    private GameStateFactory() {}

    public static GameState create(StateType type, Game game) {

        return switch (type) {

            case MENU ->
                    new MenuState(game, new MenuScreen());

            case SETTINGS ->
                    new SettingsState(game, new SettingsScreen());

            case LEVELONE ->
                    new LevelOneState(game, new LevelOneScreen());

            case PAUSE ->
                    new PauseState(game, new PauseScreen());

            case GAMEWIN ->
                    new GameWinState(game, new GameWinScreen());

            case GAMEOVER ->
                    new GameOverState(game, new GameOverScreen());
        };
    }
}
