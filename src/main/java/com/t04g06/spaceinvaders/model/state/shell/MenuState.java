package com.t04g06.spaceinvaders.model.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.model.state.StateType;

public class MenuState implements GameState {

    private final Game game;
    private final ScreenView menuScreen;
    private final InputHandler input;
    private ScoreManager scoreManager;

    public MenuState(Game game, ScreenView menuScreen, ScoreManager scoreManager){
        this.game = game;
        this.menuScreen = menuScreen;
        this.input = new InputHandler();
        input.bind(KeyType.Enter, () -> {
            GameStateFactory.getPowerUpManager().clear();
            scoreManager.resetScore();
            game.changeState(StateType.LEVELONE, true);
        });
        input.bind('q', CommandFactory.quitgame(game));
        input.bind('Q', CommandFactory.quitgame(game));
        input.bind(KeyType.Escape, CommandFactory.settigs(game));
    }

    @Override
    public void update(TextGraphics graphics) {
        menuScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }
}
