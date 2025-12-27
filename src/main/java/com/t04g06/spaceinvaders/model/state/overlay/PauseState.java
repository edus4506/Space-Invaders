package com.t04g06.spaceinvaders.model.state.overlay;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.model.state.StateType;

public class PauseState implements GameState {

    private final Game game;
    private ScreenView pauseScreen;
    private InputHandler input;
    private ScoreManager scoreManager;

    public PauseState(Game game, ScreenView pauseScreen, ScoreManager scoreManager){
        this.game = game;
        this.pauseScreen = pauseScreen;
        this.input = new InputHandler();

        input.bind('q', CommandFactory.quitgame(game));
        input.bind('Q', CommandFactory.quitgame(game));
        input.bind('m', CommandFactory.menu(game));
        input.bind('M', CommandFactory.menu(game));
        input.bind('r', () -> {
            GameStateFactory.getPowerUpManager().clear();
            scoreManager.resetScore();
            game.changeState(StateType.LEVELONE, true);
        });
        input.bind('R', () -> {
            GameStateFactory.getPowerUpManager().clear();
            scoreManager.resetScore();
            game.changeState(StateType.LEVELONE, true);
        });
        input.bind(' ', CommandFactory.continuegame(game));
    }

    @Override
    public void update(TextGraphics graphics) {

        pauseScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }
}
