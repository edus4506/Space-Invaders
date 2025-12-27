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
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class GameOverState implements GameState {

    private final Game game;
    private final ScreenView gameOverScreen;
    private final InputHandler input;
    private ScoreManager scoreManager;

    public GameOverState(Game game, ScreenView gameOverScreen, ScoreManager scoreManager) {
        this.game = game;
        this.gameOverScreen = gameOverScreen;

        this.input = new InputHandler();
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
        input.bind('q', CommandFactory.quitgame(game));
        input.bind('Q', CommandFactory.quitgame(game));
    }

    @Override
    public void update(TextGraphics graphics) {
        gameOverScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }
}
