package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;
import com.t04g06.spaceinvaders.view.ScreenView;

public abstract class AbstractInBetweenState implements GameState {

    protected final Game game;
    protected final ScreenView screen;
    protected final InputHandler input;
    protected final PowerUpManager powerUpManager;

    protected AbstractInBetweenState(Game game, ScreenView screen) {
        this.game = game;
        this.screen = screen;
        this.input = new InputHandler();
        this.powerUpManager = GameStateFactory.getPowerUpManager();

        input.bind('m', CommandFactory.menu(game));
        input.bind('M', CommandFactory.menu(game));
        input.bind('q', CommandFactory.quitgame(game));
        input.bind('Q', CommandFactory.quitgame(game));
    }

    protected abstract StateType getNextState();

    protected abstract PowerUpType getPowerUpChoice(int option);

    protected void goNext() {
        powerUpManager.commitPendingChoice();
        game.changeState(getNextState(), true);
    }

    @Override
    public void update(TextGraphics graphics) {
        screen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getCharacter() != null) {
            int option = switch (key.getCharacter()) {
                case '1' -> 1;
                case '2' -> 2;
                default -> 0;
            };
            if (option != 0) {
                powerUpManager.setPendingChoice(PowerUpFactory.create(getPowerUpChoice(option)));
                goNext();
                return;
            }
        }

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }
}
