package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.MenuController;

public class MenuState implements GameState {

    private MenuController menuController;

    public MenuState(MenuController menuController) {
        this.menuController = menuController;
    }

    @Override
    public void enter(Game game) {
        menuController.reset();
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        game.getMenuScreen().draw(graphics, game.getScreen().getTerminalSize());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        menuController.handleInput(key);

        if (menuController.shouldStartGame()) {
            game.createNewGame();
            game.changeState(Game.StateType.GAMEPLAY);
        }
    }

    @Override
    public void exit(Game game) {}
}
