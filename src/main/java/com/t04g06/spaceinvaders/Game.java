package com.t04g06.spaceinvaders;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import com.t04g06.spaceinvaders.controller.GameplayController;
import com.t04g06.spaceinvaders.controller.MenuController;
import com.t04g06.spaceinvaders.controller.PauseController;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.Space;
import com.t04g06.spaceinvaders.view.GameplayScreen;
import com.t04g06.spaceinvaders.view.PauseScreen;
import com.t04g06.spaceinvaders.view.MenuScreen;
import com.t04g06.spaceinvaders.view.ScreenView;

import java.io.IOException;

public class Game {

    private Screen screen;
    private ScreenView currentScreen;
    private Object currentController;

    private MenuScreen menuScreen;
    private PauseScreen pauseScreen;
    private GameplayScreen gameplayScreen;

    private ShipController shipController;
    private MenuController menuController;
    private GameplayController gameplayController;
    private PauseController pauseController;

    public Game() {
        try {
            TerminalSize size = new TerminalSize(150, 50);
            DefaultTerminalFactory factory = new DefaultTerminalFactory().setInitialTerminalSize(size);

            Terminal terminal = factory.createTerminal();
            screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

            menuScreen = new MenuScreen();
            pauseScreen = new PauseScreen();

            createNewGame();

            menuController = new MenuController(menuScreen, gameplayScreen);
            pauseController = new PauseController(pauseScreen, gameplayScreen, menuScreen);

        } catch (IOException e) {
            e.printStackTrace();
        }

        currentScreen = menuScreen;
        currentController = menuController;
    }

    private void createNewGame() {
        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();
        Space space = new Space(width, height);
        gameplayScreen = new GameplayScreen(space);
        shipController = new ShipController(space.getShip(), space);
        gameplayController = new GameplayController(gameplayScreen, pauseScreen, shipController, gameplayScreen);

        if (pauseController != null) {
            pauseController.setGameplayScreen(gameplayScreen);
        }
    }

    public void exitGame() {
        try {
            screen.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        try {
            while (true) {
                screen.clear();
                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();
                currentScreen.draw(g, size);
                screen.refresh();

                KeyStroke key = screen.pollInput();

                if (currentController instanceof MenuController) {
                    MenuController mController = (MenuController) currentController;

                    if (key != null) {
                        mController.handleInput(key);
                    }

                    currentScreen = mController.getCurrentScreen();

                    if (currentScreen == gameplayScreen) {
                        createNewGame();
                        currentController = gameplayController;
                    }

                } else if (currentController instanceof GameplayController) {
                    GameplayController gController = (GameplayController) currentController;

                    if (key != null) {
                        if (key.getKeyType() == KeyType.Escape) {
                            currentScreen = pauseScreen;
                            currentController = pauseController;
                        } else {
                            gController.handleInput(key);
                        }
                    }

                } else if (currentController instanceof PauseController) {
                    PauseController pController = (PauseController) currentController;

                    if (key != null) {
                        pController.handleInput(key);
                    }

                    currentScreen = pController.getCurrentScreen();

                    if (pController.isRestartRequested()) {
                        createNewGame();
                        currentScreen = gameplayScreen;
                        currentController = gameplayController;
                        pController.resetRestartFlag();
                    } else if (currentScreen == gameplayScreen) {
                        currentController = gameplayController;
                    } else if (currentScreen == menuScreen) {
                        currentController = menuController;
                    }
                }

                Thread.sleep(16);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
