package com.t04g06.spaceinvaders.state.inbetween;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.factory.GameStateFactory;
import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.state.StateType;

public class InBetweenTwoThreeState implements GameState {

    private final Game game;
    private final ScreenView gameWinScreen;
    private final InputHandler input;
    private final PowerUpManager powerUpManager;

    public InBetweenTwoThreeState(Game game, ScreenView gameWinScreen) {
        this.game = game;
        this.gameWinScreen = gameWinScreen;
        this.input = new InputHandler();
        this.powerUpManager = GameStateFactory.getPowerUpManager();
        input.bind('m', CommandFactory.menu(game));
        input.bind('M', CommandFactory.menu(game));
        input.bind('q', CommandFactory.quitgame());
        input.bind('Q', CommandFactory.quitgame());
    }

    private void goNext() {
        powerUpManager.commitPendingChoice();
        game.changeState(StateType.LEVELTHREE, true);
    }

    @Override
    public void update(TextGraphics graphics) {
        gameWinScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getCharacter() != null) {
            switch (key.getCharacter()) {
                case '1' -> {
                    powerUpManager.setPendingChoice(PowerUpFactory.create(PowerUpType.ENEMY_SLOWDOWN));
                    goNext();
                }
                case '2' -> {
                    powerUpManager.setPendingChoice(PowerUpFactory.create(PowerUpType.DOUBLE_SHOT));
                    goNext();
                }
            }
        }

        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }
}
